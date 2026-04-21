import javax.swing.*;  // JFrame, JPanel, JButton и др.
import java.awt.*;  // Цвета, шрифты, раскладки

public class CalculatorFrame extends JFrame {  // Наследуемся от JFrame — это главное окно приложения

    // === ПОЛЯ: ссылки на компоненты и логику ===
    private DisplayPanel displayPanel;  // Панель отображения
    private KeypadPanel keypadPanel;    // Панель кнопок
    private ICalculatorEngine engine;  // ← Зависимость от абстракции!

    public CalculatorFrame() {
        setTitle("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        // Создаём конкретную реализацию, но присваиваем в переменную интерфейсного типа
        engine = new CalculatorEngine();  // ← Полиморфизм в действии

        initializeComponents();
        setupListeners();
        updateAllDisplays();
    }

    private void initializeComponents() {
        // === ГЛАВНЫЙ КОНТЕЙНЕР ===
        JPanel mainPanel = new JPanel(new BorderLayout());  // BorderLayout для вертикального разделения
        mainPanel.setBackground(new Color(32, 32, 32));  // Тёмный фон

        // === ВЕРХНЯЯ ЧАСТЬ: Дисплей + Память ===
        JPanel topPanel = new JPanel(new BorderLayout());  // Горизонтальное разделение
        topPanel.setBackground(new Color(32, 32, 32));

        // Левая часть: дисплей
        displayPanel = new DisplayPanel();  // Создаём панель отображения
        displayPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));  // Отступы
        topPanel.add(displayPanel, BorderLayout.CENTER);  // Занимает доступное место

        // Правая часть: блок памяти (заглушка)
        JPanel memoryPanel = new JPanel();
        memoryPanel.setBackground(new Color(32, 32, 32));
        memoryPanel.setLayout(new BoxLayout(memoryPanel, BoxLayout.Y_AXIS));  // Вертикальное расположение
        memoryPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));  // Отступы

        JLabel memoryTitle = new JLabel("Память");  // Заголовок блока
        memoryTitle.setForeground(Color.LIGHT_GRAY);
        memoryTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel memoryEmpty = new JLabel("В памяти ничего не сохранено");  // Текст-заглушка
        memoryEmpty.setForeground(Color.GRAY);
        memoryEmpty.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        memoryEmpty.setAlignmentX(Component.CENTER_ALIGNMENT);  // Центрирование по горизонтали

        memoryPanel.add(memoryTitle);
        memoryPanel.add(Box.createVerticalStrut(5));  // Вертикальный отступ 5px
        memoryPanel.add(memoryEmpty);

        topPanel.add(memoryPanel, BorderLayout.EAST);  // Прижимаем к правому краю
        mainPanel.add(topPanel, BorderLayout.NORTH);  // Добавляем верхнюю часть в главное окно

        // === НИЖНЯЯ ЧАСТЬ: Клавиатура ===
        keypadPanel = new KeypadPanel();  // Создаём панель кнопок
        mainPanel.add(keypadPanel, BorderLayout.CENTER);  // Занимает оставшееся место

        add(mainPanel);  // Добавляем главный контейнер в окно
    }

    private void setupListeners() {
        // Лямбда-выражение для обновления всех полей дисплея
        Runnable refresh = this::updateAllDisplays;  // Ссылка на метод

        // === ОБРАБОТКА ЦИФР 0-9 ===
        String[] digits = {"0","1","2","3","4","5","6","7","8","9"};
        // Массив ссылок на кнопки (получаем через геттеры)
        JButton[] btns = {keypadPanel.getBtn0(), keypadPanel.getBtn1(), keypadPanel.getBtn2(),
                keypadPanel.getBtn3(), keypadPanel.getBtn4(), keypadPanel.getBtn5(),
                keypadPanel.getBtn6(), keypadPanel.getBtn7(), keypadPanel.getBtn8(), keypadPanel.getBtn9()};

        // Цикл для подключения обработчиков
        for (int i = 0; i < digits.length; i++) {
            // ВАЖНО: создаём final-переменные для захвата в лямбде
            final String currentDigit = digits[i];
            final JButton currentBtn = btns[i];

            // Добавляем слушатель: при клике → ввод цифры → обновление дисплея
            currentBtn.addActionListener(e -> {
                engine.inputDigit(currentDigit);  // Передаём цифру в движок
                refresh.run();  // Обновляем отображение
            });
        }

        // === ОБРАБОТКА HEX-ЦИФР (A-F) ===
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

        // === ОБРАБОТКА АРИФМЕТИЧЕСКИХ ОПЕРАЦИЙ ===
        keypadPanel.getBtnPlus().addActionListener(e -> { engine.inputOperation('+'); refresh.run(); });
        keypadPanel.getBtnMinus().addActionListener(e -> { engine.inputOperation('-'); refresh.run(); });
        keypadPanel.getBtnMultiply().addActionListener(e -> { engine.inputOperation('*'); refresh.run(); });
        keypadPanel.getBtnDivide().addActionListener(e -> { engine.inputOperation('/'); refresh.run(); });

        // === СПЕЦОПЕРАЦИИ ===
        keypadPanel.getBtnMod().addActionListener(e -> { engine.modulo(); refresh.run(); });
        keypadPanel.getBtnPower().addActionListener(e -> { engine.power(); refresh.run(); });

        // === КНОПКА "=" ===
        keypadPanel.getBtnEquals().addActionListener(e -> { engine.calculate(); refresh.run(); });

        // === КНОПКИ УПРАВЛЕНИЯ ===
        keypadPanel.getBtnCE().addActionListener(e -> { engine.clearEntry(); refresh.run(); });
        keypadPanel.getBtnClear().addActionListener(e -> { engine.clear(); refresh.run(); });

        // === ПЕРЕКЛЮЧАТЕЛИ СИСТЕМ СЧИСЛЕНИЯ ===
        ButtonGroup baseGroup = new ButtonGroup();  // Группа: только один режим активен
        baseGroup.add(keypadPanel.getRadioHex());
        baseGroup.add(keypadPanel.getRadioDec());
        baseGroup.add(keypadPanel.getRadioOct());
        baseGroup.add(keypadPanel.getRadioBin());

        // При переключении режима → обновляем движок → перерисовываем дисплей
        keypadPanel.getRadioHex().addActionListener(e -> { engine.setBase("HEX"); refresh.run(); });
        keypadPanel.getRadioDec().addActionListener(e -> { engine.setBase("DEC"); refresh.run(); });
        keypadPanel.getRadioOct().addActionListener(e -> { engine.setBase("OCT"); refresh.run(); });
        keypadPanel.getRadioBin().addActionListener(e -> { engine.setBase("BIN"); refresh.run(); });
    }

    private void updateAllDisplays() {
        // Синхронизирует UI с состоянием движка
        displayPanel.setMainDisplay(engine.getInputBuffer());  // Главный ввод
        displayPanel.setHexValue(engine.getHexValue());  // Значение в HEX
        displayPanel.setDecValue(engine.getDecValue());  // Значение в DEC
        displayPanel.setOctValue(engine.getOctValue());  // Значение в OCT
        displayPanel.setBinValue(engine.getBinValue());  // Значение в BIN
    }
}