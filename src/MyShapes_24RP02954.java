import java.awt.*;
import java.awt.event.*;

public class MyShapes_24RP02954 extends Frame {
    private Choice shapeChoice;
    private Checkbox fillCheckbox;
    private CheckboxGroup colorGroup;
    private Checkbox redRadio, greenRadio, blueRadio;
    private Canvas drawingCanvas;
    private String currentShape = "Oval";
    private Color currentColor = Color.RED;
    private boolean fillShape = true;

    public MyShapes_24RP02954() {
        setTitle("My Shapes - 24RP02954");
        setSize(700, 600);
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.LIGHT_GRAY);

        // Title Panel
        Panel titlePanel = new Panel();
        titlePanel.setBackground(new Color(240, 240, 240));
        Label titleLabel = new Label("My Shapes", Label.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLUE);
        titlePanel.add(titleLabel);

        // Control Panel
        Panel controlPanel = new Panel();
        controlPanel.setLayout(new GridLayout(2, 1, 10, 10));
        controlPanel.setBackground(new Color(220, 220, 220));

        // Shape Selection
        Panel shapePanel = new Panel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        Label shapeLabel = new Label("Select Shape:");
        shapeLabel.setFont(new Font("Arial", Font.BOLD, 14));

        shapeChoice = new Choice();
        shapeChoice.setFont(new Font("Arial", Font.PLAIN, 14));
        shapeChoice.add("Rectangle");
        shapeChoice.add("Circle");
        shapeChoice.add("Triangle");
        shapeChoice.add("Oval");
        shapeChoice.select("Oval");

        fillCheckbox = new Checkbox("Fill Shape", true);
        fillCheckbox.setFont(new Font("Arial", Font.PLAIN, 14));

        shapePanel.add(shapeLabel);
        shapePanel.add(shapeChoice);
        shapePanel.add(fillCheckbox);

        // Color Selection
        Panel colorPanel = new Panel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        Label colorLabel = new Label("Select Color:");
        colorLabel.setFont(new Font("Arial", Font.BOLD, 14));

        colorGroup = new CheckboxGroup();
        redRadio = new Checkbox("Red", colorGroup, true);
        greenRadio = new Checkbox("Green", colorGroup, false);
        blueRadio = new Checkbox("Blue", colorGroup, false);

        redRadio.setFont(new Font("Arial", Font.PLAIN, 14));
        greenRadio.setFont(new Font("Arial", Font.PLAIN, 14));
        blueRadio.setFont(new Font("Arial", Font.PLAIN, 14));

        colorPanel.add(colorLabel);
        colorPanel.add(redRadio);
        colorPanel.add(greenRadio);
        colorPanel.add(blueRadio);

        controlPanel.add(shapePanel);
        controlPanel.add(colorPanel);

        // Canvas
        drawingCanvas = new Canvas() {
            @Override
            public void paint(Graphics g) {
                drawShape(g);
            }
        };
        drawingCanvas.setBackground(Color.WHITE);
        drawingCanvas.setPreferredSize(new Dimension(500, 350));

        Panel canvasPanel = new Panel(new BorderLayout());
        canvasPanel.add(drawingCanvas, BorderLayout.CENTER);
        canvasPanel.setBackground(Color.BLACK);

        // Bottom Price Panel
        Panel bottomPanel = new Panel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(new Color(240, 240, 240));
        Label priceLabel = new Label("0.07\u5143/\u53ea"); // 元/只
        priceLabel.setFont(new Font("SimSun", Font.BOLD, 16));
        priceLabel.setForeground(Color.RED);
        bottomPanel.add(priceLabel);

        // Add everything to the Frame
        add(titlePanel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.WEST);
        add(canvasPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Add Listeners
        addEventListeners();

        // Close window on exit
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        // Center window
        centerWindow();
    }

    private void addEventListeners() {
        shapeChoice.addItemListener(e -> {
            currentShape = shapeChoice.getSelectedItem();
            drawingCanvas.repaint();
        });

        fillCheckbox.addItemListener(e -> {
            fillShape = fillCheckbox.getState();
            drawingCanvas.repaint();
        });

        ItemListener colorListener = e -> {
            if (redRadio.getState()) currentColor = Color.RED;
            else if (greenRadio.getState()) currentColor = Color.GREEN;
            else if (blueRadio.getState()) currentColor = Color.BLUE;
            drawingCanvas.repaint();
        };

        redRadio.addItemListener(colorListener);
        greenRadio.addItemListener(colorListener);
        blueRadio.addItemListener(colorListener);
    }

    private void centerWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        int x = (screenSize.width - frameSize.width) / 2;
        int y = (screenSize.height - frameSize.height) / 2;
        setLocation(x, y);
    }

    private void drawShape(Graphics g) {
        int width = drawingCanvas.getWidth();
        int height = drawingCanvas.getHeight();
        int shapeWidth = Math.min(200, width - 40);
        int shapeHeight = Math.min(200, height - 40);
        int x = (width - shapeWidth) / 2;
        int y = (height - shapeHeight) / 2;

        g.setColor(currentColor);

        switch (currentShape) {
            case "Rectangle":
                if (fillShape) g.fillRect(x, y, shapeWidth, shapeHeight);
                else g.drawRect(x, y, shapeWidth, shapeHeight);
                break;

            case "Circle":
                if (fillShape) g.fillOval(x, y, shapeWidth, shapeHeight);
                else g.drawOval(x, y, shapeWidth, shapeHeight);
                break;

            case "Triangle":
                int[] xPoints = {x + shapeWidth / 2, x, x + shapeWidth};
                int[] yPoints = {y, y + shapeHeight, y + shapeHeight};
                if (fillShape) g.fillPolygon(xPoints, yPoints, 3);
                else g.drawPolygon(xPoints, yPoints, 3);
                break;

            case "Oval":
                if (fillShape) g.fillOval(x, y + shapeHeight / 4, shapeWidth, shapeHeight / 2);
                else g.drawOval(x, y + shapeHeight / 4, shapeWidth, shapeHeight / 2);
                break;
        }

        // Draw label text
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        String shapeText = currentShape + (fillShape ? " (Filled)" : " (Outline)");
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(shapeText);
        g.drawString(shapeText, (width - textWidth) / 2, y + shapeHeight + 30);
    }

    public static void main(String[] args) {
        MyShapes_24RP02954 app = new MyShapes_24RP02954();
        app.setVisible(true);
    }
}
