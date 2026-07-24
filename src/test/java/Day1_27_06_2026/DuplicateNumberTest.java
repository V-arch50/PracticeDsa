package Day1_27_06_2026;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DuplicateNumberTest {

    @Test
    public void firstTest(){
        int[] nums1 = {1,3,4,2,2};

        DuplicateNumber dn = new DuplicateNumber();
        int result = dn.findDuplicate(nums1);
        assertEquals(2,result);
    }
    @Test
    public void secondTest(){
        int[] nums2 = {3,1,3,4,2};
        DuplicateNumber dn = new DuplicateNumber();
        int result1 = dn.findDuplicate(nums2);
        assertEquals(3,result1);

    }
    @Test
    public void thirdTest(){
        int[] nums3 = {3,3,3,3,3};
        DuplicateNumber dn = new DuplicateNumber();
        int result2 = dn.findDuplicate(nums3);
        assertEquals(3,result2);;
    }
}
