package com.poc;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

@DisplayName("StringProcessor")
@TestMethodOrder(MethodOrderer.DisplayName.class)
class StringProcessorTest {

    private StringProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new StringProcessor();
    }

    @ParameterizedTest(name = "\"{0}\" is a palindrome")
    @ValueSource(strings = {"racecar", "madam", "level", "A man a plan a canal Panama"})
    @DisplayName("identifies palindromes")
    void identifiesPalindromes(String input) {
        assertTrue(processor.isPalindrome(input));
    }

    @ParameterizedTest(name = "\"{0}\" is not a palindrome")
    @ValueSource(strings = {"hello", "world", "junit5"})
    @DisplayName("identifies non-palindromes")
    void identifiesNonPalindromes(String input) {
        assertFalse(processor.isPalindrome(input));
    }

    @ParameterizedTest(name = "reverse(\"{0}\") == \"{1}\"")
    @MethodSource("reverseTestCases")
    @DisplayName("reverses strings correctly")
    void reversesStrings(String input, String expected) {
        assertEquals(expected, processor.reverse(input));
    }

    static Stream<Arguments> reverseTestCases() {
        return Stream.of(
            Arguments.of("hello", "olleh"),
            Arguments.of("junit", "tinuj"),
            Arguments.of("",      ""     ),
            Arguments.of("a",     "a"    )
        );
    }

    @TestFactory
    @DisplayName("word count — dynamic tests")
    Stream<DynamicTest> wordCountDynamicTests() {
        return Stream.of(
            dynamicTest("null input → 0",            () -> assertEquals(0, processor.countWords(null))),
            dynamicTest("blank string → 0",          () -> assertEquals(0, processor.countWords("   "))),
            dynamicTest("single word → 1",           () -> assertEquals(1, processor.countWords("hello"))),
            dynamicTest("three words → 3",           () -> assertEquals(3, processor.countWords("foo bar baz"))),
            dynamicTest("extra spaces still count",  () -> assertEquals(2, processor.countWords("foo   bar")))
        );
    }

    @Test
    @DisplayName("throws IllegalArgumentException for null input in reverse")
    void throwsForNullInputInReverse() {
        assertThrows(IllegalArgumentException.class, () -> processor.reverse(null));
    }

    @Test
    @DisplayName("throws IllegalArgumentException for null input in isPalindrome")
    void throwsForNullInputInIsPalindrome() {
        assertThrows(IllegalArgumentException.class, () -> processor.isPalindrome(null));
    }
}
