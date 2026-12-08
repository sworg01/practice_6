/**
 * Завдання 2. Перетворення int у рядок у двійковій системі числення.
 * Приклад: 21 -> "10101".
 */
public class IntToBinaryString {

    public static void main(String[] args) {
        // дозволені значення
        test(21);
        test(0);
        test(1);
        test(1024);
        test(Integer.MAX_VALUE);
        // заборонені значення
        test(-5);
        test(Integer.MIN_VALUE);
    }

    private static void test(int i) {
        try {
            System.out.println("intToBinaryString(" + i + ") = \"" + intToBinaryString(i) + "\"");
        } catch (IllegalArgumentException e) {
            System.out.println("intToBinaryString(" + i + ") -> " + e);
        }
    }

    /**
     * Перетворює невід'ємне ціле число у рядок у двійковій системі числення.
     *
     * @param i невід'ємне число
     * @return рядок з двійковим записом числа
     * @throws IllegalArgumentException якщо i від'ємне
     */
    public static String intToBinaryString(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним: " + i);
        }
        if (i == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (i > 0) {
            sb.append(i % 2);
            i /= 2;
        }
        return sb.reverse().toString();
    }
}
