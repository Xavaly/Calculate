import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class KeypadPanel extends JPanel {

    // Кнопки цифр
    private JButton btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;

    // Кнопки операций
    private JButton btnPlus, btnMinus, btnMultiply, btnDivide;

    // Кнопки управления
    private JButton btnCE, btnC, btnBackspace, btnEquals;

    // Дополнительные кнопки
    private JButton btnParenOpen, btnParenClose, btnMod, btnExp;

    // Переключатели режимов
    private JRadioButton radioHex, radioDec, radioOct, radioBin;

    public KeypadPanel() {
        setBackground(Color.DARK_GRAY);
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 15, 10));

        initializeModeSwitchers();
        initializeButtons();
        initializeControlPanel();
    }

    private void initializeModeSwitchers() {
        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        modePanel.setBackground(Color.DARK_GRAY);

        ButtonGroup modeGroup = new ButtonGroup();

        radioHex = createModeRadio("HEX");
        radioDec = createModeRadio("DEC");
        radioOct = createModeRadio("OCT");
        radioBin = createModeRadio("BIN");

        // DEC выбран по умолчанию
        radioDec.setSelected(true);

        modeGroup.add(radioHex);
        modeGroup.add(radioDec);
        modeGroup.add(radioOct);
        modeGroup.add(radioBin);

        modePanel.add(radioHex);
        modePanel.add(radioDec);
        modePanel.add(radioOct);
        modePanel.add(radioBin);

        add(modePanel, BorderLayout.NORTH);
    }

    private JRadioButton createModeRadio(String text) {
        JRadioButton radio = new JRadioButton(text);
        radio.setBackground(Color.DARK_GRAY);
        radio.setForeground(Color.WHITE);
        radio.setFont(new Font("Segoe UI", Font.BOLD, 11));
        radio.setFocusPainted(false);
        return radio;
    }

    private void initializeButtons() {
        JPanel buttonsGrid = new JPanel();
        buttonsGrid.setBackground(Color.DARK_GRAY);
        buttonsGrid.setLayout(new GridLayout(5, 4, 8, 8));

        // === Ряд 1: управление ===
        btnCE = createButton("CE", new Color(255, 100, 100));
        btnC = createButton("C", new Color(255, 100, 100));
        btnBackspace = createButton("⇚", new Color(255, 150, 100));
        btnDivide = createOperationButton("÷");

        // === Ряд 2: цифры + операции ===
        btn7 = createDigitButton("7");
        btn8 = createDigitButton("8");
        btn9 = createDigitButton("9");
        btnMultiply = createOperationButton("×");

        // === Ряд 3 ===
        btn4 = createDigitButton("4");
        btn5 = createDigitButton("5");
        btn6 = createDigitButton("6");
        btnMinus = createOperationButton("−");

        // === Ряд 4 ===
        btn1 = createDigitButton("1");
        btn2 = createDigitButton("2");
        btn3 = createDigitButton("3");
        btnPlus = createOperationButton("+");

        // === Ряд 5 ===
        btn0 = createDigitButton("0");
        btnParenOpen = createButton("(", Color.GRAY);
        btnParenClose = createButton(")", Color.GRAY);
        btnEquals = createButton("=", new Color(100, 200, 100));

        // Добавляем кнопки в сетку
        buttonsGrid.add(btnCE);
        buttonsGrid.add(btnC);
        buttonsGrid.add(btnBackspace);
        buttonsGrid.add(btnDivide);

        buttonsGrid.add(btn7);
        buttonsGrid.add(btn8);
        buttonsGrid.add(btn9);
        buttonsGrid.add(btnMultiply);

        buttonsGrid.add(btn4);
        buttonsGrid.add(btn5);
        buttonsGrid.add(btn6);
        buttonsGrid.add(btnMinus);

        buttonsGrid.add(btn1);
        buttonsGrid.add(btn2);
        buttonsGrid.add(btn3);
        buttonsGrid.add(btnPlus);

        buttonsGrid.add(btn0);
        buttonsGrid.add(btnParenOpen);
        buttonsGrid.add(btnParenClose);
        buttonsGrid.add(btnEquals);

        add(buttonsGrid, BorderLayout.CENTER);
    }

    private void initializeControlPanel() {
        // Панель для дополнительных кнопок (можно расширить позже)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        controlPanel.setBackground(Color.DARK_GRAY);

        btnMod = createButton("Mod", new Color(80, 80, 120));
        btnExp = createButton("x^y", new Color(80, 80, 120));

        controlPanel.add(btnMod);
        controlPanel.add(btnExp);

        add(controlPanel, BorderLayout.SOUTH);
    }

    // === Фабричные методы для кнопок ===

    private JButton createDigitButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setBackground(new Color(50, 50, 50));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 5, 10, 5));
        return btn;
    }

    private JButton createOperationButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        btn.setBackground(new Color(70, 70, 90));
        btn.setForeground(new Color(100, 200, 255));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 5, 10, 5));
        return btn;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 5, 8, 5));
        return btn;
    }

    // === Геттеры для подключения логики ===

    // Цифры
    public JButton getBtn0() { return btn0; }
    public JButton getBtn1() { return btn1; }
    public JButton getBtn2() { return btn2; }
    public JButton getBtn3() { return btn3; }
    public JButton getBtn4() { return btn4; }
    public JButton getBtn5() { return btn5; }
    public JButton getBtn6() { return btn6; }
    public JButton getBtn7() { return btn7; }
    public JButton getBtn8() { return btn8; }
    public JButton getBtn9() { return btn9; }

    // Операции
    public JButton getBtnPlus() { return btnPlus; }
    public JButton getBtnMinus() { return btnMinus; }
    public JButton getBtnMultiply() { return btnMultiply; }
    public JButton getBtnDivide() { return btnDivide; }

    // Управление
    public JButton getBtnCE() { return btnCE; }
    public JButton getBtnC() { return btnC; }
    public JButton getBtnBackspace() { return btnBackspace; }
    public JButton getBtnEquals() { return btnEquals; }

    // Дополнительные
    public JButton getBtnParenOpen() { return btnParenOpen; }
    public JButton getBtnParenClose() { return btnParenClose; }
    public JButton getBtnMod() { return btnMod; }
    public JButton getBtnExp() { return btnExp; }

    // Переключатели режимов
    public JRadioButton getRadioHex() { return radioHex; }
    public JRadioButton getRadioDec() { return radioDec; }
    public JRadioButton getRadioOct() { return radioOct; }
    public JRadioButton getRadioBin() { return radioBin; }
}