/**
 * Завдання 5. Перетворення рядка з двійковим числом у int.
 * Приклад: "10101" -> 21.
 */
public class BinaryStringToInt {

    public static void main(String[] args) {
        // дозволені значення
        test("10101");
        test("0");
        test("1");
        test("11111111");
        test("1111111111111111111111111111111"); // 31 одиниця = Integer.MAX_VALUE
        // заборонені значення
        test(null);
        test("");
        test("10201");
        test("1 0");
        test("10000000000000000000000000000000"); // 2^31 - не вміщується в int
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("binaryStringToInt(" + arg + ") = " + binaryStringToInt(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("binaryStringToInt(" + arg + ") -> " + e);
        }
    }

    /**
     * Перетворює рядок, що містить двійкове число, у значення int.
     *
     * @param s рядок з двійковим числом (лише символи '0' та '1')
     * @return значення числа
     * @throws NullPointerException     якщо s == null
     * @throws IllegalArgumentException якщо рядок порожній, містить недопустимі
     *                                  символи або число не вміщується в int
     */
    public static int binaryStringToInt(String s) {
        if (s == null) {
            throw new NullPointerException("Рядок не може бути null");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("Рядок не може бути порожнім");
        }
        long result = 0;
        for (char c : s.toCharArray()) {
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("Недопустимий символ '" + c + "' у рядку \"" + s + "\"");
            }
            result = result * 2 + (c - '0');
            if (result > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Число \"" + s + "\" не вміщується в int");
            }
        }
        return (int) result;
    }
}
