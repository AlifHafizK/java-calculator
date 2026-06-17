import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Calculator extends JFrame {
    private final JTextField display; 
    private double  firstOperand  = 0;  
    private String  operator      = "";   
    private boolean freshInput    = true; 

    public Calculator() {
        super("Simple Calculator");
        display = buildDisplay();
        JPanel buttonPanel = buildButtonPanel();
        setLayout(new BorderLayout(5, 5));
        add(display,     BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null); 
        setVisible(true);
    }
    private JTextField buildDisplay() {
        JTextField tf = new JTextField("0");
        tf.setFont(new Font("SansSerif", Font.BOLD, 28));
        tf.setHorizontalAlignment(JTextField.RIGHT);
        tf.setEditable(false);
        tf.setBackground(new Color(240, 240, 240));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        tf.setPreferredSize(new Dimension(340, 60));
        return tf;
    }
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        panel.setBackground(new Color(50, 50, 50));

        GridBagConstraints c = new GridBagConstraints();
        c.fill    = GridBagConstraints.BOTH;
        c.insets  = new Insets(4, 4, 4, 4);
        c.weightx = 1;
        c.weighty = 1;
        c.ipadx   = 10;
        c.ipady   = 14;

        addButton(panel, "C",  c, 0, 0, 2, 1, new Color(220, 80,  80),  Color.WHITE, true);
        addButton(panel, "/",  c, 2, 0, 1, 1, new Color(90,  140, 200), Color.WHITE, false);
        addButton(panel, "*",  c, 3, 0, 1, 1, new Color(90,  140, 200), Color.WHITE, false);

        addButton(panel, "7",  c, 0, 1, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "8",  c, 1, 1, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "9",  c, 2, 1, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "-",  c, 3, 1, 1, 1, new Color(90,  140, 200), Color.WHITE, false);
        
        addButton(panel, "4",  c, 0, 2, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "5",  c, 1, 2, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "6",  c, 2, 2, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "+",  c, 3, 2, 1, 1, new Color(90,  140, 200), Color.WHITE, false);

        addButton(panel, "1",  c, 0, 3, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "2",  c, 1, 3, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "3",  c, 2, 3, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, "=",  c, 3, 3, 1, 2, new Color(255, 165,  0),  Color.WHITE, true);

        addButton(panel, "0",  c, 0, 4, 2, 1, new Color(70,  70,  70),  Color.WHITE, false);
        addButton(panel, ".",  c, 2, 4, 1, 1, new Color(70,  70,  70),  Color.WHITE, false);
        return panel;
    }

    /**
     * Helper: creates a styled JButton, registers its ActionListener, and
     * adds it to the panel with the supplied GridBagConstraints position.
     *
     * @param panel     target container
     * @param label     button text
     * @param c         shared GridBagConstraints (mutated for this cell)
     * @param gridx     column index
     * @param gridy     row index
     * @param gridwidth column span
     * @param gridheight row span
     * @param bg        background colour
     * @param fg        foreground (text) colour
     * @param bold      whether to use bold font
     */
    private void addButton(JPanel panel, String label, GridBagConstraints c,
                           int gridx, int gridy, int gridwidth, int gridheight,
                           Color bg, Color fg, boolean bold) {
        c.gridx      = gridx;
        c.gridy      = gridy;
        c.gridwidth  = gridwidth;
        c.gridheight = gridheight;

        JButton btn = new JButton(label);
        btn.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, 20));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect — lighten the button slightly
        Color hoverColor = bg.brighter();
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(hoverColor); }
            @Override public void mouseExited (MouseEvent e) { btn.setBackground(bg); }
        });

        btn.addActionListener(e -> handleButtonClick(label));
        panel.add(btn, c);
    }
    private void handleButtonClick(String label) {
        switch (label) {
            case "C"  -> clearAll();
            case "="  -> computeResult();
            case "+"  ,
                 "-"  ,
                 "*"  ,
                 "/"  -> handleOperator(label);
            case "."  -> handleDecimal();
            default   -> handleDigit(label);   // digits 0–9
        }
    }
    private void handleDigit(String digit) {
        if (freshInput) {
            display.setText(digit);
            freshInput = false;
        } else {
            String current = display.getText();
            display.setText(current.equals("0") ? digit : current + digit);
        }
    }
    private void handleDecimal() {
        if (freshInput) {
            display.setText("0.");
            freshInput = false;
            return;
        }
        if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }
    private void handleOperator(String op) {
        if (!freshInput && !operator.isEmpty()) {
            computeResult();
        }
        firstOperand = parseDisplay();
        operator     = op;
        freshInput   = true;
    }
    private void computeResult() {
        if (operator.isEmpty()) return;

        double secondOperand = parseDisplay();
        double result;

        switch (operator) {
            case "+" -> result = firstOperand + secondOperand;
            case "-" -> result = firstOperand - secondOperand;
            case "*" -> result = firstOperand * secondOperand;
            case "/" -> {
                if (secondOperand == 0) {
                    display.setText("Error: ÷ by 0");
                    resetState();
                    return;
                }
                result = firstOperand / secondOperand;
            }
            default  -> { return; }
        }

        display.setText(formatResult(result));
        firstOperand = result;  
        operator     = "";
        freshInput   = true;
    }
    private void clearAll() {
        display.setText("0");
        firstOperand = 0;
        operator     = "";
        freshInput   = true;
    }
    private double parseDisplay() {
        try {
            return Double.parseDouble(display.getText());
        } catch (NumberFormatException ex) {
            return 0;
        }
    }
    private String formatResult(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        String s = String.format("%.10f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
        return s;
    }
    private void resetState() {
        firstOperand = 0;
        operator     = "";
        freshInput   = true;
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}