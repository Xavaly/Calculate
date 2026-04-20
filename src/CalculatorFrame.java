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

        // Добавляем панель дисплея
        displayPanel = new DisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        // Здесь позже добавим панель кнопок
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setBackground(Color.DARK_GRAY);
        buttonsPanel.setPreferredSize(new Dimension(0, 400));
        mainPanel.add(buttonsPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    public DisplayPanel getDisplayPanel() {
        return displayPanel;
    }
}