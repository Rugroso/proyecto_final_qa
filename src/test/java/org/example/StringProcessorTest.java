package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringProcessorTest {

    private StringProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new StringProcessor();
    }

    // ========== Tests for reverse() ==========

    // Verifica que `reverse` invierte la cadena dada
    @Test
    void reverse_withValidString_returnsReversedString() {
        // Arrange
        String input = "hello";

        // Act
        String result = processor.reverse(input);

        // Assert
        assertEquals("olleh", result);
    }

    // Verifica que `reverse` en una cadena de un carácter devuelve el mismo carácter
    @Test
    void reverse_withSingleCharacter_returnsSameCharacter() {
        // Arrange
        String input = "a";

        // Act
        String result = processor.reverse(input);

        // Assert
        assertEquals("a", result);
    }

    // Verifica que `reverse` sobre cadena vacía devuelve cadena vacía
    @Test
    void reverse_withEmptyString_returnsEmptyString() {
        // Arrange
        String input = "";

        // Act
        String result = processor.reverse(input);

        // Assert
        assertEquals("", result);
    }

    // Verifica que `reverse` lanza IllegalArgumentException cuando la entrada es null
    @Test
    void reverse_withNullInput_throwsIllegalArgumentException() {
        // Arrange
        String input = null;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            processor.reverse(input);
        });
    }

    // Verifica que `reverse` maneja caracteres especiales correctamente
    @Test
    void reverse_withSpecialCharacters_returnsReversedString() {
        // Arrange
        String input = "hello123!";

        // Act
        String result = processor.reverse(input);

        // Assert
        assertEquals("!321olleh", result);
    }

    // ========== Tests for isPalindrome() ==========

    // Verifica que `isPalindrome` detecta un palíndromo simple
    @Test
    void isPalindrome_withValidPalindrome_returnsTrue() {
        // Arrange
        String input = "racecar";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    // Verifica que `isPalindrome` es case-insensitive para palíndromos
    @Test
    void isPalindrome_withMixedCasePalindrome_returnsTrue() {
        // Arrange
        String input = "RaceCar";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    // Verifica que `isPalindrome` ignora espacios y caracteres no alfanuméricos
    @Test
    void isPalindrome_withPalindromeWithSpaces_returnsTrue() {
        // Arrange
        String input = "A man a plan a canal Panama";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    // Verifica que `isPalindrome` devuelve false para una cadena no palíndroma
    @Test
    void isPalindrome_withNonPalindrome_returnsFalse() {
        // Arrange
        String input = "hello";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isPalindrome` devuelve false si la entrada es null
    @Test
    void isPalindrome_withNullInput_returnsFalse() {
        // Arrange
        String input = null;

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isPalindrome` devuelve false para cadena vacía
    @Test
    void isPalindrome_withEmptyString_returnsFalse() {
        // Arrange
        String input = "";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isPalindrome` considera palíndromo una cadena de un carácter
    @Test
    void isPalindrome_withSingleCharacter_returnsTrue() {
        // Arrange
        String input = "a";

        // Act
        boolean result = processor.isPalindrome(input);

        // Assert
        assertTrue(result);
    }

    // ========== Tests for countVowels() ==========

    // Verifica que `countVowels` cuenta correctamente las vocales en minúscula
    @Test
    void countVowels_withMultipleVowels_returnsCorrectCount() {
        // Arrange
        String input = "hello";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(2, result);
    }

    // Verifica que `countVowels` cuenta correctamente las vocales en mayúscula
    @Test
    void countVowels_withUpperCaseVowels_returnsCorrectCount() {
        // Arrange
        String input = "HELLO";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(2, result);
    }

    // Verifica que `countVowels` cuenta vocales independientemente de case
    @Test
    void countVowels_withMixedCase_returnsCorrectCount() {
        // Arrange
        String input = "Education";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(5, result);
    }

    // Verifica que `countVowels` devuelve 0 cuando no hay vocales
    @Test
    void countVowels_withNoVowels_returnsZero() {
        // Arrange
        String input = "xyz";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(0, result);
    }

    // Verifica que `countVowels` devuelve 0 si la entrada es null
    @Test
    void countVowels_withNullInput_returnsZero() {
        // Arrange
        String input = null;

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(0, result);
    }

    // Verifica que `countVowels` devuelve 0 para cadena vacía
    @Test
    void countVowels_withEmptyString_returnsZero() {
        // Arrange
        String input = "";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(0, result);
    }

    // Verifica que `countVowels` cuenta todas las vocales cuando la cadena solo contiene vocales
    @Test
    void countVowels_withOnlyVowels_returnsCorrectCount() {
        // Arrange
        String input = "aeiou";

        // Act
        int result = processor.countVowels(input);

        // Assert
        assertEquals(5, result);
    }

    // ========== Tests for capitalizeWords() ==========

    // Verifica que `capitalizeWords` capitaliza la primera letra de cada palabra
    @Test
    void capitalizeWords_withMultipleWords_capitalizesEachWord() {
        // Arrange
        String input = "hello world";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello World", result);
    }

    // Verifica que `capitalizeWords` funciona con una sola palabra
    @Test
    void capitalizeWords_withSingleWord_capitalizesWord() {
        // Arrange
        String input = "hello";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello", result);
    }

    // Verifica que `capitalizeWords` normaliza case y capitaliza correctamente
    @Test
    void capitalizeWords_withMixedCase_capitalizesCorrectly() {
        // Arrange
        String input = "hELLo WoRLD";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello World", result);
    }

    // Verifica que `capitalizeWords` devuelve null si la entrada es null
    @Test
    void capitalizeWords_withNullInput_returnsNull() {
        // Arrange
        String input = null;

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertNull(result);
    }

    // Verifica que `capitalizeWords` devuelve cadena vacía para entrada vacía
    @Test
    void capitalizeWords_withEmptyString_returnsEmptyString() {
        // Arrange
        String input = "";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("", result);
    }

    // Verifica que `capitalizeWords` capitaliza correctamente palabras de un carácter
    @Test
    void capitalizeWords_withSingleCharacterWords_capitalizesCorrectly() {
        // Arrange
        String input = "a b c";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("A B C", result);
    }

    // Verifica que `capitalizeWords` mantiene espacios múltiples entre palabras
    @Test
    void capitalizeWords_withMultipleSpaces_handlesCorrectly() {
        // Arrange
        String input = "hello  world";

        // Act
        String result = processor.capitalizeWords(input);

        // Assert
        assertEquals("Hello  World", result);
    }

    // ========== Tests for isNumeric() ==========

    // Verifica que `isNumeric` devuelve true para una cadena compuesta solo por dígitos
    @Test
    void isNumeric_withValidNumericString_returnsTrue() {
        // Arrange
        String input = "12345";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertTrue(result);
    }

    // Verifica que `isNumeric` funciona para un solo dígito
    @Test
    void isNumeric_withSingleDigit_returnsTrue() {
        // Arrange
        String input = "5";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertTrue(result);
    }

    // Verifica que `isNumeric` devuelve false para cadenas alfanuméricas
    @Test
    void isNumeric_withAlphanumeric_returnsFalse() {
        // Arrange
        String input = "123abc";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isNumeric` devuelve false para cadenas solo con letras
    @Test
    void isNumeric_withLettersOnly_returnsFalse() {
        // Arrange
        String input = "hello";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isNumeric` devuelve false si la entrada es null
    @Test
    void isNumeric_withNullInput_returnsFalse() {
        // Arrange
        String input = null;

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isNumeric` devuelve false para cadena vacía
    @Test
    void isNumeric_withEmptyString_returnsFalse() {
        // Arrange
        String input = "";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isNumeric` devuelve false para números negativos representados como cadena
    @Test
    void isNumeric_withNegativeNumber_returnsFalse() {
        // Arrange
        String input = "-123";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }

    // Verifica que `isNumeric` devuelve false para números decimales representados como cadena
    @Test
    void isNumeric_withDecimalNumber_returnsFalse() {
        // Arrange
        String input = "12.34";

        // Act
        boolean result = processor.isNumeric(input);

        // Assert
        assertFalse(result);
    }
}
