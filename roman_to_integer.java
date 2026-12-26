import java.util.*;
public class roman_to_integer {
    public static void main(String[] args) {
        String s="XLV";                     //Enter your String Here
        int ans=romanToInt(s);
        System.out.println(ans);
    }


    //Main method to convert the romanToInt starts here
    
        /*  Symbol           Value
                I             1
                V             5
                X             10
                L             50
                C             100
                D             500
                M             1000   */
    public static int romanToInt(String s) {
        int ans=0;
        Map<Character,Integer> m=new HashMap<>();
        m.put('I',1);
        m.put('V',5);
        m.put('X',10);
        m.put('L',50);
        m.put('C',100);
        m.put('D', 500);
        m.put('M',1000);
        for(int i=0;i<s.length()-1;i++){
            if(m.get(s.charAt(i))<m.get(s.charAt(i+1))){
                ans-=m.get(s.charAt(i));
            }else{
                ans+=m.get(s.charAt(i));
            }
        }
        return ans+m.get(s.charAt(s.length()-1));
    }
}
