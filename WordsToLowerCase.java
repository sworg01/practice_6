/**
 * Завдання 11. Замінити усі слова у реченні тими самими словами,
 * записаними маленькими літерами. Числа та комбінації літер і цифр не змінюються.
 */
public class WordsToLowerCase {

    public static void main(String[] args) {
        // дозволені значення
        test("The user with the nickname koala757677 this month wrote 3 times more comments "
                + "than the user with the nickname croco181dile920 4 months ago");
        test("HELLO, World! ABC123 and 42.");
        test("already lower");
        test("");
        // заборонені значення
        test(null);
        test("HELLO СВІТ");
        test("C++ rocks");
    }

    private static void test(String s) {
        String arg = (s == null) ? "null" : "\"" + s + "\"";
        try {
            System.out.println("wordsToLowerCase(" + arg + ") = \"" + wordsToLowerCase(s) + "\"");
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("wordsToLowerCase(" + arg + ") -> " + e);
        }
    }

    /**
     * Повертає нове речення, у якому кожне слово (лише латинські літери) записане
     * маленькими літерами. Числа, комбінації літер і цифр, пробіли та розділові
     * знаки залишаються без змін.
     *
     * @param sentence речення
     * @return перетворене речення
     * @throws NullPointerException     якщо sentence == null
     * @throws IllegalArgumentException якщо речення містить недопустимі символи
     */
    public static String wordsToLowerCase(String sentence) {
        validate(sentence);
        StringBuilder result = new StringBuilder(sentence.length());
        char[] chars = sentence.toCharArray();
        int i = 0;
        while (i < chars.length) {
            if (isLatinLetterOrDigit(chars[i])) {
                // знаходимо кінець лексеми
                int start = i;
                while (i < chars.length && isLatinLetterOrDigit(chars[i])) {
                    i++;
                }
                String token = sentence.substring(start, i);
                result.append(token.matches("[a-zA-Z]+") ? token.toLowerCase() : token);
            } else {
                result.append(chars[i]);
                i++;
            }
        }
        return result.toString();
    }

    private static boolean isLatinLetterOrDigit(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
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
            if (!isLatinLetterOrDigit(c) && !Character.isWhitespace(c) && ",.;:!?".indexOf(c) < 0) {
                throw new IllegalArgumentException("Недопустимий символ '" + c + "' у реченні");
            }
        }
    }
}
