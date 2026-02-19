import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class MedLogin {

  private String emailS;
  private String passwordS;
  private String nameS;
  private String surnameS;
  private float pracNumD;
  private String IDD;
  private String workS;
  private String usertype;

  Image backgroundImage = new ImageIcon(
    "C:\\Users\\shayn\\OneDrive\\Documents\\Shaynes PAT Code\\download.jpeg"
  )
    .getImage();

  public void LoginPage() {
    //Add a frame and panel

    JFrame frame = new JFrame();
    frame.setTitle("MedLogin");
    frame.setSize(400, 400);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    JPanel panel = new JPanel(new GridBagLayout()) {
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
      }
    };
    frame.add(panel);

    // Create components
    JTextField email = new JTextField(20);
    JPasswordField password = new JPasswordField(20);
    JButton loginButton = new JButton("Login");
    JButton registerButton = new JButton("Register");

    // Set constraints and add components
    GridBagConstraints constraints = new GridBagConstraints();
    constraints.gridx = 0;
    constraints.gridy = 0;
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(email, constraints);
    constraints.gridx = 0;
    constraints.gridy = 1;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(password, constraints);
    constraints.gridx = 0;
    constraints.gridy = 2;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(loginButton, constraints);
    constraints.gridx = 0;
    constraints.gridy = 3;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(registerButton, constraints);

    // Add action listeners
    registerButton.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          RegisterPage();

          frame.dispose();
        }
      }
    );
    loginButton.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          emailS = email.getText();
          passwordS = new String(password.getPassword());
          ConnectionFactory con = new ConnectionFactory(emailS, passwordS);
          con.isValid();
          if (con.isValid()) {
            int ui = con.UIType();
            switch (ui) {
              case 1:
                PharmacyUI pui = new PharmacyUI();
                pui.goToHome();
                frame.dispose();
                break;
              case 2:
                DoctorUI dui = new DoctorUI();
                dui.Home();
                frame.dispose();
                break;
            }
          }
        }
      }
    );
    frame.repaint();
    frame.revalidate();
  }

  public void RegisterPage() {
    String[] userTypes = ConnectionFactory.InfoRetrieve(); // Call on the instance
    JComboBox<String> userType = new JComboBox<>(); // Create JComboBox

    // Populate the JComboBox with user types
    for (String type : userTypes) {
      userType.addItem(type); // Add each user type to the JComboBox
    }
    System.out.println(userType.getItemAt(0));
    // Add a frame and panel
    JFrame frame = new JFrame();
    frame.setTitle("Register");
    frame.setSize(425, 600);
    frame.setResizable(false);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
    JPanel panel = new JPanel(new GridBagLayout());
    frame.add(panel);

    // Create other components
    JTextField email = new JTextField(20);
    JPasswordField password = new JPasswordField(20);
    JTextField name = new JTextField(20);
    JTextField surname = new JTextField(20);
    JTextField practice = new JTextField(20);
    JTextField IDNum = new JTextField(20);
    JLabel label = new JLabel("Email : ");
    JLabel label2 = new JLabel("Password :");
    JLabel label3 = new JLabel("Name :");
    JLabel label4 = new JLabel("Surname :");
    JLabel label5 = new JLabel("UserType :");
    JLabel label6 = new JLabel("Pratice Number :");
    JLabel label7 = new JLabel("ID Number");
    JButton reg = new JButton("Register");

    // Set constraints and add components
    GridBagConstraints constraints = new GridBagConstraints();
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 0;
    constraints.weightx = 0;
    panel.add(label, constraints);
    constraints.gridx = 0;
    constraints.gridy = 0;
    constraints.weightx = 1;
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(email, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 1;
    constraints.weightx = 0;
    panel.add(label2, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 1;
    constraints.weightx = 1;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(password, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 2;
    constraints.weightx = 0;
    panel.add(label3, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 2;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(name, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 3;
    constraints.weightx = 0;
    panel.add(label4, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 3;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(surname, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 4;
    constraints.weightx = 0;
    panel.add(label5, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 4;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(userType, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 5;
    constraints.weightx = 0;
    panel.add(label6, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 5;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(practice, constraints);
    constraints.anchor = GridBagConstraints.WEST;
    constraints.gridx = 0;
    constraints.gridy = 6;
    constraints.weightx = 0;
    panel.add(label7, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridx = 0;
    constraints.gridy = 6;
    constraints.insets = new Insets(10, 0, 0, 0);
    panel.add(IDNum, constraints);
    constraints.anchor = GridBagConstraints.CENTER;
    constraints.gridy = 7;
    constraints.gridy = 10;
    panel.add(reg, constraints);

    //add Actions For Iterracting

    reg.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          emailS = email.getText();
          passwordS = new String(password.getPassword());
          nameS = name.getText();
          surnameS = surname.getText();
          pracNumD = Float.parseFloat(practice.getText());
          IDD = IDNum.getText();
          usertype = userType.getSelectedItem().toString();
          ConnectionFactory user = new ConnectionFactory(usertype);
          frame.dispose();
          WorkLocal();
        }
      }
    );
  }

  public void WorkLocal() {
    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);

    JPanel panel = new JPanel(new GridBagLayout());
    frame.add(panel);
    frame.setSize(500, 1000);
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.anchor = GridBagConstraints.NORTH;
    gbc.weighty = 0;
    gbc.insets = new Insets(10, 0, 0, 0);
    JTextField search = new JTextField(30);

    panel.add(search, gbc);
    JButton button = new JButton("Next");
    gbc.gridx = 10;
    panel.add(button, gbc);
    String[] data = ConnectionFactory.LocalRetrieve();

    JList<String> list = new JList<>(data);
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.weightx = 1.0;
    gbc.weighty = 1.0;
    gbc.fill = GridBagConstraints.BOTH;

    panel.add(list, gbc);

    // add all actions needed
    search.addActionListener(
      new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
          String query = search.getText().toLowerCase();
          ArrayList<String> filteredData = new ArrayList<>();
          for (String item : data) {
            if (item.toLowerCase().contains(query)) {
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
          String address = list.getSelectedValue(); // Get the final selected value when the button is clicked
          if (address != null) {
            System.out.println("Selected address: " + address);
            ConnectionFactory com = new ConnectionFactory(
              emailS,
              passwordS,
              nameS,
              surnameS,
              pracNumD,
              IDD,
              address // Use the selected address
            );
            com.registerUser();
          } else {
            System.out.println("No address selected");
          }
        }
      }
    );
  }
}
