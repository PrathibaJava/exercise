package com.exercise.rle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RunLengthEncoderTest {

    @Test
    void testBasicEncoding() {
        assertEquals("a4b3c3", RunLengthEncoder.encode("aaaabbbccc".toCharArray()));
        assertEquals("a1b3c1d4", RunLengthEncoder.encode("abbbcdddd".toCharArray()));
        assertEquals("w4a3d1e1x6", RunLengthEncoder.encode("wwwwaaadexxxxxx".toCharArray()));
    }

    @Test
    void testSingleCharacter() {
        assertEquals("a1", RunLengthEncoder.encode("a".toCharArray()));
    }

    @Test
    void testEmptyInput() {
        assertEquals("", RunLengthEncoder.encode("".toCharArray()));
    }

    @Test
    void testNullInput() {
        assertEquals("", RunLengthEncoder.encode(null));
    }

    @Test
    void testNoRepetition() {
        assertEquals("a1b1c1d1", RunLengthEncoder.encode("abcd".toCharArray()));
    }

    @Test
    void testAllSameCharacter() {
        assertEquals("z5", RunLengthEncoder.encode("zzzzz".toCharArray()));
    }

    @Test
    void testEncodingWithSymbols() {
        assertEquals("!3@3#3", RunLengthEncoder.encode("!!!@@@###".toCharArray()));
    }
}