/**
 * Завдання 4. Перетворення рядка з шістнадцятковим числом у int.
 * Приклад: "CAFE" -> 51966.
 */
public class HexStringToInt {

    private static final String DIGITS = "0123456789ABCDEF";

    public static void main(String[] args) {
        // дозволені значення
        test("CAFE");
        test("cafe");
        test("0");
        test("FF");
        test("7FFFFFFF");
        // заборонені значення
        test(null);
        test("");
        test("CAFEZ");
        test("-1");
        test("80000000");
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("hexStringToInt(" + arg + ") = " + hexStringToInt(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("hexStringToInt(" + arg + ") -> " + e);
        }
    }

    /**
     * Перетворює рядок, що містить шістнадцяткове число, у значення int.
     * Допускаються цифри 0-9 та літери A-F (у будь-якому регістрі).
     *
     * @param s рядок з шістнадцятковим числом
     * @return значення числа
     * @throws NullPointerException     якщо s == null
     * @throws IllegalArgumentException якщо рядок порожній, містить недопустимі
     *                                  символи або число не вміщується в int
     */
    public static int hexStringToInt(String s) {
        if (s == null) {
            throw new NullPointerException("Рядок не може бути null");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("Рядок не може бути порожнім");
        }
        long result = 0;
        for (char c : s.toUpperCase().toCharArray()) {
            int digit = DIGITS.indexOf(c);
            if (digit < 0) {
                throw new IllegalArgumentException("Недопустимий символ '" + c + "' у рядку \"" + s + "\"");
            }
            result = result * 16 + digit;
            if (result > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Число \"" + s + "\" не вміщується в int");
            }
        }
        return (int) result;
    }
}
