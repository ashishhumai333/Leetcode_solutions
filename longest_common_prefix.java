public class longest_common_prefix {
    public static void main(String[] args) {
        String[] strs = new String[]{"flower", "flow", "flight"};
        String s=longestCommonPrefix(strs);
        System.out.println(s);
    }
    public static String longestCommonPrefix(String[] strs) {
        if(strs == null || strs.length==0) return "";
        String ans=strs[0];
        int len=ans.length();
        for(int i=1;i<strs.length;i++){
            String s=strs[i];
            while(len>s.length() || !ans.equals(s.substring(0,len))){
                len--;
                if(len==0) return "";
                ans=ans.substring(0,len);
            }
            
        }
        return ans;
    }
}
