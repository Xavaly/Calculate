import javax.swing.*;
import java.awt.*;

public class CalculatorFrame extends JFrame {

    private DisplayPanel displayPanel;

    public CalculatorFrame() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        initializeComponents();
    }

    private void initializeComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.DARK_GRAY);
        mainPanel.setLayout(new BorderLayout());

        // Панель дисплея
        displayPanel = new DisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        // Панель кнопок (НОВОЕ!)
        KeypadPanel keypadPanel = new KeypadPanel();
        mainPanel.add(keypadPanel, BorderLayout.CENTER);

        add(mainPanel);
    }


    public DisplayPanel getDisplayPanel() {
        return displayPanel;
    }
}