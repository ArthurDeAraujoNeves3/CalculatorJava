import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    final private Character[] characters = {
            'C', '%', '⌫', '÷',
            '7', '8', '9', '×',
            '4', '5', '6', '-',
            '1', '2', '3', '+',
            '0', '.', '=',
    };
    final private Character[] specialCharacters = {
            '=', 'C', '⌫'
    };
    private final Pattern calcRegex = Pattern.compile("([0-9]+|[×÷+\\-])");
    private JTextField textField;

    public Calculator(String title) {
        JFrame window = new JFrame(title);
        window.setLayout(new BorderLayout(10, 10));

        this.buildTopSectionIn(window);
        this.buildCalculatorButtonsIn(window);

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setMinimumSize(new Dimension(320, 450));
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

    private void buildCalculatorButtonsIn(JFrame window) {
        JPanel buttons = new JPanel(new GridLayout(5, 4, 8, 8));
        buttons.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (Character character : this.characters) {
            JButton btn = new JButton(String.valueOf(character));
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    onClick(btn.getText());
                }
            });
            buttons.add(btn);
        }

        window.add(buttons, BorderLayout.CENTER);
    }

    private void buildTopSectionIn(JFrame window) {
        JPanel top = new JPanel(new BorderLayout());

        JLabel label = this.buildTextFieldLabel();
        JTextField textField = this.buildTextField();

        top.add(label, BorderLayout.NORTH);
        top.add(textField, BorderLayout.CENTER);

        window.add(top, BorderLayout.NORTH);
    }

    private JLabel buildTextFieldLabel() {
        JLabel label = new JLabel("Calculadora");
        label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        return label;
    }

    private JTextField buildTextField() {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 28));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        textField.setPreferredSize(new Dimension(0, 60));
        this.textField = textField;

        return textField;
    }

    private void onClick(String character) {
        // Apaga tudo
        if (character.equals("C")) {
            this.textField.setText("");
        } else if (character.equals("⌫")) {
            String content = this.textField.getText();
            content = content.replace(String.valueOf(content.charAt(content.length() - 1)), "");
            this.textField.setText(content);
        } else if (character.equals("=")) {
            this.makeOperation();
        } else { // Os outros caracteres são adicionados no texto
            String content = this.textField.getText();
            content += character;
            this.textField.setText(content);
        }
    }

    private void makeOperation() {
        String content = this.textField.getText();
        Matcher m = this.calcRegex.matcher(content);

        System.out.println(content);
        while (m.find()) {
            System.out.print(m.group() + "\n");
        }
    }
}