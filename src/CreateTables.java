import java.sql.*;

public class CreateTables {

  static final String DB_URL =
    "C:\\Users\\shayn\\OneDrive\\Documents\\Shaynes PAT Code\\MedCommun.accdb";

  public static void createTables() {
    String createUserType =
      "CREATE TABLE usertype (" +
      "id COUNTER PRIMARY KEY ," +
      "TypeName VARCHAR(255)," +
      "ShortCode char(1)" +
      ")";

    String createUsers =
      "CREATE TABLE users (" +
      "id COUNTER PRIMARY KEY ," +
      "Name VARCHAR(255)," +
      "Surname VARCHAR(255)," +
      "Email VARCHAR(255)," +
      "Password VARCHAR(255)," +
      "UserType int," +
      "Pharmacy int," +
      "Clinic int," +
      "Practice VARCHAR(255)," +
      "IDNumber VARCHAR(255)," +
      "FOREIGN KEY (UserType) REFERENCES usertype(id)," +
      "FOREIGN KEY (Pharmacy) REFERENCES pharmacy(id)," +
      "FOREIGN KEY (Clinic) REFERENCES clinic(id)" +
      ")";

    String createPatient =
      "CREATE TABLE patient (" +
      "id COUNTER PRIMARY KEY ," +
      "Name VARCHAR(255)," +
      "Surname VARCHAR(255)," +
      "DOB DateTime," +
      "IDNumber VARCHAR(255)," +
      "pharmacy int," +
      "AreaCode int," +
      "FOREIGN KEY (pharmacy) REFERENCES pharmacy(id)," +
      "FOREIGN KEY (AreaCode) REFERENCES area(id)" +
      ")";

    String createPharmacy =
      "CREATE TABLE pharmacy (" +
      "id COUNTER PRIMARY KEY ," +
      "Name VARCHAR(255)," +
      "Address VARCHAR(255)," +
      "AreaCode int," +
      "PFtype int," +
      "FOREIGN KEY (AreaCode) REFERENCES area(id)," +
      "FOREIGN KEY (PFtype) REFERENCES usertype(id)" +
      ")";

    String createArea =
      "CREATE TABLE area (" +
      "id COUNTER PRIMARY KEY ," +
      "AreaName VARCHAR(255)" +
      ")";

    String createPharmacyType =
      "CREATE TABLE pharmacytype (" +
      "id COUNTER PRIMARY KEY ," +
      "TypeName VARCHAR(255)" +
      ")";

    String createClinic =
      "CREATE TABLE clinic (" +
      "id COUNTER PRIMARY KEY ," +
      "Name VARCHAR(255)," +
      "Address VARCHAR(255)," +
      "AreaCode int," +
      "FOREIGN KEY (AreaCode) REFERENCES area(id)" +
      ")";

    try {
      Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
      Connection conn = DriverManager.getConnection(
        "jdbc:ucanaccess://" + DB_URL
      );
      Statement stmt = conn.createStatement();
      stmt.executeUpdate(createArea);
      stmt.executeUpdate(createUserType);
      stmt.executeUpdate(createPharmacyType);
      stmt.executeUpdate(createPharmacy);
      stmt.executeUpdate(createClinic);
      stmt.executeUpdate(createUsers);
      stmt.executeUpdate(createPatient);
      stmt.close();
      conn.close();
    } catch (ClassNotFoundException e) {
      System.err.println("ClassNotFoundException: " + e.getMessage());
    } catch (SQLException e) {
      System.err.println("SQLException: " + e.getMessage());
    }
  }

  public static void main(String[] args) {
    createTables();
  }
}
