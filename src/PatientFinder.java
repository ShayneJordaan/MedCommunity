import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class PatientFinder extends JFrame {

  public PatientFinder() {
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setSize(400, 200);
    setLocationRelativeTo(null);
    select();
    setVisible(true);
  }

  public void select() {
    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    //Create and add buttons to panel
    JButton exsitsbutton = new JButton("Existing Patient");
    JButton newPersonButton = new JButton("New Patient");
    gbc.anchor = GridBagConstraints.CENTER;
    gbc.fill = GridBagConstraints.BOTH;
    gbc.weightx = 1;
    gbc.weighty = 1;

    exsitsbutton.setBackground(Color.WHITE);
    exsitsbutton.setBorderPainted(false);
    newPersonButton.setBackground(Color.WHITE);
    newPersonButton.setBorderPainted(false);

    panel.add(exsitsbutton, gbc);
    panel.add(newPersonButton, gbc);

    exsitsbutton.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          ExsistingPatientFinder pat = new ExsistingPatientFinder();
          pat.exsitingForm();
          dispose();
        }
      }
    );
    newPersonButton.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          NewPatientFrame newPat = new NewPatientFrame();
          newPat.newPatientForm();
          dispose();
        }
      }
    );
    setContentPane(panel);
  }
}
