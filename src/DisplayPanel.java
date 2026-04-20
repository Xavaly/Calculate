import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DisplayPanel extends JPanel {

    private JTextField mainDisplay;
    private JLabel hexLabel, decLabel, octLabel, binLabel;
    private JLabel hexValue, decValue, octValue, binValue;

    public DisplayPanel() {
        setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout(0, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        initializeMainDisplay();
        initializeSystemLabels();
    }

    private void initializeMainDisplay() {
        mainDisplay = new JTextField("0");
        mainDisplay.setFont(new Font("Segoe UI", Font.PLAIN, 36));
        mainDisplay.setHorizontalAlignment(JTextField.RIGHT);
        mainDisplay.setBackground(Color.BLACK);
        mainDisplay.setForeground(Color.WHITE);
        mainDisplay.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainDisplay.setEditable(false);
        mainDisplay.setCaretPosition(0); // Убираем курсор

        add(mainDisplay, BorderLayout.NORTH);
    }

    private void initializeSystemLabels() {
        // Контейнер для систем счисления (слева)
        JPanel systemsPanel = new JPanel();
        systemsPanel.setBackground(new Color(32, 32, 32));
        systemsPanel.setLayout(new GridLayout(4, 2, 5, 5));
        systemsPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 0));

        hexLabel = createSystemLabel("HEX");
        decLabel = createSystemLabel("DEC");
        octLabel = createSystemLabel("OCT");
        binLabel = createSystemLabel("BIN");

        hexValue = createValueLabel("0");
        decValue = createValueLabel("0");
        octValue = createValueLabel("0");
        binValue = createValueLabel("0");

        // Добавляем: Метка -> Значение
        systemsPanel.add(hexLabel); systemsPanel.add(hexValue);
        systemsPanel.add(decLabel); systemsPanel.add(decValue);
        systemsPanel.add(octLabel); systemsPanel.add(octValue);
        systemsPanel.add(binLabel); systemsPanel.add(binValue);

        // Оборачиваем в левый контейнер
        JPanel leftWrapper = new JPanel(new BorderLayout());
        leftWrapper.setBackground(new Color(32, 32, 32));
        leftWrapper.add(systemsPanel, BorderLayout.NORTH);

        // Вставляем в главную панель под дисплеем
        add(leftWrapper, BorderLayout.CENTER);
    }

    private JLabel createSystemLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(Color.LIGHT_GRAY);
        label.setHorizontalAlignment(SwingConstants.LEFT);
        return label;
    }

    private JLabel createValueLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.PLAIN, 14));
        label.setForeground(Color.WHITE);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        return label;
    }

    // Геттеры для доступа к значениям
    public String getMainDisplay() {
        return mainDisplay.getText();
    }

    public void setMainDisplay(String value) {
        mainDisplay.setText(value);
    }

    public void setHexValue(String value) {
        hexValue.setText(value);
    }

    public void setDecValue(String value) {
        decValue.setText(value);
    }

    public void setOctValue(String value) {
        octValue.setText(value);
    }

    public void setBinValue(String value) {
        binValue.setText(value);
    }

    public String getHexValue() {
        return hexValue.getText();
    }

    public String getDecValue() {
        return decValue.getText();
    }
}