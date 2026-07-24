package Date_30_June;

public class PlusOne {

    public int[] plusone(int[] digits){
        for(int i = digits.length-1;i>=0;i--) {
            if (digits[i] < 9) {
                digits[i] = digits[i] + 1;
                return digits;
            }else{
                digits[i] = 0;
            }
        }
        int[] newarray = new int[digits.length+1];
        newarray[0] =1;
        return newarray;
    }
}
