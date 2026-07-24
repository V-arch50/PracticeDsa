package Day_01_july;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class SingleNumberTest {

    @Test
    public void firsttestcase(){
        SingleNumber sn = new SingleNumber();
        int[] nums1 = {4,1,2,1,2};
        int result = sn.singlenumber(nums1);
        assertEquals(4,result);
    }
    @Test
    public void secondtestcase(){
        SingleNumber sn = new SingleNumber();
        int[] nums2 = {2,2,1};
        int result2 = sn.singlenumber(nums2);
        assertEquals(1,result2);
    }
    @Test
    public void thirdtestcase(){
        SingleNumber sn = new SingleNumber();
        int[] nums3 = {1};
        int result3 = sn.singlenumber(nums3);
        assertEquals(1,result3);
    }

}
