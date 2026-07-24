package Day2_28_06_2026;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;

public class ReverseIntegerTest {

    @Test
    public void firsttestcase(){
        int x =123;
        ReverseInteger ri = new ReverseInteger();
        int result  = ri.reverse(x);
        assertEquals(321,result);
    }
    @Test
    public void secondtestcase(){
        int x =-123;
        ReverseInteger ri2 = new ReverseInteger();
        int result1  = ri2.reverse(x);
        assertEquals(-321,result1);
    }
    @Test
    public void thirdtestcase(){
        int x =120;
        ReverseInteger ri = new ReverseInteger();
        int result  = ri.reverse(x);
        assertEquals(21,result);
    }
    @Test
    public void forthtestcase(){
        int x =1534236469;
        ReverseInteger ri = new ReverseInteger();
        int result  = ri.reverse(x);
        assertEquals(0,result);
    }

}
