import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;

public class DoctorUI extends JFrame {
  private JPanel medicineInfoPanel;
  private JScrollPane scrollPane;
  private String patientName;
  private String patientSurname;
  private String patientIDNum;
  private String patientDOB;
  private String patientAddress;
  private String patientPharmacy;
  private Set<String> selectedMedicines = new HashSet<>();
  
  public DoctorUI() {
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(720, 480);
    setLocationRelativeTo(null);
    Home();
    setVisible(true);
  }

  private static String[] buttonLabels = {
    "Home",
    "Patient",
    "Medicine",
    "Patient Log",
  };

  public void Home() {
    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
    buttonPanel.setBackground(Color.WHITE);

    // Add buttons inside the button panel
    for (String label : buttonLabels) {
      JButton button = new JButton(label);
      button.addActionListener(new ButtonClickListener());
      button.setBackground(Color.WHITE);
      button.setBorderPainted(false);
      buttonPanel.add(button);
    }

    // Add buttonPanel to GridBagLayout panel
    gbc.gridx = 0;
    gbc.gridy = 0; // Keep at the top
    gbc.gridwidth = GridBagConstraints.REMAINDER; // Span across available space
    gbc.weightx = 0; // Do not stretch width
    gbc.weighty = 0; // Do not stretch vertically
    gbc.anchor = GridBagConstraints.NORTH; // Keep at the top
    gbc.fill = GridBagConstraints.NONE; // Keep buttons at natural size
    panel.add(buttonPanel, gbc);

    JPanel staticPanel = new JPanel(new GridBagLayout());
    staticPanel.setBackground(new Color(74, 119, 153));
    staticPanel.setPreferredSize(new Dimension(600, 400)); // Fixed size

    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = GridBagConstraints.REMAINDER;
    gbc.weightx = 1;
    gbc.weighty = 1;
    gbc.fill = GridBagConstraints.BOTH; // Allow full expansion
    gbc.insets = new Insets(50, 50, 50, 50);
    panel.add(staticPanel, gbc);

    GridBagConstraints gbc2 = new GridBagConstraints();

    JLabel name = new JLabel(" Name : " + ConnectionFactory.getUserDetails(0));
    name.setFont(new Font("Arial", Font.PLAIN, 20));
    gbc2.anchor = GridBagConstraints.FIRST_LINE_START;
    gbc2.weighty = 1;
    gbc2.weightx = 1;
    gbc2.insets = new Insets(20, 250, 0, 0);
    gbc2.gridheight = 1;
    staticPanel.add(name, gbc2);

    JLabel Surname = new JLabel(
      "Surname: " + ConnectionFactory.getUserDetails(1)
    );
    Surname.setFont(new Font("Arial", Font.PLAIN, 20));
    gbc2.gridy = 2;

    staticPanel.add(Surname, gbc2);

    JLabel num = new JLabel(
      "Practice Num :" + ConnectionFactory.getUserDetails(3)
    );
    num.setFont(new Font("Arial", Font.PLAIN, 20));
    gbc2.gridy++;
    gbc2.gridheight = 1;

    staticPanel.add(num, gbc2);

    JLabel nu = new JLabel("ID :" + ConnectionFactory.getUserDetails(2));
    num.setFont(new Font("Arial", Font.PLAIN, 24));
    gbc2.gridy++;

    staticPanel.add(nu, gbc2);

    JLabel Addres = new JLabel(
      "Adress : " + ConnectionFactory.getUserDetails(4)
    );
    num.setFont(new Font("Arial", Font.PLAIN, 20));
    gbc2.gridy++;

    staticPanel.add(Addres, gbc2);

    updatePanel(panel);
  }

  public void Patient() {
    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
    buttonPanel.setBackground(Color.WHITE);

    // Add buttons inside the button panel
    for (String label : buttonLabels) {
      JButton button = new JButton(label);
      button.addActionListener(new ButtonClickListener());
      button.setBackground(Color.WHITE);
      button.setBorderPainted(false);
      buttonPanel.add(button);
    }

    // Add buttonPanel to GridBagLayout panel
    gbc.gridx = 0;
    gbc.gridy = 0; // Keep at the top
    gbc.gridwidth = GridBagConstraints.REMAINDER; // Span across available space
    gbc.weightx = 0; // Do not stretch width
    gbc.weighty = 0; // Do not stretch vertically
    gbc.anchor = GridBagConstraints.NORTH; // Keep at the top
    gbc.fill = GridBagConstraints.NONE; // Keep buttons at natural size
    panel.add(buttonPanel, gbc);

    // === BLACK PANEL (Below Buttons) ===
    JPanel staticPanel = new JPanel();
    staticPanel.setBackground(new Color(74, 119, 153));
    staticPanel.setPreferredSize(new Dimension(600, 400)); // Fixed size

    gbc.gridx = 0;
    gbc.gridy = 1; // Below the buttons
    gbc.gridwidth = GridBagConstraints.REMAINDER; // Span across full width
    gbc.weightx = 1; // Allow width filling
    gbc.weighty = 1; // Take most of the vertical space
    gbc.fill = GridBagConstraints.BOTH; // Allow full expansion
    gbc.insets = new Insets(50, 50, 50, 50);
    panel.add(staticPanel, gbc);

    JButton patientButton = new JButton("New Patient");
    patientButton.setBackground(Color.WHITE);
    patientButton.setBorderPainted(false);
    gbc.anchor = GridBagConstraints.SOUTH;
    gbc.insets = new Insets(0, 0, 10, 0);
    panel.add(patientButton);

    patientButton.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          PatientFinder pat = new PatientFinder();
          dispose();
        }
      }
    );
    
    if(ExsistingPatientFinder.isPatientDataAvailable()){
      // Retrieve the SessionData instance
      
      if (ConnectionFactory.SinglePatientRetrieve(0) != null) {
        JLabel nameLabel = new JLabel("Name: " + ConnectionFactory.SinglePatientRetrieve(0));
        patientName = ConnectionFactory.SinglePatientRetrieve(0);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(nameLabel, gbc);

        JLabel surnameLabel = new JLabel("Surname: " + ConnectionFactory.SinglePatientRetrieve(1));
        patientSurname = ConnectionFactory.SinglePatientRetrieve(1);
        surnameLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(surnameLabel, gbc);

        JLabel idLabel = new JLabel("ID: " + ConnectionFactory.SinglePatientRetrieve(3));
        patientIDNum = ConnectionFactory.SinglePatientRetrieve(3);
        idLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(idLabel, gbc);

        JLabel dobLabel = new JLabel("DOB: " + ConnectionFactory.SinglePatientRetrieve(2));
        patientDOB = ConnectionFactory.SinglePatientRetrieve(2);
        dobLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(dobLabel, gbc);

        JLabel areaCodeLabel = new JLabel("Area Code: " + ConnectionFactory.SinglePatientRetrieve(4));
        patientAddress = ConnectionFactory.SinglePatientRetrieve(4);
        areaCodeLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(areaCodeLabel, gbc);

        JLabel pharmacyLabel = new JLabel("Pharmacy: " + ConnectionFactory.SinglePatientRetrieve(5));
        patientPharmacy = ConnectionFactory.SinglePatientRetrieve(5);
        pharmacyLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(pharmacyLabel, gbc);

        panel.revalidate();
        panel.repaint();
      } else {
        JLabel errorLabel = new JLabel("Error retrieving patient data.");
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        gbc.gridy++;
        staticPanel.add(errorLabel, gbc);
        panel.revalidate();
        panel.repaint();
      }
    }
    updatePanel(panel);
  }
  
  public void MedicinePanel() {
    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
    buttonPanel.setBackground(Color.WHITE);
    for (String label : buttonLabels) {
        JButton button = new JButton(label);
        button.addActionListener(new ButtonClickListener());
        button.setBackground(Color.WHITE);
        button.setBorderPainted(false);
        buttonPanel.add(button);
    }
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = GridBagConstraints.REMAINDER;
    gbc.weightx = 0;
    gbc.weighty = 0;
    gbc.anchor = GridBagConstraints.NORTH;
    gbc.fill = GridBagConstraints.NONE;
    panel.add(buttonPanel, gbc);

    // Search Bar
    JTextField searchBar = new JTextField(20);
    gbc.gridy = 1;
    gbc.insets = new Insets(10, 0, 10, 0);
    JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    searchPanel.setBackground(new Color(240, 240, 240));
    searchPanel.add(searchBar);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;
    gbc.insets = new Insets(10, 20, 10, 20);
    panel.add(searchPanel, gbc);

    // Symptom Checkboxes Panel
    JPanel symptomPanel = new JPanel(new GridLayout(0, 2));
    symptomPanel.setBackground(new Color(240, 240, 240));
    gbc.gridy = 2;
    gbc.weightx = 1;
    gbc.weighty = 0;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 0, 10, 0);
    panel.add(symptomPanel, gbc);

    // Create medicine info panel
    medicineInfoPanel = new JPanel(new GridLayout(0, 1));
    medicineInfoPanel.setBackground(new Color(240, 240, 240));
    
    // Create scroll pane
    scrollPane = new JScrollPane(medicineInfoPanel);
    scrollPane.setPreferredSize(new Dimension(600, 300));
    
    gbc.gridy = 3;
    gbc.weightx = 1;
    gbc.weighty = 1;
    gbc.fill = GridBagConstraints.BOTH;
    panel.add(scrollPane, gbc);

    // Add symptom checkboxes with listeners
    String[] symptoms = ConnectionFactory.getMedicineTypesFromDatabase();
    for (String symptom : symptoms) {
        JCheckBox checkBox = new JCheckBox(symptom);
        checkBox.addActionListener(new SymptomListener());
        symptomPanel.add(checkBox);
    }

    // Create medicine form dropdown
    String[] medicineForms = {
        "Tablet",
        "Capsule",
        "Liquid",
        "Suppository",
        "Powder",
        "Other"
    };
    
    JComboBox<String> formComboBox = new JComboBox<>(medicineForms);
    formComboBox.setPreferredSize(new Dimension(150, 25));
    
    JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    formPanel.setBackground(new Color(240, 240, 240));
    JLabel formLabel = new JLabel("Medicine Form:");
    formPanel.add(formLabel);
    formPanel.add(formComboBox);
    
    gbc.gridy = 4;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 20, 10, 20);
    panel.add(formPanel, gbc);

    // Initial medicine list (show all medicines)
    updateMedicineList("");
    JButton submitButton = new JButton("Submit");
    gbc.gridy = 5;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(10, 20, 10, 20);
    panel.add(submitButton, gbc);
    submitButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!selectedMedicines.isEmpty()) {
              String patientName = ConnectionFactory.SinglePatientRetrieve(0);
              String patientID = ConnectionFactory.SinglePatientRetrieve(3);
              String doctorName = ConnectionFactory.getUserDetails(0);
              String[] medicineNames = selectedMedicines.toArray(new String[0]);
              int patientsPharmacy = Integer.parseInt(ConnectionFactory.SinglePatientRetrieve(5));

              PerscriptionConnection perscriptionConnection = new PerscriptionConnection(patientName, doctorName, patientID, medicineNames, patientsPharmacy);
              perscriptionConnection.PerscriptionInsert();
              perscriptionConnection.InsertMedicineDetails();
            }
        }
    });

    updatePanel(panel);
}

private void updateMedicineList(String symptom) {
    // Clear existing medicines
    medicineInfoPanel.removeAll();
    
    // Get filtered medicines
    String[] medicineTypes = ConnectionFactory.getMedicineDetails(symptom);
    if (medicineTypes != null) {
        for (String type : medicineTypes) {
            if (type != null && !type.isEmpty()) {
                JPanel medicineBox = new JPanel(new BorderLayout());
                medicineBox.setBackground(new Color(240, 240, 240));
                
                JLabel medicineLabel = new JLabel(type);
                medicineBox.add(medicineLabel, BorderLayout.WEST);
                
                JCheckBox selectBox = new JCheckBox("Select");
                selectBox.setActionCommand(type); // Store medicine name in the checkbox
                selectBox.addActionListener(e -> {
                    JCheckBox source = (JCheckBox)e.getSource();
                    String medicineName = source.getActionCommand();
                    if (source.isSelected()) {
                        selectedMedicines.add(medicineName);
                    } else {
                        selectedMedicines.remove(medicineName);
                    }
                });
                medicineBox.add(selectBox, BorderLayout.EAST);
                
                medicineInfoPanel.add(medicineBox);
            }
        }
    }
    
    // Update display
    medicineInfoPanel.revalidate();
    medicineInfoPanel.repaint();
    scrollPane.revalidate();
    scrollPane.repaint();
}

private class ButtonClickListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        System.out.println(command + " Button Clicked");
        navigateBasedOnCommand(command);
    }

    private void navigateBasedOnCommand(String command) {
        switch (command) { 
            case "Home":
                Home();
                break;
            case "Patient":
                Patient();
                break;
            case "Medicine":
                MedicinePanel();
                break;
            case "Patient Log":
                break;
            default:
                System.out.println("Unknown command");
        }
    }
}

private class SymptomListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        String symptom = e.getActionCommand();
        System.out.println(symptom + " Button Clicked");
        updateMedicineList(symptom);
    }
}

private void updatePanel(JPanel panel) {
    getContentPane().removeAll();
    getContentPane().add(panel);
    revalidate();
    repaint();
}


}