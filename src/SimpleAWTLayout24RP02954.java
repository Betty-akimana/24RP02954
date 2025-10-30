import java.awt.*;
import java.awt.event.*;

public class SimpleAWTLayout24RP02954 extends Frame implements ActionListener {
    private TextField usernameField;
    private TextField passwordField;
    private Button loginButton;
    private Label titleLabel, usernameLabel, passwordLabel;
    private Panel mainPanel, inputPanel, buttonPanel;

    // Predefined credentials (you can change these)
    private final String VALID_USERNAME = "admin";
    private final String VALID_PASSWORD = "password123";

    public SimpleAWTLayout24RP02954() {
        // Set up the main frame
        setTitle("Simple AWT Layout 24RP02954 - Login Page");
        setSize(400, 300);
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));

        // Initialize components
        initializeComponents();

        // Add window listener to handle closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Center the window on screen
        centerWindow();
        setVisible(true);
    }

    private void initializeComponents() {
        // Create main panel with some padding
        mainPanel = new Panel();
        mainPanel.setLayout(new BorderLayout(10, 20));
        mainPanel.setBackground(new Color(245, 245, 245));

        // Create title label
        titleLabel = new Label("SIMPLE JAVA AWT LAYOUT", Label.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.BLUE);

        Label loginTitle = new Label("LOGIN PAGE", Label.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 16));
        loginTitle.setForeground(Color.DARK_GRAY);

        Panel titlePanel = new Panel();
        titlePanel.setLayout(new GridLayout(2, 1));
        titlePanel.add(titleLabel);
        titlePanel.add(loginTitle);

        // Create input panel
        inputPanel = new Panel();
        inputPanel.setLayout(new GridLayout(4, 2, 10, 10));
        inputPanel.setBackground(new Color(245, 245, 245));

        // Username field
        usernameLabel = new Label("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField = new TextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));

        // Password field
        passwordLabel = new Label("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField = new TextField(20);
        passwordField.setEchoChar('*'); // Mask password input
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        // Add components to input panel with some spacing
        inputPanel.add(new Label()); // Empty cell for spacing
        inputPanel.add(new Label());
        inputPanel.add(usernameLabel);
        inputPanel.add(usernameField);
        inputPanel.add(passwordLabel);
        inputPanel.add(passwordField);
        inputPanel.add(new Label()); // Empty cell for spacing
        inputPanel.add(new Label());

        // Create login button
        buttonPanel = new Panel();
        buttonPanel.setLayout(new FlowLayout());
        loginButton = new Button("LOGIN");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);

        // Make button larger
        loginButton.setPreferredSize(new Dimension(100, 35));
        buttonPanel.add(loginButton);

        // Add all components to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add main panel to frame with padding
        add(mainPanel, BorderLayout.CENTER);
    }

    private void centerWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension windowSize = getSize();
        int x = (screenSize.width - windowSize.width) / 2;
        int y = (screenSize.height - windowSize.height) / 2;
        setLocation(x, y);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            authenticateUser();
        }
    }

    private void authenticateUser() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        // Check if fields are empty
        if (username.isEmpty() || password.isEmpty()) {
            showWarningDialog("Please enter both username and password!");
            return;
        }

        // Validate credentials
        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            // Successful login
            showSuccessDialog("Welcome, " + username + "! Login successful.");
            clearFields();
        } else {
            // Failed login
            showWarningDialog("Invalid credentials! Please enter correct username and password.");
            passwordField.setText(""); // Clear password field
            passwordField.requestFocus(); // Set focus back to password field
        }
    }

    private void showSuccessDialog(String message) {
        Dialog successDialog = new Dialog(this, "Success - Simple AWT Layout 24RP02954", true);
        successDialog.setLayout(new FlowLayout());
        successDialog.setSize(350, 120);
        successDialog.setBackground(new Color(240, 255, 240));

        Label messageLabel = new Label(message);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        Button okButton = new Button("OK");
        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                successDialog.dispose();
            }
        });

        successDialog.add(messageLabel);
        successDialog.add(okButton);

        // Center dialog relative to parent frame
        Point parentLocation = getLocation();
        Dimension parentSize = getSize();
        Dimension dialogSize = successDialog.getSize();
        int x = parentLocation.x + (parentSize.width - dialogSize.width) / 2;
        int y = parentLocation.y + (parentSize.height - dialogSize.height) / 2;
        successDialog.setLocation(x, y);

        successDialog.setVisible(true);
    }

    private void showWarningDialog(String message) {
        Dialog warningDialog = new Dialog(this, "Warning - Simple AWT Layout 24RP02954", true);
        warningDialog.setLayout(new FlowLayout());
        warningDialog.setSize(400, 120);
        warningDialog.setBackground(new Color(255, 240, 240));

        Label messageLabel = new Label(message);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        messageLabel.setForeground(Color.RED);

        Button okButton = new Button("OK");
        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                warningDialog.dispose();
            }
        });

        warningDialog.add(messageLabel);
        warningDialog.add(okButton);

        // Center dialog relative to parent frame
        Point parentLocation = getLocation();
        Dimension parentSize = getSize();
        Dimension dialogSize = warningDialog.getSize();
        int x = parentLocation.x + (parentSize.width - dialogSize.width) / 2;
        int y = parentLocation.y + (parentSize.height - dialogSize.height) / 2;
        warningDialog.setLocation(x, y);

        warningDialog.setVisible(true);
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        usernameField.requestFocus();
    }

    public static void main(String[] args) {
        // Set system look and feel for better appearance
        try {
            System.setProperty("sun.awt.noerasebackground", "true");
        } catch (Exception e) {
            // Ignore any exceptions related to look and feel
        }

        new SimpleAWTLayout24RP02954();
    }
}