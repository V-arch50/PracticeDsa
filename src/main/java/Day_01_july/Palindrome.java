package Day_01_july;

public class Palindrome {

    public boolean ispalindrome(int x){
        if(x<0) return false;
        if(x!=0 && x%10==0) return false;

        int original =x;
        int reversed = 0;

        while(x!=0){
            int lastDigit = x % 10;        // extract last digit
            reversed = reversed * 10 + lastDigit;  // build reversed number
            x = x / 10;
        }
        return original == reversed;

    }
}
