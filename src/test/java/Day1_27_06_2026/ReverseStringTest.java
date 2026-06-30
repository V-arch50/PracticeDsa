package Day1_27_06_2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ReverseStringTest {

    @Test
    public void firsttestcase(){
        char[] s = {'h','e','l','l','o'};
        char[] expected = {'o','l','l','e','h'};

        ReverseString rs = new ReverseString();
        rs.reversestring(s);
        assertArrayEquals(expected,s);
    }
    @Test
    public void secondcase(){
        char[] s = {'a'};
        char[] expected = {'a'};

        ReverseString rs2 = new ReverseString();
        rs2.reversestring(s);
        assertArrayEquals(expected,s);
    }
    @Test
    public void thirdcase(){
        char[] s = {'a','b'};
        char[] expected = {'b','a'};

        ReverseString rs3 = new ReverseString();
        rs3.reversestring(s);
        assertArrayEquals(expected,s);
    }
    @Test
    public void forthcase(){
        char[] s = {'r','a','c','e','c','a','r'};
        char[] expected = {'r','a','c','e','c','a','r'};

        ReverseString rs4 = new ReverseString();
        rs4.reversestring(s);
        assertArrayEquals(expected,s);
    }
}
