import javax.swing.*;
import java.awt.*;

public class Calculator {
    public Calculator(String title) {
        JFrame window = new JFrame(title);
        window.setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new GridLayout(2,1));
        JLabel label = new JLabel("Cálculo");
        JTextField input = new JTextField();

        top.add(label);
        top.add(input);
        window.add(top, BorderLayout.NORTH);

        this.buildCalculatorButtonsIn(window);

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setMinimumSize(new Dimension(300, 500));
        window.setVisible(true);
    }

    private void buildCalculatorButtonsIn(JFrame window) {
        JPanel buttons = new JPanel(new GridLayout(0,3,8,8));
        for (int i = 9; i >= 0; i--) {
            buttons.add(new JButton(String.valueOf(i)));
        }

        window.add(buttons, BorderLayout.CENTER);
    }
}
