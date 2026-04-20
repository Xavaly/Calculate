import java.math.BigInteger;

public class CalculatorEngine {
    private BigInteger currentValue = BigInteger.ZERO;
    private String inputBuffer = "0";
    private char pendingOp = 0;
    private BigInteger pendingValue = BigInteger.ZERO;
    private boolean isNewInput = true;
    private String currentBase = "DEC"; // HEX, DEC, OCT, BIN

    public void setBase(String base) {
        this.currentBase = base;
        // При смене системы сбрасываем буфер ввода, чтобы избежать невалидных символов
        inputBuffer = currentValue.toString(getRadix());
        isNewInput = true;
    }

    public void inputDigit(String digit) {
        // Игнорируем ввод, если символ не подходит под текущую систему счисления
        if (!isValidDigit(digit)) return;

        if (isNewInput) {
            inputBuffer = digit;
            isNewInput = false;
        } else {
            inputBuffer += digit;
        }
        updateCurrentValue();
    }

    public void inputOperation(char op) {
        if (pendingOp != 0) {
            calculate();
        }
        try {
            pendingValue = new BigInteger(inputBuffer, getRadix());
        } catch (Exception e) {
            pendingValue = currentValue;
        }
        pendingOp = op;
        isNewInput = true;
        inputBuffer = "0";
    }

    public void calculate() {
        if (pendingOp == 0) return;
        try {
            BigInteger inputVal = new BigInteger(inputBuffer, getRadix());
            switch (pendingOp) {
                case '+': currentValue = pendingValue.add(inputVal); break;
                case '-': currentValue = pendingValue.subtract(inputVal); break;
                case '*': currentValue = pendingValue.multiply(inputVal); break;
                case '/': if (!inputVal.equals(BigInteger.ZERO)) currentValue = pendingValue.divide(inputVal); break;
            }
        } catch (Exception e) {
            currentValue = pendingValue;
        }
        inputBuffer = currentValue.toString(getRadix());
        pendingOp = 0;
        pendingValue = BigInteger.ZERO;
        isNewInput = true;
    }

    public void clear() {
        currentValue = BigInteger.ZERO;
        inputBuffer = "0";
        pendingOp = 0;
        pendingValue = BigInteger.ZERO;
        isNewInput = true;
    }

    public void clearEntry() {
        inputBuffer = "0";
        isNewInput = true;
        currentValue = BigInteger.ZERO;
    }

    public void backspace() {
        if (inputBuffer.length() > 1) {
            inputBuffer = inputBuffer.substring(0, inputBuffer.length() - 1);
        } else {
            inputBuffer = "0";
            isNewInput = true;
        }
        try {
            currentValue = new BigInteger(inputBuffer, getRadix());
        } catch (Exception e) {
            currentValue = BigInteger.ZERO;
        }
    }

    private void updateCurrentValue() {
        try {
            currentValue = new BigInteger(inputBuffer, getRadix());
        } catch (NumberFormatException e) {
            // Игнорируем невалидный ввод
        }
    }

    private boolean isValidDigit(String digit) {
        try {
            int val = Integer.parseInt(digit, 16); // безопасно парсит 0-9, A-F
            return val < getRadix();
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private int getRadix() {
        switch (currentBase) {
            case "HEX": return 16;
            case "OCT": return 8;
            case "BIN": return 2;
            default: return 10;
        }
    }
    // Добавьте эти методы в конец класса перед последними геттерами

    public void modulo() {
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
        if (pendingOp == 0) return;
        try {
            BigInteger inputVal = new BigInteger(inputBuffer, getRadix());
            // Ограничим степень, чтобы не перегрузить память (макс 2^1024 примерно)
            if (inputVal.compareTo(BigInteger.valueOf(1024)) < 0 && inputVal.compareTo(BigInteger.ZERO) >= 0) {
                pendingValue = pendingValue.pow(inputVal.intValue());
            }
        } catch (Exception e) { /* ignore */ }
        pendingOp = 0;
        inputBuffer = pendingValue.toString(getRadix());
        currentValue = pendingValue;
        isNewInput = true;
    }

    // === Геттеры для UI ===
    public String getInputBuffer() { return inputBuffer; }
    public String getHexValue() { return currentValue.toString(16).toUpperCase(); }
    public String getDecValue() { return currentValue.toString(10); }
    public String getOctValue() { return currentValue.toString(8); }
    public String getBinValue() { return currentValue.toString(2); }
}