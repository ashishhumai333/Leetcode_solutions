import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        int x=-121;                             //Enter your number to check
        System.out.println(isPalindrome(x));
    }

    //Main method to check whether the number is palindrome or not
    
    public static boolean isPalindrome(int x) {
        if(x<0) return false;
        int check=x;
        int ans=0;
        while(x>0){
            ans=(ans*10)+(x%10);
            x/=10;
        }
        return ans==check;

    }
}
