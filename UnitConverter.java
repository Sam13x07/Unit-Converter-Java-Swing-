import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UnitConverter extends JFrame implements ActionListener {
    private JComboBox<String> conversionType;
    private JTextField inputField, resultField;
    private JButton convertButton;

    public UnitConverter() {
        setTitle("Simple Unit Converter");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));

        JLabel title = new JLabel("Unit Converter", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        String[] types = {"Kilometers to Miles", "Miles to Kilometers", "Celsius to Fahrenheit", "Fahrenheit to Celsius"};
        conversionType = new JComboBox<>(types);
        inputField = new JTextField();
        resultField = new JTextField();
        resultField.setEditable(false);

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);

        add(title);
        add(conversionType);
        add(inputField);
        add(convertButton);
        add(resultField);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double input = Double.parseDouble(inputField.getText());
            double result = 0;
            String type = (String) conversionType.getSelectedItem();

            switch (type) {
                case "Kilometers to Miles" -> result = input * 0.621371;
                case "Miles to Kilometers" -> result = input / 0.621371;
                case "Celsius to Fahrenheit" -> result = (input * 9 / 5) + 32;
                case "Fahrenheit to Celsius" -> result = (input - 32) * 5 / 9;
            }
            resultField.setText(String.format("%.2f", result));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new UnitConverter();
    }
}
