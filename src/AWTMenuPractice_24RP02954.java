import java.awt.*;
import java.awt.event.*;

public class AWTMenuPractice_24RP02954 {
    private Frame mainFrame;
    private Panel loginPanel;
    private Panel studentPanel;
    private Panel currentPanel;
    private MenuBar menuBar;

    public AWTMenuPractice_24RP02954() {
        prepareGUI();
    }

    public static void main(String[] args) {
        AWTMenuPractice_24RP02954 awtMenuPractice = new AWTMenuPractice_24RP02954();
        awtMenuPractice.showLoginPage();
    }

    private void prepareGUI() {
        // Create main frame
        mainFrame = new Frame("AWT MENU Practice - 24RP02954");
        mainFrame.setSize(600, 400);
        mainFrame.setLayout(new BorderLayout());

        // Create menu bar
        createMenuBar();

        // Create panels
        createLoginPanel();
        createStudentPanel();

        // Handle closing
        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        mainFrame.setVisible(true);
    }

    private void createMenuBar() {
        menuBar = new MenuBar();

        // Pages menu
        Menu pagesMenu = new Menu("Pages");
        MenuItem loginMenuItem = new MenuItem("Login");
        MenuItem studentMenuItem = new MenuItem("Student");

        // Menu actions
        loginMenuItem.addActionListener(e -> showLoginPage());
        studentMenuItem.addActionListener(e -> showStudentPage());

        pagesMenu.add(loginMenuItem);
        pagesMenu.add(studentMenuItem);

        // Edit and Help menus
        Menu editMenu = new Menu("Edit");
        Menu helpMenu = new Menu("Help");

        menuBar.add(pagesMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        mainFrame.setMenuBar(menuBar);
    }

    private void createLoginPanel() {
        loginPanel = new Panel(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        Label titleLabel = new Label("2LE JAVA AWT LAYOUT", Label.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        loginPanel.add(titleLabel, gbc);

        Label subTitleLabel = new Label("LOGIN PAGE", Label.CENTER);
        subTitleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridy = 1;
        loginPanel.add(subTitleLabel, gbc);

        // Username
        Label usernameLabel = new Label("Username:");
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        loginPanel.add(usernameLabel, gbc);

        TextField usernameField = new TextField(15);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        loginPanel.add(usernameField, gbc);

        // Password
        Label passwordLabel = new Label("Password:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.EAST;
        loginPanel.add(passwordLabel, gbc);

        TextField passwordField = new TextField(15);
        passwordField.setEchoChar('*');
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        loginPanel.add(passwordField, gbc);

        // Login Button
        Button loginButton = new Button("LOGIN");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        loginPanel.add(loginButton, gbc);

        // ✅ Add button functionality
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equalsIgnoreCase("admin") && password.equals("1234")) {
                showStudentPage();
            } else {
                showErrorDialog("Invalid username or password!");
            }
        });
    }

    private void createStudentPanel() {
        studentPanel = new Panel(new BorderLayout());
        studentPanel.setBackground(Color.WHITE);

        Label studentLabel = new Label("AKIMANIMPAYE Betty - 24RP02954", Label.CENTER);
        studentLabel.setFont(new Font("Arial", Font.BOLD, 20));
        studentLabel.setForeground(Color.BLUE);

        studentPanel.add(studentLabel, BorderLayout.CENTER);
    }

    private void showLoginPage() {
        if (currentPanel != null) {
            mainFrame.remove(currentPanel);
        }
        currentPanel = loginPanel;
        mainFrame.add(currentPanel, BorderLayout.CENTER);
        mainFrame.validate();
        mainFrame.repaint();
    }

    private void showStudentPage() {
        if (currentPanel != null) {
            mainFrame.remove(currentPanel);
        }
        currentPanel = studentPanel;
        mainFrame.add(currentPanel, BorderLayout.CENTER);
        mainFrame.validate();
        mainFrame.repaint();
    }

    private void showErrorDialog(String message) {
        Dialog errorDialog = new Dialog(mainFrame, "Login Failed", true);
        errorDialog.setLayout(new FlowLayout());
        Label msg = new Label(message);
        msg.setFont(new Font("Arial", Font.PLAIN, 14));
        Button ok = new Button("OK");
        ok.addActionListener(e -> errorDialog.dispose());
        errorDialog.add(msg);
        errorDialog.add(ok);
        errorDialog.setSize(300, 150);
        errorDialog.setLocationRelativeTo(mainFrame);
        errorDialog.setVisible(true);
    }
}
