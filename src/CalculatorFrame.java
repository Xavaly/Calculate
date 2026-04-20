import javax.swing.*;
import java.awt.*;

public class CalculatorFrame extends JFrame {

    private DisplayPanel displayPanel;
    private KeypadPanel keypadPanel;
    private CalculatorEngine engine;

    public CalculatorFrame() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        engine = new CalculatorEngine();

        initializeComponents();
        setupListeners();
        updateAllDisplays(); // Инициализируем нули при запуске
    }

    private void initializeComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.DARK_GRAY);
        mainPanel.setLayout(new BorderLayout());

        displayPanel = new DisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        keypadPanel = new KeypadPanel();
        mainPanel.add(keypadPanel, BorderLayout.CENTER);

        add(mainPanel);
    }

    private void setupListeners() {
        // Лямбда для быстрого обновления всех полей
        Runnable refresh = this::updateAllDisplays;

        // === Цифры 0-9 ===
        String[] digits = {"0","1","2","3","4","5","6","7","8","9"};
        JButton[] btns = {keypadPanel.getBtn0(), keypadPanel.getBtn1(), keypadPanel.getBtn2(),
                keypadPanel.getBtn3(), keypadPanel.getBtn4(), keypadPanel.getBtn5(),
                keypadPanel.getBtn6(), keypadPanel.getBtn7(), keypadPanel.getBtn8(), keypadPanel.getBtn9()};

        for (int i = 0; i < digits.length; i++) {
            final String currentDigit = digits[i]; // эффективно final → можно в лямбду
            final JButton currentBtn = btns[i];

            currentBtn.addActionListener(e -> {
                engine.inputDigit(currentDigit);
                refresh.run();
            });
        }

        // === Операции ===
        keypadPanel.getBtnPlus().addActionListener(e -> { engine.inputOperation('+'); refresh.run(); });
        keypadPanel.getBtnMinus().addActionListener(e -> { engine.inputOperation('-'); refresh.run(); });
        keypadPanel.getBtnMultiply().addActionListener(e -> { engine.inputOperation('*'); refresh.run(); });
        keypadPanel.getBtnDivide().addActionListener(e -> { engine.inputOperation('/'); refresh.run(); });

        // === Равно ===
        keypadPanel.getBtnEquals().addActionListener(e -> { engine.calculate(); refresh.run(); });

        // === Управление ===
        keypadPanel.getBtnC().addActionListener(e -> { engine.clear(); refresh.run(); });
        keypadPanel.getBtnCE().addActionListener(e -> { engine.clearEntry(); refresh.run(); });
        keypadPanel.getBtnBackspace().addActionListener(e -> { engine.backspace(); refresh.run(); });

        // === Переключатели систем счисления ===
        ButtonGroup baseGroup = new ButtonGroup();
        baseGroup.add(keypadPanel.getRadioHex());
        baseGroup.add(keypadPanel.getRadioDec());
        baseGroup.add(keypadPanel.getRadioOct());
        baseGroup.add(keypadPanel.getRadioBin());

        keypadPanel.getRadioHex().addActionListener(e -> { engine.setBase("HEX"); refresh.run(); });
        keypadPanel.getRadioDec().addActionListener(e -> { engine.setBase("DEC"); refresh.run(); });
        keypadPanel.getRadioOct().addActionListener(e -> { engine.setBase("OCT"); refresh.run(); });
        keypadPanel.getRadioBin().addActionListener(e -> { engine.setBase("BIN"); refresh.run(); });
    }

    private void updateAllDisplays() {
        displayPanel.setMainDisplay(engine.getInputBuffer());
        displayPanel.setHexValue(engine.getHexValue());
        displayPanel.setDecValue(engine.getDecValue());
        displayPanel.setOctValue(engine.getOctValue());
        displayPanel.setBinValue(engine.getBinValue());
    }
}