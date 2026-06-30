package Day1_27_06_2026;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindLargestElementOfArrayTest {

    @Test
    public void testBasiccases(){
        int[] arr = {3, 7, 1, 9, 4};
        int result = FindLargestElementOfArray.findlargestindex(arr);
        assertEquals(3,result);

    }
    @Test
    public void testslastoccurrance(){
        int[] arr = {5, 1, 5, 3, 5};
        int result = FindLargestElementOfArray.findlargestindex(arr);
        assertEquals(4,result);

    }
    @Test
    public void testSingleElement(){
        int[] arr = {10};
        int result = FindLargestElementOfArray.findlargestindex(arr);
        assertEquals(0,result);

    }
    @Test
    public void testAscendingOrder(){
        int[] arr = {1, 2, 3, 4, 5};
        int result = FindLargestElementOfArray.findlargestindex(arr);
        assertEquals(4,result);
    }
}
