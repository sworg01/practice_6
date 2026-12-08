/**
 * Завдання 8. Підрахувати кількість цілих чисел (лише цифри 0-9) у реченні.
 */
public class NumberCounter {

    /** Роздільники між лексемами: пробільні символи та розділові знаки. */
    private static final String SEPARATORS = "[\\s,.;:!?]+";

    public static void main(String[] args) {
        // дозволені значення
        test("The user with the nickname koala757677 this month wrote 3 times more comments "
                + "than the user with the nickname croco181dile920 4 months ago"); // 2
        test("1 2 3, 45 and 678!");           // 5
        test("abc123 no numbers here");       // 0
        test("");                             // 0
        // заборонені значення
        test(null);
        test("Ціна 100");
        test("-5 + 3");
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("countNumbers(" + arg + ") = " + countNumbers(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("countNumbers(" + arg + ") -> " + e);
        }
    }

    /**
     * Підраховує кількість цілих чисел у реченні. Число - послідовність лише цифр.
     *
     * @param sentence речення
     * @return кількість чисел
     * @throws NullPointerException     якщо sentence == null
     * @throws IllegalArgumentException якщо речення містить недопустимі символи
     */
    public static int countNumbers(String sentence) {
        validate(sentence);
        int count = 0;
        for (String token : sentence.split(SEPARATORS)) {
            if (token.matches("[0-9]+")) {
                count++;
            }
        }
        return count;
    }

    /**
     * Перевіряє, що речення не null і складається лише з латинських літер, цифр,
     * пробільних символів та розділових знаків , . ; : ! ?
     */
    private static void validate(String sentence) {
        if (sentence == null) {
            throw new NullPointerException("Речення не може бути null");
        }
        for (char c : sentence.toCharArray()) {
            boolean ok = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
                    || Character.isWhitespace(c) || ",.;:!?".indexOf(c) >= 0;
            if (!ok) {
                throw new IllegalArgumentException("Недопустимий символ '" + c + "' у реченні");
            }
        }
    }
}
