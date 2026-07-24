package Day2_28_06_2026;

import junit.framework.Assert;
import org.junit.jupiter.api.Test;
import static junit.framework.Assert.assertEquals;
public class RemoveElementTest {
    @Test
    public void firsttestcase(){
        RemoveElement re = new RemoveElement();
        int nums1 [] = {3,2,2,3};
        int k1 = re.removeelement(nums1,3);
        int result1 = k1;
        assertEquals(2,  result1);
     }
     @Test
    public void secondtestcase(){
        RemoveElement re = new RemoveElement();
        int nums2 [] = {0,1,2,2,3,0,4,2};
        int k2 = re.removeelement(nums2,2);
        int result2 = k2;
        assertEquals(5,  result2);
    }
    @Test
    public void thirdtestcase(){
        RemoveElement re = new RemoveElement();
        int nums3 [] = {1,1,1,1};
        int k3 = re.removeelement(nums3,1);
        int result3 = k3;
        assertEquals(0,  result3);
    }
    @Test
    public void forthtestcase(){
        RemoveElement re = new RemoveElement();
        int nums4 [] = {1,2,3,4};
        int k4 = re.removeelement(nums4,5);
        int result4 = k4;
        assertEquals(4,  result4);
    }


}
