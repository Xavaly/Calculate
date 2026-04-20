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
        updateAllDisplays();
    }

    private void initializeComponents() {
        // Основной контейнер с BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(32, 32, 32));

        // === ВЕРХНЯЯ ЧАСТЬ (Дисплей + Память) ===
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(32, 32, 32));

        // Левая часть: Дисплей
        displayPanel = new DisplayPanel();
        displayPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        topPanel.add(displayPanel, BorderLayout.CENTER);

        // Правая часть: Блок памяти
        JPanel memoryPanel = new JPanel();
        memoryPanel.setBackground(new Color(32, 32, 32));
        memoryPanel.setLayout(new BoxLayout(memoryPanel, BoxLayout.Y_AXIS));
        memoryPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel memoryTitle = new JLabel("Память");
        memoryTitle.setForeground(Color.LIGHT_GRAY);
        memoryTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel memoryEmpty = new JLabel("В памяти ничего не сохранено");
        memoryEmpty.setForeground(Color.GRAY);
        memoryEmpty.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        memoryEmpty.setAlignmentX(Component.CENTER_ALIGNMENT);

        memoryPanel.add(memoryTitle);
        memoryPanel.add(Box.createVerticalStrut(5));
        memoryPanel.add(memoryEmpty);

        topPanel.add(memoryPanel, BorderLayout.EAST);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // === НИЖНЯЯ ЧАСТЬ (Клавиатура) ===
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

        // ИСПРАВЛЕНО: создаем final переменные внутри цикла
        for (int i = 0; i < digits.length; i++) {
            final String currentDigit = digits[i];
            final JButton currentBtn = btns[i];

            currentBtn.addActionListener(e -> {
                engine.inputDigit(currentDigit);
                refresh.run();
            });
        }

        // === Hex кнопки (A-F) ===
        String[] hexDigits = {"A", "B", "C", "D", "E", "F"};
        JButton[] hexBtns = {
                keypadPanel.getBtnA(), keypadPanel.getBtnB(), keypadPanel.getBtnC(),
                keypadPanel.getBtnD(), keypadPanel.getBtnE(), keypadPanel.getBtnF()
        };

        for (int i = 0; i < hexDigits.length; i++) {
            final String digit = hexDigits[i];
            final JButton btn = hexBtns[i];
            btn.addActionListener(e -> {
                engine.inputDigit(digit);
                refresh.run();
            });
        }

        // === Операции ===
        keypadPanel.getBtnPlus().addActionListener(e -> { engine.inputOperation('+'); refresh.run(); });
        keypadPanel.getBtnMinus().addActionListener(e -> { engine.inputOperation('-'); refresh.run(); });
        keypadPanel.getBtnMultiply().addActionListener(e -> { engine.inputOperation('*'); refresh.run(); });
        keypadPanel.getBtnDivide().addActionListener(e -> { engine.inputOperation('/'); refresh.run(); });

        // === Спец операции ===
        keypadPanel.getBtnMod().addActionListener(e -> { engine.modulo(); refresh.run(); });
        keypadPanel.getBtnPower().addActionListener(e -> { engine.power(); refresh.run(); });

        // === Равно ===
        keypadPanel.getBtnEquals().addActionListener(e -> { engine.calculate(); refresh.run(); });

        // === Управление ===
        keypadPanel.getBtnCE().addActionListener(e -> { engine.clearEntry(); refresh.run(); });

        // ИСПРАВЛЕНО: используем getBtnClear() вместо getBtnC()
        keypadPanel.getBtnClear().addActionListener(e -> { engine.clear(); refresh.run(); });

        // Backspace (пока не добавлен в KeypadPanel, но предусмотрен в Engine)
        // keypadPanel.getBtnBackspace().addActionListener(e -> { engine.backspace(); refresh.run(); });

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