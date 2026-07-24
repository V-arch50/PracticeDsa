package Date_29_Jun;

import java.util.HashMap;

public class MajorityElement {
    public int majorityelemnt(int [] nums ){
        HashMap<Integer,Integer> count = new HashMap<>();

        for(int i =0; i<nums.length;i++){
            if(count.containsKey(nums[i])){
                count.put(nums[i], count.get(nums[i])+1);
            }else{
                count.put(nums[i],1);
            }
        }
        for(int key : count.keySet()){
            if (count.get(key)> nums.length/2){
                return key;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        MajorityElement me = new MajorityElement();
        int [] nums1 = {3,2,3};
        int k1 = new MajorityElement().majorityelemnt(nums1);
        System.out.println("Expected :" +k1);

        int [] nums2 = {2,2,1,1,1,2,2};
        int k2 = new MajorityElement().majorityelemnt(nums2);
        System.out.println("Expected :" +k2);

        int [] nums3 = {4,1,4,2,4,1,4,3,4};
        int k3 = new MajorityElement().majorityelemnt(nums3);
        System.out.println("Expected :" +k3);
    }
}
