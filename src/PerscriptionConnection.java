import java.sql.*;

public class PerscriptionConnection {
    private String patientName;
    private String doctorName;
    private String patientID;
    private String [] prescriptionMeds = new String[100];
    private int patientPharmacy;
    private int perID =0;
    public static String DB_URL ="jdbc:ucanaccess://C:\\Users\\shayn\\Downloads\\Shayne's Pat\\MedCommun.accdb";

    public PerscriptionConnection(String patientName, String doctorName, String patientID, String[] prescriptionMeds, int patientPharmacy) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.patientID = patientID;
        this.prescriptionMeds = prescriptionMeds;
        this.patientPharmacy = patientPharmacy;
    }


    public void PerscriptionInsert(){
        try{
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            Connection conn = DriverManager.getConnection(DB_URL);
            String sql = "INSERT INTO Perscriptions (PatientName, IDNumber, DoctorName, PharmacyID, [Perscription Status]) VALUES (?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, patientName);
            pstmt.setString(2, patientID);
            pstmt.setString(3, doctorName);
            pstmt.setInt(4, patientPharmacy);
            pstmt.setInt(5, 1);
            pstmt.executeUpdate();
            conn.close();
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public static String[][] getPerscriptionsDetails(int pharmacyID) {
        String[][] perscriptions = new String[100][5];
        String sql = "SELECT * FROM Perscriptions WHERE PharmacyID = ? AND [Perscription Status] = 1"; // Only get status 1 (pending) prescriptions
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection conn = DriverManager.getConnection(DB_URL);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setLong(1, pharmacyID);
                ResultSet rs = pstmt.executeQuery();
                int count = 0;
                while(rs.next() && count < 100) {
                    // Only add if status is 1 (pending)
                    String status = rs.getString("Perscription Status");
                    if ("1".equals(status)) {
                        perscriptions[count][0] = rs.getString("PatientName");
                        perscriptions[count][1] = rs.getString("IDNumber");
                        perscriptions[count][2] = rs.getString("DoctorName");
                        perscriptions[count][3] = rs.getString("PharmacyID");
                        perscriptions[count][4] = status;
                        count++;
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error fetching prescriptions: " + e.getMessage());
            e.printStackTrace();
        }
        return perscriptions;
    }

    public void InsertMedicineDetails() {
        String sql = "INSERT INTO PrescriptionDetails (MedicineID, PrescriptionID, Quantity) VALUES (?,?,?)";
        String medID = "SELECT ID FROM Medicine WHERE MedicineName & ' ' & Doses & ' ' & [Pack Size] & ' ' & [Brand Name] = ?";
        String perscriptionID = "SELECT ID FROM Perscriptions WHERE PatientName = ? AND IDNumber = ? AND DoctorName = ? AND PharmacyID = ? AND [Perscription Status] = ?";
        int[] medIDArr = new int[100];
        int currentIndex = 0;
        
        // First block: Get medicine IDs
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try (Connection conn = DriverManager.getConnection(DB_URL);
                 PreparedStatement pstmt = conn.prepareStatement(medID)) {
                
                for (int i = 0; i < prescriptionMeds.length && prescriptionMeds[i] != null; i++) {
                    pstmt.setString(1, prescriptionMeds[i]);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next() && currentIndex < 100) {
                            medIDArr[currentIndex] = rs.getInt("ID");
                            currentIndex++;
                        }
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return; // Exit if we can't get medicine IDs
        }
    
        // Second block: Get prescription ID
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(perscriptionID)) {
            
            pstmt.setString(1, patientName);
            pstmt.setString(2, patientID);
            pstmt.setString(3, doctorName);
            pstmt.setLong(4, patientPharmacy);
            pstmt.setString(5, "1");
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    perID = rs.getInt("ID");
                } else {
                    System.err.println("No prescription found with the given details");
                    return;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
    
        // Third block: Insert prescription details
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (int i = 0; i < currentIndex; i++) {
                pstmt.setInt(1, medIDArr[i]);
                pstmt.setInt(2, perID);
                pstmt.setInt(3, 1);
                pstmt.addBatch(); // Add to batch for better performance
            }
            
            pstmt.executeBatch(); // Execute all inserts in one batch
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static String[] getMedicineDetails(String IDNum) {
        String[] medicineDetails = new String[100];
        String perIDNum = "SELECT ID FROM Perscriptions WHERE IDNumber = ?";
        String sql = "SELECT Medicine.MedicineName || ' ' || Medicine.Doses AS MedicineInfo " +
                    "FROM Medicine " +
                    "INNER JOIN PrescriptionDetails ON Medicine.ID = PrescriptionDetails.MedicineID " +
                    "INNER JOIN Perscriptions ON PrescriptionDetails.PrescriptionID = Perscriptions.ID " +
                    "WHERE Perscriptions.ID = ?";
        int perscriptionID = 0;
        
        // First, get the prescription ID
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(perIDNum)) {
            
            pstmt.setString(1, IDNum);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                perscriptionID = rs.getInt("ID");
            } else {
                return medicineDetails; // Return empty array if no prescription found
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return medicineDetails;
        }

        // Then get the medicine details
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, perscriptionID);
            ResultSet rs = pstmt.executeQuery();
            
            int count = 0;
            while (rs.next() && count < 100) {
                medicineDetails[count] = rs.getString("MedicineInfo");
                count++;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return medicineDetails;
    }
    
    public int getPharmacistID(){
        String sql = "SELECT ID FROM users WHERE IDNumber = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ConnectionFactory.getUserDetails(2));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("ID");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Return -1 if no pharmacist found
    }
    public static int getPerscriptionID(String IDNum){
        String sql = "SELECT ID FROM Perscriptions WHERE IDNumber = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, IDNum);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("ID");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Return -1 if no prescription found
    }
        
    public static void updatePrescriptionStatus(int prescriptionID) {
        String sql = "SELECT * FROM Perscriptions WHERE ID = ?";
        String sql2 = "SELECT * FROM users WHERE IDNumber = ?";
        String name = "";
        String doctorName = "";
        int pharmacyID = 0;
        int pharmacistID = 0;
        int perscriptionStatus = 0;
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, prescriptionID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                name = rs.getString("PatientName");
                doctorName = rs.getString("DoctorName");
                pharmacyID = rs.getInt("PharmacyID");
                perscriptionStatus = rs.getInt("Perscription Status");

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try{
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            Connection conn = DriverManager.getConnection(DB_URL);
            PreparedStatement pstmt = conn.prepareStatement(sql2);
            pstmt.setString(1, ConnectionFactory.getUserDetails(2));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                pharmacistID = rs.getInt("ID");
            }
            
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        insertPrescriptionStatus(name, doctorName, pharmacyID, pharmacistID, perscriptionStatus);
    }

public static int getPrescriptionDetailID() {
    String sql = "SELECT TOP 1 PrescriptionID FROM PrescriptionDetails ORDER BY ID DESC";
    try (Connection conn = DriverManager.getConnection(DB_URL);
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {
        
        if (rs.next()) {
            return rs.getInt("PrescriptionID");
        }
    } catch (SQLException e) {
        System.err.println("Error getting latest prescription ID: " + e.getMessage());
        e.printStackTrace();
    }
    return -1; // Return -1 if no prescription detail found
}
public static void insertPrescriptionStatus(String name, String doctorName, int pharmacyID, int pharmacistID, int perscriptionStatus) {
    // First get the latest PrescriptionID
    int prescriptionID = getPrescriptionDetailID();
    if (prescriptionID == -1) {
        System.err.println("Error: Could not find a valid PrescriptionID");
        return;
    }

    String sql = "INSERT INTO PrescriptionStatus ([Patient Name],PrescriptionDetailNum,[Doctor Name],PharmacyID,PharmacistID, [StatusID]) VALUES (?,?,?,?,?,?)";
    try (Connection conn = DriverManager.getConnection(DB_URL);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, name);
        pstmt.setInt(2, prescriptionID);
        pstmt.setString(3, doctorName);
        pstmt.setInt(4, pharmacyID);
        pstmt.setInt(5, pharmacistID);
        pstmt.setInt(6, 2);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        System.err.println("Error inserting prescription status: " + e.getMessage());
        e.printStackTrace();
    }
}
public static void updatePrescitionTable(){
    String sql = "UPDATE Perscriptions SET [Perscription Status] = 2 WHERE [Perscription Status] = 1";
    try (Connection conn = DriverManager.getConnection(DB_URL);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.executeUpdate();
    } catch (SQLException e) {
        System.err.println("Error updating prescription table: " + e.getMessage());
        e.printStackTrace();
    }
}
public static String[][] getQueueItems(int pharmacistID) {
    System.out.println("Getting queue items for pharmacist ID: " + pharmacistID);
    String[][] queueItems = new String[100][5];
    // First, let's check the actual column names in the PrescriptionStatus table
    String sql = "SELECT * FROM PrescriptionStatus WHERE PharmacistID = ?";
    // Note: Column names might be different in your database
    // Common variations: [Patient Name], [PatientName], Patient_Name, etc.
    System.out.println("SQL Query: " + sql);
    
    try (Connection conn = DriverManager.getConnection(DB_URL);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setInt(1, pharmacistID);
        ResultSet rs = pstmt.executeQuery();
        
        int count = 0;
        while (rs.next() && count < 100) {
            // Try with square brackets for column names with spaces
            queueItems[count][0] = rs.getString("Patient Name");
            queueItems[count][1] = rs.getString("PrescriptionDetailNum");
            queueItems[count][2] = rs.getString("Doctor Name");
            queueItems[count][3] = String.valueOf(rs.getInt("PharmacyID"));
            queueItems[count][4] = "In Queue";
            count++;
        }
    } catch (SQLException e) {
        System.err.println("Error getting queue items: " + e.getMessage());
        e.printStackTrace();
    }
    
    return queueItems;
}
}