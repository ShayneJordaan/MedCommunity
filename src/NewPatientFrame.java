import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.*;
import javax.swing.*;

public class NewPatientFrame extends JFrame {

  private String patientName, patientSurname, patientID;
  private LocalDate DOB;
  private int AreaCode;

  String[] months = {
    "January",
    "February",
    "March",
    "April",
    "May",
    "June",
    "July",
    "August",
    "September",
    "October",
    "November",
    "December",
  };

  public NewPatientFrame() {
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(null);
    setSize(720, 720);
    newPatientForm();
    setVisible(true);
  }

  public void newPatientForm() {
    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();

    JLabel title = new JLabel("New Patient");
    title.setFont(new Font("Arial", Font.BOLD, 48));
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.gridwidth = 2;
    gbc.gridx = 0;
    gbc.gridy = 0; // <-- Title is in its own row (row 0)
    panel.add(title, gbc);

    gbc.gridwidth = 1; // Reset for normal fields

    // Add All components with thier contraints
    JLabel Lname = new JLabel("Name :");
    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridy = 10;
    gbc.gridx = 0;
    gbc.insets = new Insets(20, 0, 0, 10);
    panel.add(Lname, gbc);
    JTextField name = new JTextField(20);
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.gridx = 1;
    gbc.gridy = 10;
    gbc.insets = new Insets(20, 0, 0, 0);

    panel.add(name, gbc);

    JLabel Lsurname = new JLabel("Surname:");
    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridy++;
    gbc.gridx = 0;
    gbc.insets = new Insets(20, 0, 0, 10);
    panel.add(Lsurname, gbc);
    JTextField surname = new JTextField(20);
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.gridx = 1;
    panel.add(surname, gbc);

    JLabel LIDNum = new JLabel("Patients ID Number :");
    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridy++;
    gbc.gridx = 0;
    gbc.insets = new Insets(20, 0, 0, 10);
    panel.add(LIDNum, gbc);
    JTextField IDNum = new JTextField(20);
    gbc.gridx = 1;
    gbc.anchor = GridBagConstraints.CENTER;
    panel.add(IDNum, gbc);

    JLabel Lbirth = new JLabel("Date of Birth :");
    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridy++;
    gbc.gridx = 0;
    gbc.insets = new Insets(20, 0, 0, 10);
    panel.add(Lbirth, gbc);

    JComboBox<Integer> day = new JComboBox<>();
    JComboBox<String> month = new JComboBox<>();
    JComboBox<Integer> year = new JComboBox<>();
    month.setPreferredSize(new Dimension(100, 25));
    day.setPreferredSize(new Dimension(60, 25));
    year.setPreferredSize(new Dimension(80, 25));
    for (int i = 1; i <= 31; i++) {
      day.addItem(i);
    }
    for (String mnth : months) {
      month.addItem(mnth);
    }
    for (int i = 2025; i >= 2025 - 100; i--) {
      year.addItem(i);
    }
    JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
    datePanel.add(day);
    datePanel.add(month);
    datePanel.add(year);

    gbc.gridx = 1;
    gbc.gridwidth = 3;
    panel.add(datePanel, gbc);

    JLabel Lcity = new JLabel("City :");
    gbc.anchor = GridBagConstraints.WEST;
    gbc.gridy++;
    gbc.gridx = 0;
    gbc.insets = new Insets(20, 0, 0, 10);
    panel.add(Lcity, gbc);
    String[] area = ConnectionFactory.Area();
    JComboBox<String> areaCombo = new JComboBox<>();
    for (String item : area) {
      areaCombo.addItem(item);
    }
    //areaCombo.setEditable(true);
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.gridwidth = 0;
    panel.add(areaCombo, gbc);

    JButton newPatient = new JButton("New Patient");
    gbc.gridy++;

    newPatient.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          patientName = name.getText();
          patientSurname = surname.getText();
          patientID = IDNum.getText();
          DOB =
            LocalDate.of(
              (int) year.getSelectedItem(),
              month.getSelectedIndex() + 1,
              (int) day.getSelectedItem()
            );
          AreaCode = areaCombo.getSelectedIndex() + 1;
          ConnectionFactory con = new ConnectionFactory(
            patientName,
            patientSurname,
            patientID,
            AreaCode,
            DOB
          );
          con.PatientReg();
        }
      }
    );
    panel.add(newPatient, gbc);

    setContentPane(panel);
  }
}
