package Date_30_June;

import junit.framework.Assert;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class PlusOneTest {

    @Test
    public void firsttestcase(){
        PlusOne po = new PlusOne();
        int [] digits1 = {1,2,3};
        int [] result1 = po.plusone(digits1);
        assertArrayEquals(new int[]{1,2,4}, result1);

    }
    @Test
    public void secondtestcase(){
        PlusOne po = new PlusOne();
        int [] digits2 = {4,3,2,1};
        int [] result2 = po.plusone(digits2);
        assertArrayEquals(new int[]{4,3,2,2}, result2);
    }
    @Test
    public void thirdtestcase(){
        PlusOne po = new PlusOne();
        int [] digits3 = {9};
        int [] result3 = po.plusone(digits3);
        assertArrayEquals(new int[]{1,0}, result3);
    }
    @Test
    public void forthtestcase(){
        PlusOne po = new PlusOne();
        int [] digits4 = {9,9,9};
        int [] result4 = po.plusone(digits4);
        assertArrayEquals(new int[]{1,0,0,0}, result4);
    }

}
