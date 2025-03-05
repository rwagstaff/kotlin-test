package my.trim;

import java.util.Arrays;

/**
 * Verifying Java bug
 * <a href="https://bugs.openjdk.org/browse/JDK-8200378">...</a>
 */
public class TestTrim {

    public static void main(String[] args) {
        System.out.println("Trimming strings with different unicode characters");
        int spaceUnicode = 32;
        int germanUmlautUnicode = 228;
        int chineseUnicode = 22823;
        int enQuad = 8192;

        char[][] chars = {
                Character.toChars(spaceUnicode),
                Character.toChars(germanUmlautUnicode),
                Character.toChars(chineseUnicode),
                Character.toChars(enQuad)
        };

        Arrays.stream(chars).map(String::new).forEach(s -> {
            System.out.println("String: " + s);
            System.out.println("Trimmed length: " + s.trim().length());
            System.out.println("Stripped Length: " + s.strip().length());
        });
    }
}
