package Date_30_June;

import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class RemoveDuplicatesSortedArrayTest {

    @Test
    public void firsttestcase(){
        RemoveDuplicateSortedArray rdsa = new RemoveDuplicateSortedArray();
        int [] nums1 = {1,1,2};
        int k = rdsa.removeduplicate(nums1);
        assertEquals(2, k);
    }
    @Test
    public void secondtestcase(){
        RemoveDuplicateSortedArray rdsa = new RemoveDuplicateSortedArray();
        int [] nums2 = {0,0,1,1,1,2,2,3,3,4};
        int k2 = rdsa.removeduplicate(nums2);
        assertEquals(5, k2);
    }
    @Test
    public void thirdtestcase(){
        RemoveDuplicateSortedArray rdsa = new RemoveDuplicateSortedArray();
        int [] nums3 = {1,2,3,4,5};
        int k3 = rdsa.removeduplicate(nums3);
        assertEquals(5, k3);
    }

}
