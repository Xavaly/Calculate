import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class KeypadPanel extends JPanel {

    // --- Hex кнопки ---
    private JButton btnA, btnB, btnC, btnD, btnE, btnF;

    // --- Цифры ---
    private JButton btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;

    // --- Операции ---
    private JButton btnPlus, btnMinus, btnMultiply, btnDivide;
    private JButton btnMod, btnPower;

    // --- Управление ---
    private JButton btnCE, btnClear, btnBackspace; // ИСПРАВЛЕНО: btnC -> btnClear
    private JButton btnParenOpen, btnParenClose;
    private JButton btnEquals;

    // --- Переключатели режимов ---
    private JRadioButton radioHex, radioDec, radioOct, radioBin;

    public KeypadPanel() {
        setBackground(new Color(32, 32, 32));
        setLayout(new BorderLayout(5, 5));
        setBorder(new EmptyBorder(10, 5, 15, 5));

        initializeModeSwitchers();
        initializeButtonsGrid();
    }

    private void initializeModeSwitchers() {
        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        modePanel.setBackground(new Color(32, 32, 32));
        modePanel.setBorder(new EmptyBorder(0, 0, 10, 0));

        ButtonGroup modeGroup = new ButtonGroup();
        radioHex = createRadio("HEX");
        radioDec = createRadio("DEC");
        radioOct = createRadio("OCT");
        radioBin = createRadio("BIN");

        radioDec.setSelected(true);

        modeGroup.add(radioHex); modeGroup.add(radioDec);
        modeGroup.add(radioOct); modeGroup.add(radioBin);

        modePanel.add(radioHex); modePanel.add(radioDec);
        modePanel.add(radioOct); modePanel.add(radioBin);

        add(modePanel, BorderLayout.NORTH);
    }

    private JRadioButton createRadio(String text) {
        JRadioButton r = new JRadioButton(text);
        r.setForeground(Color.LIGHT_GRAY);
        r.setBackground(new Color(32, 32, 32));
        r.setFont(new Font("Segoe UI", Font.BOLD, 12));
        r.setFocusPainted(false);
        return r;
    }

    private void initializeButtonsGrid() {
        // 6 колонок, 6 строк
        JPanel grid = new JPanel(new GridLayout(6, 6, 4, 4));
        grid.setBackground(new Color(32, 32, 32));

        // --- Ряд 1 ---
        btnA = createHexButton("A");
        btnB = createHexButton("B");
        grid.add(btnA); grid.add(btnB);
        grid.add(createSpecialButton("<<"));
        grid.add(createSpecialButton(">>"));
        btnCE = createControlButton("CE"); grid.add(btnCE);
        btnClear = createControlButton("C"); grid.add(btnClear); // Используем btnClear

        // --- Ряд 2 ---
        btnC = createHexButton("C"); grid.add(btnC);
        btnParenOpen = createSpecialButton("("); grid.add(btnParenOpen);
        btnParenClose = createSpecialButton(")"); grid.add(btnParenClose);
        btnMod = createSpecialButton("%"); grid.add(btnMod);
        grid.add(createSpecialButton("1/x"));
        btnDivide = createOperationButton("÷"); grid.add(btnDivide);

        // --- Ряд 3 ---
        btnD = createHexButton("D"); grid.add(btnD);
        btn7 = createDigitButton("7"); grid.add(btn7);
        btn8 = createDigitButton("8"); grid.add(btn8);
        btn9 = createDigitButton("9"); grid.add(btn9);
        btnPower = createSpecialButton("x^y"); grid.add(btnPower);
        btnMultiply = createOperationButton("×"); grid.add(btnMultiply);

        // --- Ряд 4 ---
        btnE = createHexButton("E"); grid.add(btnE);
        btn4 = createDigitButton("4"); grid.add(btn4);
        btn5 = createDigitButton("5"); grid.add(btn5);
        btn6 = createDigitButton("6"); grid.add(btn6);
        grid.add(createSpecialButton("√"));
        btnMinus = createOperationButton("-"); grid.add(btnMinus);

        // --- Ряд 5 ---
        btnF = createHexButton("F"); grid.add(btnF);
        btn1 = createDigitButton("1"); grid.add(btn1);
        btn2 = createDigitButton("2"); grid.add(btn2);
        btn3 = createDigitButton("3"); grid.add(btn3);
        btnPlus = createOperationButton("+"); grid.add(btnPlus);

        // Кнопка "=" занимает 2 строки, но в GridLayout сделаем её здесь
        btnEquals = createEqualsButton("=");
        grid.add(btnEquals);

        // --- Ряд 6 ---
        // Пустое место в начале
        grid.add(new JPanel() {{setBackground(new Color(32,32,32));}});
        grid.add(createSpecialButton("+/-"));
        btn0 = createDigitButton("0"); grid.add(btn0);
        grid.add(createSpecialButton("."));
        grid.add(new JPanel() {{setBackground(new Color(32,32,32));}});
        // "=" уже добавлена в конец 5-го ряда, но визуально в GridLayout это может сбиться.
        // Для надежности добавим дублирующую кнопку или оставим пустое место,
        // но так как GridLayout заполняет ячейки по порядку, "=" попала в конец 5-го ряда.
        // Добавим еще одну ячейку, чтобы выровнять сетку.
        grid.add(new JPanel() {{setBackground(new Color(32,32,32));}});

        add(grid, BorderLayout.CENTER);
    }

    // === Фабрики кнопок ===
    private JButton createDigitButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(50, 50, 50), Color.WHITE, 18); // Чуть светлее
        return btn;
    }

    private JButton createHexButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(60, 60, 75), new Color(100, 200, 255), 18);
        return btn;
    }

    private JButton createOperationButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(45, 45, 45), Color.WHITE, 20); // Операции темнее
        return btn;
    }

    private JButton createControlButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(70, 40, 40), Color.WHITE, 16);
        return btn;
    }

    private JButton createSpecialButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(65, 65, 75), Color.LIGHT_GRAY, 16);
        return btn;
    }

    private JButton createEqualsButton(String text) {
        JButton btn = new JButton(text);
        styleButton(btn, new Color(0, 100, 180), Color.WHITE, 24);
        return btn;
    }

    private void styleButton(JButton btn, Color bg, Color fg, int fontSize) {
        btn.setFont(new Font("Segoe UI", Font.PLAIN, fontSize)); // Замени BOLD на PLAIN
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(50, 50, 50), 1), // Тонкая рамка
                BorderFactory.createEmptyBorder(8, 0, 8, 0) // Отступ внутри
        ));
        btn.setContentAreaFilled(true);
    }

    // === Геттеры ===
    public JButton getBtnA() { return btnA; }
    public JButton getBtnB() { return btnB; }
    public JButton getBtnC() { return btnC; } // Это Hex C
    public JButton getBtnD() { return btnD; }
    public JButton getBtnE() { return btnE; }
    public JButton getBtnF() { return btnF; }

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

    public JButton getBtnPlus() { return btnPlus; }
    public JButton getBtnMinus() { return btnMinus; }
    public JButton getBtnMultiply() { return btnMultiply; }
    public JButton getBtnDivide() { return btnDivide; }
    public JButton getBtnMod() { return btnMod; }
    public JButton getBtnPower() { return btnPower; }

    public JButton getBtnCE() { return btnCE; }
    public JButton getBtnClear() { return btnClear; } // ИСПРАВЛЕНО: return btnClear
    public JButton getBtnBackspace() { return btnBackspace; }
    public JButton getBtnEquals() { return btnEquals; }
    public JButton getBtnParenOpen() { return btnParenOpen; }
    public JButton getBtnParenClose() { return btnParenClose; }

    public JRadioButton getRadioHex() { return radioHex; }
    public JRadioButton getRadioDec() { return radioDec; }
    public JRadioButton getRadioOct() { return radioOct; }
    public JRadioButton getRadioBin() { return radioBin; }
}