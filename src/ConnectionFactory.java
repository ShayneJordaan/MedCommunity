import java.sql.*;
import java.time.*;

public class ConnectionFactory {

  static final String DB_URL =
    "jdbc:ucanaccess://C:\\Users\\shayn\\Downloads\\Shayne's Pat\\MedCommun.accdb";

  private String email; 
  private static String emailStatic;

  private String password;

  private String name;

  private String surname;

  private String ID;
  private double practiceNum; 
  private static String address;
  private static int intaddress = 0;
  private static String userType;
  private int UserTypeNum = 0; 
  
  private String patientName, patientSurname, patientID; 
  private int patientAreaType; 
  private LocalDate patientDOB; 
  private int Pharmacy = 0;
  private String singlePatientID;

  public ConnectionFactory(
    String patientName,
    String patientSurname,
    String patientID,
    int patientAreaType,
    LocalDate patientDOB
  ) {
    this.patientName = patientName;
    this.patientSurname = patientSurname;
    this.patientID = patientID;
    this.patientAreaType = patientAreaType;
    this.patientDOB = patientDOB;
  }

  private ConnectionFactory() {
    emailStatic = email;
  }

  public ConnectionFactory(String e, String ps) {
    this.email = e;
    this.password = ps;
  }

  public ConnectionFactory(
    String e,
    String p,
    String n,
    String sn,
    double pr,
    String id,
    String ad
  ) {
    this.email = e;
    this.password = p;
    this.name = n;
    this.surname = sn;
    this.practiceNum = pr;
    this.ID = id;
    ConnectionFactory.address = ad;
  }

  public ConnectionFactory(String ut) {
    ConnectionFactory.userType = ut;
  }

  public int getPatientnPharmacist() {
    String query = "SELECT * FROM pharmacy WHERE AreaCode = ?";

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement pstmt = conn.prepareStatement(query);
      pstmt.setInt(1, patientAreaType);
      ResultSet rs = pstmt.executeQuery();

      if (rs.next()) {
        Pharmacy = rs.getInt("id");
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }
    return Pharmacy;
  }

  public void PatientReg() {
    String query =
      "INSERT INTO patient (Name,Surname,DOB,IDNumber,pharmacy,AreaCode) VALUES(?,?,?,?,?,?)";

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement pstmt = conn.prepareStatement(query);

      pstmt.setString(1, patientName);
      pstmt.setString(2, patientSurname);
      pstmt.setDate(3, java.sql.Date.valueOf(patientDOB));
      pstmt.setString(4, patientID);
      pstmt.setInt(5, getPatientnPharmacist());
      pstmt.setInt(6, patientAreaType);

      pstmt.executeUpdate();
      conn.commit();
      conn.close();

      pstmt.close();
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }
  }
  public static String[] AllPatientRetrive() {
    String[] patientData = new String[40]; // 10 patients * 4 fields each
    int count = 0;
    try (
        Connection con = DriverManager.getConnection(DB_URL);
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT Name, Surname,IDNumber, YEAR(DOB) & '-' & MONTH(DOB) & '-' & DAY(DOB) AS DATE FROM patient")
    ) {
        while (rs.next()) {
            patientData[count] = rs.getString("Name");
            patientData[count + 1] = rs.getString("Surname");
            patientData[count + 2] = rs.getString("DATE");
            patientData[count + 3] = rs.getString("IDNumber");
            count += 4;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return patientData;
}


  public static String[] InfoRetrieve() {
    String[] typeNames = new String[2];
    int count = 0;

    try (
      Connection conn = DriverManager.getConnection(DB_URL);
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery("SELECT * FROM UserType")
    ) {
      while (rs.next() && count < typeNames.length) {
        typeNames[count] = rs.getString("TypeName");
        count++;
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }

    return typeNames;
  }

  public static String[] LocalRetrieve() {
    String[] addresses = new String[5];
    int count = 0;

    String table = "Doctor".equalsIgnoreCase(userType) ? "Clinic" : "Pharmacy";
    String query = "SELECT Name & ' ' & Address AS Information FROM " + table;

    try (
      Connection conn = DriverManager.getConnection(DB_URL);
      Statement stmt = conn.createStatement();
      ResultSet rs = stmt.executeQuery(query)
    ) {
      while (rs.next() && count < addresses.length) {
        addresses[count] = rs.getString("Information");
        count++;
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }

    return addresses;
  }

  public static int retrieveAddressID() {
    int addressID = 0;
    String table = "Doctor".equalsIgnoreCase(userType) ? "Clinic" : "Pharmacy";
    String sql = "SELECT id FROM " + table + " WHERE Name & ' ' & Address = ?";

    try (
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement stmt = conn.prepareStatement(sql)
    ) {
      stmt.setString(1, address);
      ResultSet rs = stmt.executeQuery();

      if (rs.next()) {
        addressID = rs.getInt("id");
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return addressID;
  }

  public void registerUser() {
    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);

      // Validate UserType
      if (
        !"Doctor".equalsIgnoreCase(userType) &&
        !"Pharmacist".equalsIgnoreCase(userType)
      ) {
        throw new SQLException("Invalid UserType: " + userType);
      }

      // Retrieve Address ID
      intaddress = retrieveAddressID();
      if (intaddress == 0) {
        throw new SQLException(
          "Foreign key violation: Address ID not found for " + address
        );
      }

      // Define SQL Insert Query
      String sql =
        "INSERT INTO users (Name, Surname, Email, Password, UserType, Pharmacy, Clinic, Practice, IDNumber) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

      PreparedStatement stmt = conn.prepareStatement(
        sql,
        Statement.RETURN_GENERATED_KEYS
      );

      stmt.setString(1, name);
      stmt.setString(2, surname);
      stmt.setString(3, email);
      stmt.setString(4, password);

      // Assign UserType
      UserTypeNum = "Doctor".equalsIgnoreCase(userType) ? 2 : 1;
      stmt.setInt(5, UserTypeNum);

      // Assign Address
      if ("Doctor".equalsIgnoreCase(userType)) {
        stmt.setNull(6, java.sql.Types.INTEGER); // Pharmacy NULL
        stmt.setInt(7, intaddress); // Clinic ID
        stmt.setDouble(8, practiceNum); // Practice
      } else if ("Pharmacist".equalsIgnoreCase(userType)) {
        stmt.setInt(6, intaddress); // Pharmacy ID
        stmt.setNull(7, java.sql.Types.INTEGER); // Clinic NULL
        stmt.setNull(8, java.sql.Types.INTEGER); // Practice NULL
      }

      stmt.setString(9, ID); // IDNumber

      // Execute Insert and Retrieve Generated ID
      stmt.executeUpdate();
      conn.commit(); // Force the database to commit the changes
      conn.close();

      // Close resources
      stmt.close();
      conn.close();
    } catch (ClassNotFoundException e) {
      e.printStackTrace();
    } catch (SQLException a) {
      a.printStackTrace();
    }
  }

  public boolean isValid() {
    String countQuery =
      "SELECT COUNT(*) FROM users WHERE Email = ? AND Password = ?";

    Connection connection = null;
    PreparedStatement countStmt = null;
    ResultSet countResult = null;

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      connection = DriverManager.getConnection(DB_URL);
      countStmt = connection.prepareStatement(countQuery);

      countStmt.setString(1, email);
      countStmt.setString(2, password);
      countResult = countStmt.executeQuery();

      if (countResult.next() && countResult.getInt(1) > 0) {
        return true; // Return true to indicate successful login
      }
    } catch (SQLException e) {
      e.printStackTrace();
    } catch (ClassNotFoundException a) {
      a.printStackTrace();
    } finally {
      try {
        if (countResult != null) countResult.close();
        if (countStmt != null) countStmt.close();
        if (connection != null) connection.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
    return false; // Return false if login is unsuccessful
  }

  public int UIType() {
    String userTypeQuery =
      "SELECT UserType FROM users WHERE Email = ? AND Password = ?";
    int uservalue = 0;
    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection connection = DriverManager.getConnection(DB_URL);
      PreparedStatement stmt = connection.prepareStatement(userTypeQuery);
      stmt.setString(1, email);
      stmt.setString(2, password);
      ResultSet rs = stmt.executeQuery();

      if (rs.next()) {
        System.out.println(rs.getInt("UserType"));
        uservalue = rs.getInt("UserType");
      }
    } catch (SQLException e) {
      e.printStackTrace();
    } catch (ClassNotFoundException a) {
      a.printStackTrace();
    }
    return uservalue;
  }

  public static int getID() {
    String IDQuery = "SELECT id FROM users WHERE Email = ?";
    int sessionUser = -1; // default to -1 if not found

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      try (
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(IDQuery)
      ) {
        //pstmt.setString(1, getEmail());
        pstmt.setString(1, "shaynejordaan@devcomm.co.za");
        try (ResultSet rs = pstmt.executeQuery()) {
          if (rs.next()) {
            sessionUser = rs.getInt("id");
          }
        }
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }
    return sessionUser;
  }

  private static String getEmail() {
    return ConnectionFactory.emailStatic;
  }

  public static String getUserDetails(int placenum) {
    String[] userDetails = new String[6];
    int type = 0;
    int addtype = 0;
    String query1 = "SELECT * FROM users WHERE id = ?";
    String query2 = "SELECT Address FROM";

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      try (
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(query1)
      ) {
        pstmt.setInt(1, getID());
        try (ResultSet rs = pstmt.executeQuery()) {
          if (rs.next()) {
            type = rs.getInt("UserType");
            userDetails[0] = rs.getString("Name");
            userDetails[1] = rs.getString("Surname");
            userDetails[2] = rs.getString("IDNumber");
          }
          if (type == 1) {
            addtype = rs.getInt("Pharmacy");
            userDetails[5] = rs.getString("Pharmacy");
          } else {
            userDetails[3] = rs.getString("Practice");
            addtype = rs.getInt("Clinic");
            userDetails[5] = rs.getString("Clinic");
          }
        }
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }
    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      if (type == 1) {
        PreparedStatement pstmt = conn.prepareStatement(
          query2 + " pharmacy WHERE id = ?"
        );
        pstmt.setInt(1, addtype);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
          userDetails[4] = rs.getString("Address");
        }
      } else {
        PreparedStatement pstmt = conn.prepareStatement(
          query2 + " clinic WHERE id = ?"
        );
        pstmt.setInt(1, addtype);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
          userDetails[4] = rs.getString("Address");
        }
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }

    return userDetails[placenum];
  }

  public static String[] Area() {
    String[] area = new String[70];
    String query = "SELECT * FROM area";
    int i = 0;

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement pstmt = conn.prepareStatement(query);
      ResultSet rs = pstmt.executeQuery();
      while (rs.next()) {
        area[i] = rs.getString("AreaName");
        i++;
      }
    } catch (SQLException | ClassNotFoundException e) {
      e.printStackTrace();
    }
    return area;
  }
  private static String selectedID;
  public static String getSelectedID() {
    return selectedID;
  }

  public static void setSelectedID(String selectedID) {
    ConnectionFactory.selectedID = selectedID;
  }

  public static String SinglePatientRetrieve(int placenum) {
    String[] patientData = new String[6];
    String query = "SELECT * FROM patient WHERE IDNumber = ?";

    try (
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(query)
    ) {
        pstmt.setString(1, selectedID);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            String name = rs.getString("Name");
            String surname = rs.getString("Surname");
            Date dob = rs.getDate("DOB");
            String id = rs.getString("IDNumber");
            int areaCode = rs.getInt("AreaCode");
            int pharmacy = rs.getInt("pharmacy");
            
            patientData[0] = name;
            patientData[1] = surname;
            patientData[2] = dob.toString();
            patientData[3] = id;
            patientData[4] = String.valueOf(areaCode);
            patientData[5] = String.valueOf(pharmacy);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return patientData[placenum];
  }

  public static String[] getMedicineTypesFromDatabase(){
    String[] medicineTypes = new String[6];
    String query = "SELECT MedicineTypeName FROM MedicineType";
    int count = 0;
    try{
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement pstmt = conn.prepareStatement(query);
      ResultSet rs = pstmt.executeQuery();
      while(rs.next()){
        medicineTypes[count] = rs.getString("MedicineTypeName");
        count++;
      }
    }catch(SQLException | ClassNotFoundException a){
      a.printStackTrace();
    }
    return medicineTypes;
  }

  public static String[] getMedicineDetails(String type){
    String[] medicineDetails = new String[60];
    int count = 0;
    String SelecttiveQuery = "SELECT Medicine.MedicineName, Medicine.Doses, Medicine.[Pack Size], Medicine.[Brand Name] " +
            "FROM Medicine " + 
            "INNER JOIN MedicineType ON Medicine.[Medcine Type] = MedicineType.ID " +
            "WHERE MedicineType.MedicineTypeName = ?";
    switch(type){
      case "Cough":
    
      count = 0;
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;    
        

      case "Muscle Ache":
    
      
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;
        
      case "Nausea":
    
      count = 0;
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;
      
      case "Fever":
    
      count = 0;
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;
        
      case "Fatigue":
      
      count = 0;
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;
        
      case "Headache":
      
      count = 0;
      try{
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
        Connection conn = DriverManager.getConnection(DB_URL);
        PreparedStatement pstmt = conn.prepareStatement(SelecttiveQuery);
        pstmt.setString(1, type);
        ResultSet rs = pstmt.executeQuery();
        while(rs.next()){
         medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
         + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
         count++; 
        }
      }catch(SQLException | ClassNotFoundException a){
        a.printStackTrace();
      }
      return medicineDetails;
        
      default:
    String query = "SELECT * FROM Medicine";
    count = 0;
    try{
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(DB_URL);
      PreparedStatement pstmt = conn.prepareStatement(query);
      ResultSet rs = pstmt.executeQuery();
      while(rs.next()){
       medicineDetails[count] = rs.getString("MedicineName") + " " + rs.getString("Doses") + " " 
       + rs.getString("Pack Size") + " " + rs.getString("Brand Name");
       count++; 
      }
    }catch(SQLException | ClassNotFoundException a){
      a.printStackTrace();
    }
    return medicineDetails;
    
}

}
}
  
 


