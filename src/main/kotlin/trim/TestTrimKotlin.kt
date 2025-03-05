package trim

import java.util.Arrays

fun main() {
    println("Trimming strings with different unicode characters")
    val spaceUnicode = 32 // \u0020
    val germanUmlautUnicode = 228
    val chineseUnicode = 22823
    val enQuad = 8192

    val chars = arrayOf(
        Character.toChars(spaceUnicode),
        Character.toChars(germanUmlautUnicode),
        Character.toChars(chineseUnicode),
        Character.toChars(enQuad)
    )

    Arrays.stream(chars).map { value: CharArray? ->
        String(
            value!!
        )
    }.forEach { s: String ->
        println("String: $s")
        println("Trimmed length: " + s.trim().length)
    }
}
