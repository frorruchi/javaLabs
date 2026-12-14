package org.example.lambda;

import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilsTest {

    @Test
    void testRemoveDuplicates() {

        String[] array = {
                "Java", "Python", "Java", "C++", "Python"
        };

        String[] expected = {
                "Java", "Python", "C++"
        };

        String[] result = ArrayUtils.removeDuplicates(array);

        assertArrayEquals(expected, result);
    }

    @Test
    void testIntegerArray() {

        Integer[] array = {1, 2, 2, 3, 1, 4};

        Integer[] expected = {1, 2, 3, 4};

        assertArrayEquals(expected,
                ArrayUtils.removeDuplicates(array));
    }

    @Test
    void testEmptyArray() {

        String[] array = {};

        assertArrayEquals(array,
                ArrayUtils.removeDuplicates(array));
    }

    @Test
    void testArrayWithoutDuplicates() {

        Integer[] array = {1, 2, 3, 4};

        assertArrayEquals(array,
                ArrayUtils.removeDuplicates(array));
    }
}
