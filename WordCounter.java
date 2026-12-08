/**
 * Завдання 7. Підрахувати кількість слів (лише літери a-z, A-Z) у реченні.
 */
public class WordCounter {

    /** Роздільники між лексемами: пробільні символи та розділові знаки. */
    private static final String SEPARATORS = "[\\s,.;:!?]+";

    public static void main(String[] args) {
        // дозволені значення
        test("The user with the nickname koala757677 this month left 3 times more comments "
                + "than the user with the nickname croco181dile181920 4 months ago"); // 19
        test("Hello, world!");                // 2
        test("abc123 456 x1y2");              // 0
        test("");                             // 0
        test("   ");                          // 0
        // заборонені значення
        test(null);
        test("Привіт world");
        test("user@mail 42");
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("countWords(" + arg + ") = " + countWords(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("countWords(" + arg + ") -> " + e);
        }
    }

    /**
     * Підраховує кількість слів у реченні. Слово - послідовність лише латинських літер.
     *
     * @param sentence речення
     * @return кількість слів
     * @throws NullPointerException     якщо sentence == null
     * @throws IllegalArgumentException якщо речення містить недопустимі символи
     */
    public static int countWords(String sentence) {
        validate(sentence);
        int count = 0;
        for (String token : sentence.split(SEPARATORS)) {
            if (token.matches("[a-zA-Z]+")) {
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
