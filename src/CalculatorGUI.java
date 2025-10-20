import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class CalculatorGUI extends JFrame implements ActionListener{
    JTextField display;
    double num1 = 0, num2 = 0;
    String operator = "";

    public CalculatorGUI() {
        setTitle("Java GUI Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Display field
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 10, 10));

        // Button texts
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if (input.charAt(0) >= '0' && input.charAt(0) <= '9') {
            display.setText(display.getText() + input);
        } else if (input.equals("C")) {
            display.setText("");
            num1 = num2 = 0;
            operator = "";
        } else if (input.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());
                double result = 0;

                switch (operator) {
                    case "+":
                        result = num1 + num2; break;
                    case "-":
                        result = num1 - num2; break;
                    case "*":
                        result = num1 * num2; break;
                    case "/":
                        if (num2 == 0) {
                            display.setText("Error: Divide by 0");
                            return;
                        }
                        result = num1 / num2; break;
                }

                display.setText(String.valueOf(result));
                operator = "";
            } catch (Exception ex) {
                display.setText("Invalid Input");
            }
        } else {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = input;
                display.setText("");
            } catch (Exception ex) {
                display.setText("Invalid Input");
            }
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
