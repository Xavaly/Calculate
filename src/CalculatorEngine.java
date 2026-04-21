import java.math.BigInteger;  // Класс для работы с целыми числами произвольной точности
// Нужен, чтобы поддерживать большие числа в разных системах счисления

public class CalculatorEngine implements ICalculatorEngine {  // Класс-движок, не зависит от UI (принцип разделения ответственности)

    // === ПОЛЯ КЛАССА (состояние калькулятора) ===

    private BigInteger currentValue = BigInteger.ZERO;
    // Текущее вычисленное значение. BigInteger позволяет хранить числа любой длины

    private String inputBuffer = "0";
    // Буфер ввода: строка, которую пользователь набирает в данный момент ("1", "12", "1A" и т.д.)

    private char pendingOp = 0;
    // Ожидающая операция: '+', '-', '*', '/' или 0 (если операции нет)
    // Используется для цепочек вычислений: 2 + 3 * 4

    private BigInteger pendingValue = BigInteger.ZERO;
    // Первое число в бинарной операции (до нажатия оператора)

    private boolean isNewInput = true;
    // Флаг: начал ли пользователь вводить новое число после операции?
    // Если true — следующая цифра заменит "0", если false — добавится к строке

    private String currentBase = "DEC";  // Текущая система счисления: "HEX", "DEC", "OCT", "BIN"

    // === МЕТОДЫ УПРАВЛЕНИЯ СОСТОЯНИЕМ ===

    public void setBase(String base) {
        // Переключает систему счисления
        this.currentBase = base;  // Сохраняем новую базу
        // Пересчитываем буфер ввода в новой системе, чтобы избежать невалидных символов
        // Например, при переходе из HEX в BIN число "A" станет "1010"
        inputBuffer = currentValue.toString(getRadix());
        isNewInput = true;  // Сбрасываем флаг ввода
    }

    public void inputDigit(String digit) {
        // Обрабатывает нажатие цифры (0-9, A-F)

        // Проверка: разрешена ли эта цифра в текущей системе?
        // В BIN нельзя ввести "2", в OCT — "8", в DEC — "A"
        if (!isValidDigit(digit)) return;

        if (isNewInput) {
            // Если это начало нового числа — перезаписываем буфер
            inputBuffer = digit;
            isNewInput = false;  // Следующие цифры будут добавляться
        } else {
            // Иначе добавляем цифру в конец строки (ввод многозначного числа)
            inputBuffer += digit;
        }
        updateCurrentValue();  // Обновляем currentValue на основе нового inputBuffer
    }

    public void inputOperation(char op) {
        // Обрабатывает нажатие оператора: +, -, *, /

        if (pendingOp != 0) {
            // Если уже есть ожидающая операция (цепочка 2 + 3 + ...), сначала вычисляем промежуточный результат
            calculate();
        }
        try {
            // Сохраняем текущее значение из буфера как первое число операции
            // new BigInteger(String, radix) парсит строку в нужной системе счисления
            pendingValue = new BigInteger(inputBuffer, getRadix());
        } catch (Exception e) {
            // На случай ошибки парсинга (не должно происходить при валидном вводе)
            pendingValue = currentValue;
        }
        pendingOp = op;  // Запоминаем оператор
        isNewInput = true;  // Следующая цифра начнёт новое число
        inputBuffer = "0";  // Сбрасываем буфер для нового ввода
    }

    public void calculate() {
        // Выполняет отложенную операцию: pendingValue [pendingOp] inputBuffer

        if (pendingOp == 0) return;  // Если нет операции — нечего считать

        try {
            // Парсим второе число из буфера
            BigInteger inputVal = new BigInteger(inputBuffer, getRadix());
            // Выполняем операцию через switch
            switch (pendingOp) {
                case '+': currentValue = pendingValue.add(inputVal); break;
                case '-': currentValue = pendingValue.subtract(inputVal); break;
                case '*': currentValue = pendingValue.multiply(inputVal); break;
                case '/':
                    // Защита от деления на ноль
                    if (!inputVal.equals(BigInteger.ZERO))
                        currentValue = pendingValue.divide(inputVal);
                    break;
            }
        } catch (Exception e) {
            // При ошибке оставляем предыдущее значение
            currentValue = pendingValue;
        }
        // Обновляем буфер: результат в текущей системе счисления
        inputBuffer = currentValue.toString(getRadix());
        pendingOp = 0;  // Сбрасываем ожидающую операцию
        pendingValue = BigInteger.ZERO;
        isNewInput = true;  // Готовы к новому вводу
    }

    public void clear() {
        // Полная очистка (аналог кнопки C)
        currentValue = BigInteger.ZERO;
        inputBuffer = "0";
        pendingOp = 0;
        pendingValue = BigInteger.ZERO;
        isNewInput = true;
    }

    public void clearEntry() {
        // Очистка текущего ввода (аналог CE) — сбрасывает только буфер
        inputBuffer = "0";
        isNewInput = true;
        currentValue = BigInteger.ZERO;
    }

    public void backspace() {
        // Удаление последнего символа (кнопка ⌫)
        if (inputBuffer.length() > 1) {
            // Если в буфере больше одного символа — удаляем последний
            inputBuffer = inputBuffer.substring(0, inputBuffer.length() - 1);
        } else {
            // Если один символ — сбрасываем до "0"
            inputBuffer = "0";
            isNewInput = true;
        }
        try {
            // Пересчитываем currentValue после изменения буфера
            currentValue = new BigInteger(inputBuffer, getRadix());
        } catch (Exception e) {
            currentValue = BigInteger.ZERO;
        }
    }

    // === ВСПОМОГАТЕЛЬНЫЕ ЧАСТНЫЕ МЕТОДЫ ===

    private void updateCurrentValue() {
        // Обновляет currentValue на основе текущего inputBuffer
        try {
            currentValue = new BigInteger(inputBuffer, getRadix());
        } catch (NumberFormatException e) {
            // Игнорируем невалидный ввод (не должно происходить благодаря isValidDigit)
        }
    }

    private boolean isValidDigit(String digit) {
        // Проверяет, допустима ли цифра в текущей системе счисления
        try {
            // Integer.parseInt(digit, 16) безопасно парсит 0-9 и A-F
            int val = Integer.parseInt(digit, 16);
            // Сравниваем с основанием системы: в BIN (радиус 2) допустимы только 0,1
            return val < getRadix();
        } catch (NumberFormatException e) {
            return false;  // Неверный символ (например, "G" в HEX)
        }
    }

    private int getRadix() {
        // Возвращает числовое основание системы счисления
        switch (currentBase) {
            case "HEX": return 16;
            case "OCT": return 8;
            case "BIN": return 2;
            default: return 10;  // DEC по умолчанию
        }
    }

    // === ДОПОЛНИТЕЛЬНЫЕ ОПЕРАЦИИ ===

    public void modulo() {
        // Операция остатка от деления: pendingValue % inputBuffer
        if (pendingOp == 0) return;
        try {
            BigInteger inputVal = new BigInteger(inputBuffer, getRadix());
            if (!inputVal.equals(BigInteger.ZERO)) {
                pendingValue = pendingValue.mod(inputVal);
            }
        } catch (Exception e) { /* ignore */ }
        pendingOp = 0;
        inputBuffer = pendingValue.toString(getRadix());
        currentValue = pendingValue;
        isNewInput = true;
    }

    public void power() {
        // Возведение в степень: pendingValue ^ inputBuffer
        if (pendingOp == 0) return;
        try {
            BigInteger inputVal = new BigInteger(inputBuffer, getRadix());
            // Ограничение степени, чтобы избежать переполнения памяти
            if (inputVal.compareTo(BigInteger.valueOf(1024)) < 0 && inputVal.compareTo(BigInteger.ZERO) >= 0) {
                pendingValue = pendingValue.pow(inputVal.intValue());
            }
        } catch (Exception e) { /* ignore */ }
        pendingOp = 0;
        inputBuffer = pendingValue.toString(getRadix());
        currentValue = pendingValue;
        isNewInput = true;
    }

    // === ГЕТТЕРЫ ДЛЯ UI (View → Model) ===

    public String getInputBuffer() { return inputBuffer; }  // Текущий ввод для главного дисплея
    public String getHexValue() { return currentValue.toString(16).toUpperCase(); }  // Значение в HEX
    public String getDecValue() { return currentValue.toString(10); }  // Значение в DEC
    public String getOctValue() { return currentValue.toString(8); }  // Значение в OCT
    public String getBinValue() { return currentValue.toString(2); }  // Значение в BIN
}