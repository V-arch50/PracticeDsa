package Date_29_Jun;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;

public class MajorityElementTest {

    @Test
    public void firsttestcase(){
        MajorityElement me = new MajorityElement();
        int [] nums1 = {3,2,3};
        int k1 = new MajorityElement().majorityelemnt(nums1);
        int result =k1;
        assertEquals(3,result);
    }
    @Test
    public void secondtestcase(){
        MajorityElement me = new MajorityElement();
        int [] nums1 = {2,2,1,1,1,2,2};
        int k2 = new MajorityElement().majorityelemnt(nums1);
        int result =k2;
        assertEquals(2,result);
    }
    @Test
    public void thirdtestcase(){
        MajorityElement me = new MajorityElement();
        int [] nums3 = {4,1,4,2,4,1,4,3,4};
        int k3 = new MajorityElement().majorityelemnt(nums3);
        int result =k3;
        assertEquals(4,result);
    }
    @Test
    public void forthtestcase(){
        MajorityElement me = new MajorityElement();
        int [] nums4 = {3,2,5,5,3,5,0,1};
        int k4 = new MajorityElement().majorityelemnt(nums4);
        int result =k4;
        assertEquals(-1,result);
    }
}
