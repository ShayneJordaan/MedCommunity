# MedCommunity 🏥

**MedCommunity** is a Java-based healthcare management application designed to bridge the communication gap between **Doctors** and **Pharmacists**. By providing a digital platform for prescription handling, it ensures that patient medication is managed securely, accurately, and efficiently.

---

## 🌟 Key Features

* **Professional Role Separation:** Distinct interfaces for Doctors and Pharmacists to ensure a focused workflow.
* **Digital Prescription Issuance:** Doctors can create, sign, and send prescriptions directly to the system.
* **Real-time Pharmacy Queue:** Pharmacists can view a live list of pending prescriptions ready for fulfillment.
* **Patient Management:** Centralized storage of patient information and medication history.
* **Prescription Tracking:** Monitor the status of a script from the moment it is written until it is dispensed.

---

## 🛠️ Requirements

To run this project, you will need:
* **Java Development Kit (JDK):** Version 8 or higher.
* **SQL Database:** A database (such as MySQL) to store user, patient, and prescription records.
* **JDBC Driver:** The appropriate connector for your database (e.g., MySQL Connector/J).

---

## 🚀 Getting Started

1.  **Clone the Repository**
    ```bash
    git clone [https://github.com/ShayneJordaan/MedCommunity.git](https://github.com/ShayneJordaan/MedCommunity.git)
    ```

2.  **Database Configuration**
    Ensure your SQL server is active. You will need to set up your tables and update the connection strings in the Java source files with your local database username and password.

3.  **Compilation**
    Compile all Java files located in the source directory:
    ```bash
    javac *.java
    ```

4.  **Launch the Application**
    Run the main entry point to open the login screen:
    ```bash
    java Main
    ```

---

## 📖 Usage

### For Doctors
* Log in using your Doctor credentials.
* Search for an existing patient or register a new one.
* Select "Issue Prescription" to input medication details, dosage, and instructions.

### For Pharmacists
* Log in using your Pharmacist credentials.
* View the dashboard to see all active prescriptions.
* Update the status of a prescription to "Dispensed" once the patient has collected their medication.

---

## 🤝 Contributing

Contributions to improve the security or functionality of MedCommunity are welcome.
1.  **Fork** the project.
2.  Create your **Feature Branch** (`git checkout -b feature/AmazingFeature`).
3.  **Commit** your changes (`git commit -m 'Add some AmazingFeature'`).
4.  **Push** to the branch (`git push origin feature/AmazingFeature`).
5.  Open a **Pull Request**.

---

**Developed by:** [Shayne Jordaan](https://github.com/ShayneJordaan)