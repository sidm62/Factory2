import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.example.module81.StringManipulator;

class StringManipulatorTest {
    private StringManipulator manipulator;

    @BeforeEach
    void setUp() {
        manipulator = new StringManipulator();
    }

    @Test
    void testConcat() {
        assertEquals("HelloWorld", manipulator.concat("Hello", "World"));
        assertEquals("Hello ", manipulator.concat("Hello", " "));
        assertEquals("", manipulator.concat("", ""));
    }

    @Test
    void testFindLength() {
        assertEquals(5, manipulator.findLength("Hello"));
        assertEquals(0, manipulator.findLength(""));
        assertEquals(0, manipulator.findLength(null));
    }

    @Test
    void testConvertToUpperCase() {
        assertEquals("HELLO", manipulator.convertToUpperCase("hello"));
        assertEquals("", manipulator.convertToUpperCase(""));
}

    @Test
    void testConvertToLowerCase() {
        assertEquals("hello", manipulator.convertToLowerCase("HELLO"));
        assertEquals("", manipulator.convertToLowerCase(""));
    }

    @Test
    void testContainsSubstring() {
        assertTrue(manipulator.containsSubstring("Hello World", "World"));
        assertFalse(manipulator.containsSubstring("Hello World", "world"));
        assertFalse(manipulator.containsSubstring(null, "test"));
        assertFalse(manipulator.containsSubstring("Hello", null));
    }}
