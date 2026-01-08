package ds;

public class LongestPalindromSubstring {
    public static void main(String[] args) {
        String s = "ABRBADAADAB";
        System.out.println(longestPalindrome(s));
    }
    static String longestPalindrome(String str){
        if(str == null || str.length() <=1){
            return str;
        }

        int n = str.length();
        int start = 0;
        int maxLength = 0;
        for(int i=0;i < n;i++){
            //odd length palindrome
            int left = i,right = i;

            //odd length palindrome
            String oddSubstring = expandPalindrome(str,left,right);
            //even length palindrome
            String evenSubstring = expandPalindrome(str,left,right+1);
            System.out.println(oddSubstring.length() + " : "+ evenSubstring.length());
            if(oddSubstring.length() > evenSubstring.length()){
                if(oddSubstring.length()>maxLength){
                    maxLength = oddSubstring.length();
                    start = left;
                }
            }else{
                if(evenSubstring.length()>maxLength){
                    maxLength = evenSubstring.length();
                    start = left;
                }
            }
        }
        System.out.println(start + " : "+ maxLength + " : "+start+maxLength);
        return str.substring(start, start + maxLength);
    }
    static String expandPalindrome(String str, int left, int right){
        while(left>=0 && right<str.length() && str.charAt(left) == str.charAt(right)){
            left--;
            right++;
        }
        return str.substring(left+1, right);
    }
}
