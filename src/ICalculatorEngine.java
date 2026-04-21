/**
 * Интерфейс для движка калькулятора.
 * Определяет контракт для всех операций вычислений.
 * Принцип SOLID: Dependency Inversion (D) — зависимость от абстракции.
 */
public interface ICalculatorEngine {

    // === Ввод данных ===
    void inputDigit(String digit);           // Ввод цифры или символа (0-9, A-F)
    void inputOperation(char op);            // Ввод операции (+, -, *, /)

    // === Выполнение вычислений ===
    void calculate();                        // Выполнить отложенную операцию
    void modulo();                           // Остаток от деления (%)
    void power();                            // Возведение в степень (^)

    // === Управление состоянием ===
    void clear();                            // Полная очистка (C)
    void clearEntry();                       // Очистка текущего ввода (CE)
    void backspace();                        // Удаление последнего символа (⌫)
    void setBase(String base);               // Смена системы счисления (HEX/DEC/OCT/BIN)

    // === Геттеры для отображения (читаемое состояние) ===
    String getInputBuffer();                 // Текущий вводимый буфер
    String getHexValue();                    // Значение в шестнадцатеричной системе
    String getDecValue();                    // Значение в десятичной системе
    String getOctValue();                    // Значение в восьмеричной системе
    String getBinValue();                    // Значение в двоичной системе
}