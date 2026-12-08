/**
 * Завдання 1. Перетворення int у рядок у шістнадцятковій системі числення.
 * Приклад: 51966 -> "CAFE".
 */
public class IntToHexString {

    private static final char[] DIGITS = "0123456789ABCDEF".toCharArray();

    public static void main(String[] args) {
        // дозволені значення
        test(51966);
        test(0);
        test(15);
        test(255);
        test(Integer.MAX_VALUE);
        // заборонені значення
        test(-1);
        test(Integer.MIN_VALUE);
    }

    private static void test(int i) {
        try {
            System.out.println("intToHexString(" + i + ") = \"" + intToHexString(i) + "\"");
        } catch (IllegalArgumentException e) {
            System.out.println("intToHexString(" + i + ") -> " + e);
        }
    }

    /**
     * Перетворює невід'ємне ціле число у рядок у шістнадцятковій системі числення.
     *
     * @param i невід'ємне число
     * @return рядок з шістнадцятковим записом числа (великі літери)
     * @throws IllegalArgumentException якщо i від'ємне
     */
    public static String intToHexString(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним: " + i);
        }
        if (i == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            sb.append(DIGITS[i % 16]);
            i /= 16;
        }
        return sb.reverse().toString();
    }
}
