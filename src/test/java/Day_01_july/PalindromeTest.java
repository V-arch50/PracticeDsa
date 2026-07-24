package Day_01_july;

import junit.framework.Assert;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertFalse;
import static junit.framework.Assert.assertTrue;

public class PalindromeTest {

    @Test
    public void firsttest(){
        Palindrome pl = new Palindrome();
        int x1 = 121;
        boolean result = pl.ispalindrome(x1);
        assertTrue(result);
    }
    @Test
    public void secondtest(){
        Palindrome pl = new Palindrome();
        int x1 = -121;
        boolean result2 = pl.ispalindrome(x1);
        assertFalse(result2);
    }
    @Test
    public void thirdtest(){
        Palindrome pl = new Palindrome();
        int x1 = 10 ;
        boolean result3 = pl.ispalindrome(x1);
        assertFalse(result3);
    }
    @Test
    public void forthtest(){
        Palindrome pl = new Palindrome();
        int x1 = 0;
        boolean result3 = pl.ispalindrome(x1);
        assertTrue(result3);
    }
}

