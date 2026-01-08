package ds;

import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
       Map<Character,Integer> map =new HashMap<>();
    }
    static String longestPalindromicSubstring(String s, int left , int right){
        int maxLen = 0;
        while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
            int maxCurrentLen = right - left + 1;
            left--;
            right++;

        }
        return s.substring(left+1, right);

    }
}
