import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

public class calculatorGUI {


    public static class CalculatorGUI extends JFrame implements ActionListener {
        private JTextField display;
        private double firstOperand = 0;
        private String operator = "";
        private boolean isNewInput = true;
        private DecimalFormat df = new DecimalFormat("0.##########");

        public CalculatorGUI() {
            setTitle("Scientific Calculator");
            setSize(400, 600);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Corrected try-catch block for LookAndFeel exceptions
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
                SwingUtilities.updateComponentTreeUI(this);
            } catch (UnsupportedLookAndFeelException | ClassNotFoundException |
                     InstantiationException | IllegalAccessException e) {
                System.err.println("Could not set Look and Feel: " + e.getMessage());
            }

            display = new JTextField("0");
            display.setFont(new Font("Arial", Font.PLAIN, 30));
            display.setHorizontalAlignment(JTextField.RIGHT);
            display.setEditable(false);

            add(display, BorderLayout.NORTH);

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(6, 5, 5, 5));

            String[] buttons = {
                    "7", "8", "9", "/", "sqrt",
                    "4", "5", "6", "*", "pow",
                    "1", "2", "3", "-", "log",
                    "0", ".", "=", "+", "sin",
                    "cos", "tan", "C", "(", ")"
            };

            for (String text : buttons) {
                JButton button = new JButton(text);
                button.setFont(new Font("Arial", Font.PLAIN, 20));
                button.addActionListener(this);
                panel.add(button);
            }

            add(panel, BorderLayout.CENTER);
            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if ("0123456789.".contains(command)) {
                if (isNewInput) {
                    display.setText(command.equals(".") ? "0." : command);
                    isNewInput = false;
                } else {
                    if (command.equals(".") && display.getText().contains(".")) {
                        return;
                    }
                    display.setText(display.getText() + command);
                }
            } else if (command.equals("C")) {
                display.setText("0");
                firstOperand = 0;
                operator = "";
                isNewInput = true;
            } else if (command.equals("=")) {
                if (!operator.isEmpty()) {
                    double secondOperand = Double.parseDouble(display.getText());
                    double result = 0;

                    switch (operator) {
                        case "+":
                            result = firstOperand + secondOperand;
                            break;
                        case "-":
                            result = firstOperand - secondOperand;
                            break;
                        case "*":
                            result = firstOperand * secondOperand;
                            break;
                        case "/":
                            if (secondOperand != 0) {
                                result = firstOperand / secondOperand;
                            } else {
                                display.setText("Error");
                                isNewInput = true;
                                operator = "";
                                return;
                            }
                            break;
                        case "pow":
                            result = Math.pow(firstOperand, secondOperand);
                            break;
                    }

                    display.setText(df.format(result));
                    operator = "";
                    isNewInput = true;
                }
            } else if (command.equals("sqrt")) {
                double value = Double.parseDouble(display.getText());
                display.setText(df.format(Math.sqrt(value)));
                isNewInput = true;
            } else if (command.equals("log")) {
                double value = Double.parseDouble(display.getText());
                display.setText(df.format(Math.log10(value)));
                isNewInput = true;
            } else if (command.equals("sin")) {
                double value = Math.toRadians(Double.parseDouble(display.getText()));
                display.setText(df.format(Math.sin(value)));
                isNewInput = true;
            } else if (command.equals("cos")) {
                double value = Math.toRadians(Double.parseDouble(display.getText()));
                display.setText(df.format(Math.cos(value)));
                isNewInput = true;
            } else if (command.equals("tan")) {
                double value = Math.toRadians(Double.parseDouble(display.getText()));
                display.setText(df.format(Math.tan(value)));
                isNewInput = true;
            } else if (command.equals("(") || command.equals(")")) {
                display.setText(display.getText() + command);
            } else {
                if (!operator.isEmpty()) {
                    return;
                }
                firstOperand = Double.parseDouble(display.getText());
                operator = command;
                isNewInput = true;
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new CalculatorGUI());
        }
    }
}