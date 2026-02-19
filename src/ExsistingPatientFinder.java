import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;

public class ExsistingPatientFinder extends JFrame {

  private String[] rawData;
  private String[] displayData;
  private static boolean isPatientDataAvailable = false;

  public ExsistingPatientFinder() {
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(null);
    setSize(720, 720);
    exsitingForm();
    setVisible(true);
  }

  public void exsitingForm() {
    JPanel panel = new JPanel(new GridBagLayout());

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.anchor = GridBagConstraints.NORTH;
    gbc.weighty = 0;
    gbc.insets = new Insets(10, 0, 0, 0);
    JTextField search = new JTextField(30);

    panel.add(search, gbc);
    JButton button = new JButton("Next");
    gbc.gridx = 10;
    panel.add(button, gbc);

    // Get raw data from database
    rawData = ConnectionFactory.AllPatientRetrive();
    
    // Convert to display format
    displayData = formatPatientData(rawData);

    JList<String> list = new JList<>(displayData);
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.weightx = 1.0;
    gbc.weighty = 1.0;
    gbc.fill = GridBagConstraints.BOTH;

    panel.add(list, gbc);

    // Search functionality
    search.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          String query = search.getText().toLowerCase();
          ArrayList<String> filteredData = new ArrayList<>();
          for (String item : displayData) {
            if (item != null && item.toLowerCase().contains(query)) {
              filteredData.add(item);
            }
          }
          list.setListData(filteredData.toArray(new String[0]));
        }
      }
    );

    button.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          String selected = list.getSelectedValue();
          if (selected != null) {
            // Get the selected patient's full data
            int selectedIndex = getPatientIndex(selected);
            if (selectedIndex >= 0) {
              String name = rawData[selectedIndex];
              String surname = rawData[selectedIndex + 1];
              String dob = rawData[selectedIndex + 2];
              String id = rawData[selectedIndex + 3];
              
              ConnectionFactory.setSelectedID(id);
              dispose();
              isPatientDataAvailable = true;
              DoctorUI doctorUI = new DoctorUI();
              doctorUI.Patient();

            }
          }
        }
      }
    );

    setContentPane(panel);
  }

  
  private String[] formatPatientData(String[] rawData) {
    ArrayList<String> formatted = new ArrayList<>();
    
    for (int i = 0; i < rawData.length; i += 4) {
      if (rawData[i] != null) {
        String displayString = rawData[i] + " " + rawData[i + 1] + " - " + rawData[i + 2] + " - " + rawData[i + 3];
        formatted.add(displayString);
      }
    }
    
    return formatted.toArray(new String[0]);
  }

  private int getPatientIndex(String displayItem) {
    for (int i = 0; i < displayData.length; i++) {
      if (displayItem.equals(displayData[i])) {
        return i * 4; 
      }
    }
    return -1;
  }
  public static boolean isPatientDataAvailable(){
    return isPatientDataAvailable;
}
}
