import java.awt.*;
import java.awt.event.*;

public class AWT_Practice_24RP02954 extends Frame implements ActionListener {
    private TextField numberField;
    private Button displayButton;
    private TextArea resultArea;
    private Label titleLabel;

    public AWT_Practice_24RP02954() {
        // Set up the main frame
        setTitle("AWT Practice 24RP02954");
        setSize(400, 500);
        setLayout(new FlowLayout());

        // Set background color
        setBackground(new Color(240, 240, 240));

        // Create and add title label
        titleLabel = new Label("AWT Practice");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLUE);
        add(titleLabel);

        // Create and add number input field with label
        Panel inputPanel = new Panel();
        inputPanel.setLayout(new FlowLayout());

        Label numberLabel = new Label("Number:");
        numberLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(numberLabel);

        numberField = new TextField(10);
        numberField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(numberField);

        add(inputPanel);

        // Create and add display button
        displayButton = new Button("DISPLAY");
        displayButton.setFont(new Font("Arial", Font.BOLD, 14));
        displayButton.setBackground(Color.GREEN);
        displayButton.setForeground(Color.BLACK);
        displayButton.addActionListener(this);
        add(displayButton);

        // Create and add result area
        resultArea = new TextArea(15, 30);
        resultArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        resultArea.setEditable(false);
        resultArea.setBackground(Color.WHITE);
        add(resultArea);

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

    private void centerWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension windowSize = getSize();
        int x = (screenSize.width - windowSize.width) / 2;
        int y = (screenSize.height - windowSize.height) / 2;
        setLocation(x, y);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == displayButton) {
            displayMultiplicationTable();
        }
    }

    private void displayMultiplicationTable() {
        try {
            // Get the number from text field
            String inputText = numberField.getText().trim();
            if (inputText.isEmpty()) {
                resultArea.setText("Please enter a number!");
                return;
            }

            int number = Integer.parseInt(inputText);

            // Generate multiplication table
            StringBuilder table = new StringBuilder();
            for (int i = 1; i <= 10; i++) {
                int result = number * i;
                table.append(number).append(" * ").append(i).append(" = ").append(result).append("\n");
            }

            // Display the result
            resultArea.setText(table.toString());

        } catch (NumberFormatException ex) {
            resultArea.setText("Invalid number! Please enter a valid integer.");
        }
    }

    public static void main(String[] args) {
        // Set system look and feel for better appearance
        try {
            System.setProperty("sun.awt.noerasebackground", "true");
        } catch (Exception e) {
            // Ignore any exceptions related to look and feel
        }

        new AWT_Practice_24RP02954();
    }
}