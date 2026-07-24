package Date_29_Jun;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;

public class MissingNumberTest {

    @Test
    public void firsttestcase(){
        MissingNumber mn = new MissingNumber();
        int [] nums1 = {3,0,1};
        int result = new MissingNumber().missingnumber(nums1);
        assertEquals(3,result);
    }
    @Test
    public void secondtestcase(){
        MissingNumber mn = new MissingNumber();
        int [] nums2 = {0,1};
        int result2 = new MissingNumber().missingnumber(nums2);
        assertEquals(2,result2);
    }
    @Test
    public void thirdtestcase(){
        MissingNumber mn = new MissingNumber();
        int [] nums3 = {9,6,4,2,3,5,7,0,1};
        int result3 = new MissingNumber().missingnumber(nums3);
        assertEquals(8, result3);
    }
}
