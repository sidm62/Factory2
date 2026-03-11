import org.example.module82.PalindromeChecker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;


class PalindromeCheckerTest {
    private PalindromeChecker checker;

    @BeforeEach
    void setUp() {
        checker = new PalindromeChecker();
    }
    @Test
    void TestSimplePalindrome() {
        assertTrue(checker.isPalindrome("radar"));
        assertTrue(checker.isPalindrome("level"));
    }
    @Test
    void TestPalindromeWithSpacesAndPunctuation() {
        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));
    }
    @Test
    void TestNonPalindrome() {
        assertFalse(checker.isPalindrome("hello"));
        assertFalse(checker.isPalindrome("world"));
    }
    @Test
    void TestPalindromeWithMixedCase() {
        assertTrue(checker.isPalindrome("Madam"));
    }
    @Test
    void TestEmptyAndNull() {
        assertFalse(checker.isPalindrome(null));
        assertTrue(checker.isPalindrome(""));
    }

}
