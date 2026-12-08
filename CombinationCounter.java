/**
 * Завдання 9. Підрахувати кількість комбінацій літер та цифр у реченні.
 */
public class CombinationCounter {

    /** Роздільники між лексемами: пробільні символи та розділові знаки. */
    private static final String SEPARATORS = "[\\s,.;:!?]+";

    public static void main(String[] args) {
        // дозволені значення
        test("The user with the nickname koala757677 this month wrote 3 times more comments "
                + "than the user with the nickname croco181dile920 4 months ago"); // 2
        test("a1 2b c3d 44 word");            // 3
        test("only words here");              // 0
        test("");                             // 0
        // заборонені значення
        test(null);
        test("koala_757677");
        test("k0ala ведмідь");
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("countCombinations(" + arg + ") = " + countCombinations(s));
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("countCombinations(" + arg + ") -> " + e);
        }
    }

    /**
     * Підраховує кількість комбінацій літер та цифр у реченні, тобто лексем,
     * що одночасно містять хоча б одну латинську літеру та хоча б одну цифру.
     *
     * @param sentence речення
     * @return кількість комбінацій
     * @throws NullPointerException     якщо sentence == null
     * @throws IllegalArgumentException якщо речення містить недопустимі символи
     */
    public static int countCombinations(String sentence) {
        validate(sentence);
        int count = 0;
        for (String token : sentence.split(SEPARATORS)) {
            if (token.matches(".*[a-zA-Z].*") && token.matches(".*[0-9].*")) {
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
 
