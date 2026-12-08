/**
 * Завдання 3. Перетворення int у рядок у вісімковій системі числення.
 * Приклад: 511 -> "777".
 */
public class IntToOctString {

    public static void main(String[] args) {
        // дозволені значення
        test(511);
        test(0);
        test(8);
        test(64);
        test(Integer.MAX_VALUE);
        // заборонені значення
        test(-8);
        test(Integer.MIN_VALUE);
    }

    private static void test(int i) {
        try {
            System.out.println("intToOctString(" + i + ") = \"" + intToOctString(i) + "\"");
        } catch (IllegalArgumentException e) {
            System.out.println("intToOctString(" + i + ") -> " + e);
        }
    }

    /**
     * Перетворює невід'ємне ціле число у рядок у вісімковій системі числення.
     *
     * @param i невід'ємне число
     * @return рядок з вісімковим записом числа
     * @throws IllegalArgumentException якщо i від'ємне
     */
    public static String intToOctString(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним: " + i);
        }
        if (i == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            sb.append(i % 8);
            i /= 8;
        }
        return sb.reverse().toString();
    }
}
