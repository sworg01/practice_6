/**
 * Завдання 6. Перетворення рядка з вісімковим числом у int.
 * Приклад: "777" -> 511.
 */
public class OctStringToInt {

    public static void main(String[] args) {
        // дозволені значення
        test("777");
        test("0");
        test("10");
        test("17777777777"); // Integer.MAX_VALUE
        // заборонені значення
        test(null);
        test("");
        test("789");
        test("7a7");
        test("20000000000"); // 2^31 - не вміщується в int
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("octStringToInt(" + arg + ") = " + octStringToInt(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("octStringToInt(" + arg + ") -> " + e);
        }
    }

    /**
     * Перетворює рядок, що містить вісімкове число, у значення int.
     *
     * @param s рядок з вісімковим числом (лише цифри 0-7)
     * @return значення числа
     * @throws NullPointerException     якщо s == null
     * @throws IllegalArgumentException якщо рядок порожній, містить недопустимі
     *                                  символи або число не вміщується в int
     */
    public static int octStringToInt(String s) {
        if (s == null) {
            throw new NullPointerException("Рядок не може бути null");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("Рядок не може бути порожнім");
        }
        long result = 0;
        for (char c : s.toCharArray()) {
            if (c < '0' || c > '7') {
                throw new IllegalArgumentException("Недопустимий символ '" + c + "' у рядку \"" + s + "\"");
            }
            result = result * 8 + (c - '0');
            if (result > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Число \"" + s + "\" не вміщується в int");
            }
        }
        return (int) result;
    }
}
