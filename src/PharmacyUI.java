import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

/**
 * PharmacyUI provides the main user interface for pharmacists to manage prescriptions and patient queues.
 * It allows viewing, processing, and completing prescription orders in a pharmacy setting.
 * 
 * Key Features:
 * - View and manage prescription queue
 * - Process and complete prescriptions
 * - View patient and medication details
 * - Navigate between different pharmacy functions
 */
public class PharmacyUI extends JFrame {

  private String[] buttonLabels = { "Home", "Inbox", "Pharmacy Info", "Queue" };
  private String pharmacyID = ConnectionFactory.getUserDetails(5); // Assuming index 0 returns the user ID
  private String pharmacistID = ConnectionFactory.getUserDetails(0); // Assuming index 0 returns the user ID

  /**
   * Constructs a new PharmacyUI instance and initializes the UI components.
   */
  public PharmacyUI() {
    setTitle("Pharmacy UI");
    setSize(700, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null); // Center the frame on the screen
    goToHome();
    setVisible(true); // Make the frame visible
  }

  public void goToHome() {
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

    

    JLabel userIDNumLabel = new JLabel("ID :" + ConnectionFactory.getUserDetails(2));
    userIDNumLabel.setFont(new Font("Arial", Font.PLAIN, 24));
    gbc2.gridy++;

    staticPanel.add(userIDNumLabel, gbc2);

    JLabel Addres = new JLabel(
      "Address : " + ConnectionFactory.getUserDetails(4)
    );
    Addres.setFont(new Font("Arial", Font.PLAIN, 20));
    gbc2.gridy++;

    staticPanel.add(Addres, gbc2);

    updatePanel(panel);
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
          goToHome();
          break;
        case "Inbox":
          goToInbox();
          break;
        case "Pharmacy Info":
          goToPharmacyInfo();
          break;
        case "Queue":
          goToQueue();
          break;
        default:
          System.out.println("Unknown command");
      }
    }
  }

  public void goToInbox() {
    JPanel Mainpanel = new JPanel(new GridBagLayout());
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

    
    gbc.gridx = 0;
    gbc.gridy = 0; 
    gbc.gridwidth = GridBagConstraints.REMAINDER; 
    gbc.weightx = 0; 
    gbc.weighty = 0; 
    gbc.anchor = GridBagConstraints.NORTH; 
    gbc.fill = GridBagConstraints.NONE; 
    Mainpanel.add(buttonPanel, gbc);

    // Create the main prescription panel with scroll pane
JPanel perscriptionPanel = new JPanel(new GridBagLayout());
perscriptionPanel.setBackground(Color.WHITE);

JScrollPane scrollPane = new JScrollPane(perscriptionPanel);
scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

// Add scroll pane to Mainpanel
gbc.gridx = 0;
gbc.gridy = 1;
gbc.gridwidth = GridBagConstraints.REMAINDER;
gbc.weightx = 1;
gbc.weighty = 1;
gbc.fill = GridBagConstraints.BOTH;
gbc.insets = new Insets(50, 50, 50, 50);
Mainpanel.add(scrollPane, gbc);

    // Get all prescriptions for this pharmacy
    String[][] prescriptions = PerscriptionConnection.getPerscriptionsDetails(Integer.parseInt(pharmacyID));

    // Create a panel for each prescription
    for (int i = 0; i < prescriptions.length; i++) {
        if (prescriptions[i][0] == null) break; // Stop when we reach empty entries
        
        JPanel perscriptionInfo = new JPanel(new GridBagLayout());
        perscriptionInfo.setBackground(Color.WHITE);
        perscriptionInfo.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        GridBagConstraints gbc2 = new GridBagConstraints();
        
        // Add patient name
        JLabel nameLabel = new JLabel("Patient: " + prescriptions[i][0]);
        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.weightx = 1;
        gbc2.anchor = GridBagConstraints.WEST;
        perscriptionInfo.add(nameLabel, gbc2);
        
        // Add ID number
        JLabel idLabel = new JLabel("ID: " + prescriptions[i][1]);
        gbc2.gridx = 1;
        gbc2.gridy = 0;
        gbc2.weightx = 1;
        gbc2.anchor = GridBagConstraints.WEST;
        perscriptionInfo.add(idLabel, gbc2);
        
        // Add doctor name
        JLabel doctorLabel = new JLabel("Doctor: " + prescriptions[i][2]);
        gbc2.gridx = 2;
        gbc2.gridy = 0;
        gbc2.weightx = 1;
        gbc2.anchor = GridBagConstraints.WEST;
        perscriptionInfo.add(doctorLabel, gbc2);
        
        // Add status
        JLabel statusLabel = new JLabel("Status: " + prescriptions[i][4]);
        gbc2.gridx = 3;
        gbc2.gridy = 0;
        gbc2.weightx = 1;
        gbc2.anchor = GridBagConstraints.WEST;
        perscriptionInfo.add(statusLabel, gbc2);
        
        // Add buttons
        JPanel prescriptionButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton acceptButton = new JButton("Accept");
        JButton declineButton = new JButton("Decline");
        prescriptionButtonPanel.add(acceptButton);
        prescriptionButtonPanel.add(declineButton);
        int prescriptionID = PerscriptionConnection.getPerscriptionID(prescriptions[i][1]);
        acceptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              PerscriptionConnection.updatePrescriptionStatus(prescriptionID);
              //PerscriptionConnection.updatePrescitionTable();
            }
        });
        
        
        gbc2.gridx = 4;
        gbc2.gridy = 0;
        gbc2.weightx = 0;
        gbc2.fill = GridBagConstraints.NONE;
        perscriptionInfo.add(prescriptionButtonPanel, gbc2);
        

        JList<String> prescriptionList = new JList<>(PerscriptionConnection.getMedicineDetails(prescriptions[i][1]));
        gbc2.fill = GridBagConstraints.VERTICAL;
        gbc2.anchor = GridBagConstraints.CENTER;
        gbc2.gridx = 1;
        gbc2.weightx = 2;
        gbc2.gridy = 1;
        perscriptionInfo.add(prescriptionList, gbc2);
        
        // Add the prescription panel to the main panel
        GridBagConstraints gbc3 = new GridBagConstraints();
        gbc3.gridx = 0;
        gbc3.gridy = i;
        gbc3.weightx = 1;
        gbc3.weighty = 0;
        gbc3.fill = GridBagConstraints.HORIZONTAL;
        gbc3.insets = new Insets(10, 10, 10, 10);
        perscriptionPanel.add(perscriptionInfo, gbc3);
    }
    updatePanel(Mainpanel);
  }

  public void goToPharmacyInfo() {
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

    // === 🔹 BLACK PANEL (Below Buttons) ===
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

    updatePanel(panel);
  }

  /**
   * Displays the prescription queue interface, showing all active prescriptions that need processing.
   * The queue is displayed as a scrollable list of prescription cards, each containing:
   * - Patient and doctor information
   * - Prescription status
   * - List of prescribed medications
   * - Action buttons (Complete/View Details)
   */
  public void goToQueue() {
    // Main container panel using GridBagLayout for flexible component positioning
    JPanel mainPanel = new JPanel(new GridBagLayout());
    mainPanel.setBackground(Color.WHITE);
    GridBagConstraints gbc = new GridBagConstraints();
    
    // Navigation button panel at the top of the screen
    JPanel buttonPanel = new JPanel(new GridBagLayout());
    buttonPanel.setBackground(Color.WHITE);
    
    // Dynamically create navigation buttons from buttonLabels array
    // Each button allows switching between different views (Home, Inbox, etc.)
    for (String label : buttonLabels) {
        JButton button = new JButton(label);
        button.addActionListener(new ButtonClickListener());
        buttonPanel.add(button);
    }
    
    // Position the navigation panel at the top of the main panel
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = GridBagConstraints.REMAINDER;  // Span full width
    gbc.weightx = 1;                              // Allow horizontal expansion
    gbc.fill = GridBagConstraints.HORIZONTAL;     // Fill horizontal space
    mainPanel.add(buttonPanel, gbc);
    
    // Create a scrollable panel to hold all queue items
    JPanel queuePanel = new JPanel();
    queuePanel.setLayout(new BoxLayout(queuePanel, BoxLayout.Y_AXIS));
    queuePanel.setBackground(Color.WHITE);
    
    // Add top margin to the queue items
    queuePanel.add(Box.createVerticalStrut(20));
    
    // Fetch queue items from the database for the current pharmacist
    // Queue items are prescriptions that are in 'In Queue' status
    System.out.println("Fetching queue for Pharmacy ID: " + pharmacyID);
    String[][] queueItems = PerscriptionConnection.getQueueItems(ConnectionFactory.getID());
    System.out.println("Number of queue items: " + queueItems.length);
    for (int i = 0; i < queueItems.length && queueItems[i][0] != null; i++) {
        System.out.println("Item " + i + ": " + String.join(", ", queueItems[i]));
    }
    
    // Add queue items to the queuePanel
    for (int i = 0; i < queueItems.length && queueItems[i][0] != null; i++) {
        // Create a final copy of the loop variable for use in lambda
        final int itemIndex = i;
        // Create item panel
        // Create main item panel with border and padding
        JPanel itemPanel = new JPanel(new GridBagLayout());
        itemPanel.setBackground(new Color(248, 249, 250)); // Light gray background
        itemPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1), // Light border
            BorderFactory.createEmptyBorder(10, 15, 10, 15) // Padding
        ));
        itemPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        
        GridBagConstraints itemGbc = new GridBagConstraints();
        itemGbc.anchor = GridBagConstraints.WEST;
        itemGbc.insets = new Insets(3, 5, 3, 15); // Consistent spacing
        
        // Left column - Patient and Doctor Info
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setOpaque(false);
        GridBagConstraints infoGbc = new GridBagConstraints();
        infoGbc.anchor = GridBagConstraints.WEST;
        infoGbc.insets = new Insets(2, 0, 2, 0);
        infoGbc.gridx = 0;
        
        // Patient Name with icon
        JLabel patientLabel = new JLabel(queueItems[i][0]);
        patientLabel.setFont(patientLabel.getFont().deriveFont(Font.BOLD, 14f));
        infoPanel.add(patientLabel, infoGbc);
        
        // Doctor Name with icon
        infoGbc.gridy++;
        JLabel doctorLabel = new JLabel(queueItems[i][2]);
        infoPanel.add(doctorLabel, infoGbc);
        
        // Status with colored indicator
        infoGbc.gridy++;
        JLabel statusLabel = new JLabel(queueItems[i][4]); // Yellow dot for in-progress
        statusLabel.setForeground(new Color(102, 102, 102));
        infoPanel.add(statusLabel, infoGbc);
        
        itemGbc.gridx = 0;
        itemGbc.gridy = 0;
        itemGbc.weightx = 0.3;
        itemGbc.fill = GridBagConstraints.VERTICAL;
        itemPanel.add(infoPanel, itemGbc);
        
        // Middle column - Medicine List with scroll
        JPanel medPanel = new JPanel(new BorderLayout());
        medPanel.setOpaque(false);
        JLabel medTitle = new JLabel("Medications:");
        medTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 5, 0));
        medPanel.add(medTitle, BorderLayout.NORTH);
        
        JList<String> medList = new JList<>(PerscriptionConnection.getMedicineDetails(queueItems[i][1]));
        medList.setBackground(new Color(248, 249, 250));
        medList.setSelectionBackground(new Color(220, 220, 220));
        medList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
                return label;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(medList);
        scrollPane.setPreferredSize(new Dimension(200, 80));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(206, 212, 218)));
        medPanel.add(scrollPane, BorderLayout.CENTER);
        
        itemGbc.gridx = 1;
        itemGbc.weightx = 0.5;
        itemGbc.fill = GridBagConstraints.BOTH;
        itemPanel.add(medPanel, itemGbc);
        
        // Right column - Action Buttons
        JPanel actionButtonsPanel = new JPanel(new GridBagLayout());
        actionButtonsPanel.setOpaque(false);
        GridBagConstraints btnGbc = new GridBagConstraints();
        btnGbc.insets = new Insets(5, 5, 5, 5);
        btnGbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Complete Button with icon
        JButton completeButton = new JButton("✓ Complete");
        completeButton.setBackground(new Color(40, 167, 69)); // Green color
        completeButton.setForeground(Color.WHITE);
        completeButton.setFocusPainted(false);
        completeButton.addActionListener(e -> {
            // Add complete button action here
            JOptionPane.showMessageDialog(this, "Marking prescription as complete for: " + queueItems[itemIndex][0]);
        });
        
        // View Details Button
        JButton detailsButton = new JButton("🔍 View Details");
        detailsButton.setBackground(new Color(23, 162, 184)); // Blue color
        detailsButton.setForeground(Color.WHITE);
        detailsButton.setFocusPainted(false);
        detailsButton.addActionListener(e -> {
            // Add view details action here
            JOptionPane.showMessageDialog(this, "Viewing details for: " + queueItems[itemIndex][0]);
        });
        
        btnGbc.gridy = 0;
        actionButtonsPanel.add(completeButton, btnGbc);
        btnGbc.gridy = 1;
        actionButtonsPanel.add(detailsButton, btnGbc);
        
        itemGbc.gridx = 2;
        itemGbc.weightx = 0.2;
        itemGbc.fill = GridBagConstraints.VERTICAL;
        itemPanel.add(actionButtonsPanel, itemGbc);
        
        // Add item panel to queue panel with spacing
        queuePanel.add(itemPanel);
        queuePanel.add(Box.createRigidArea(new Dimension(0, 10))); // Slightly larger spacing
    }
    
    // Create scroll pane for the queue panel
    JScrollPane scrollPane = new JScrollPane(queuePanel);
    scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    
    // Add scroll pane to main panel
    gbc.gridy = 1;
    gbc.weighty = 1;
    gbc.fill = GridBagConstraints.BOTH;
    gbc.insets = new Insets(20, 20, 20, 20);
    mainPanel.add(scrollPane, gbc);
    
    updatePanel(mainPanel);
}


  private void updatePanel(JPanel panel) {
    getContentPane().removeAll();
    getContentPane().add(panel);
    revalidate();
    repaint();
  }

  public static void main(String[] args) {
    PharmacyUI ui = new PharmacyUI();
    ui.goToHome();
  }
}
