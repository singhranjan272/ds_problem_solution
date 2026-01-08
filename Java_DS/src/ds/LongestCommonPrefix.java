class LongestCommonPrefix{
    public static void main(String[] args) {
        String[] str = {"flower","flow","flight"};
        System.out.println(longestCommonPrefix(str));
    }
    public static String longestCommonPrefix(String[] str) {
        if( str == null || str.length<1){
            return null;
        }
        String prefix = str[0];
        for(int i=1;i<str.length;i++){

            if(!str[i].startsWith(prefix)){
                prefix = prefix.substring(0,prefix.length()-1);
                i=i-1;
            }

        }
        return prefix;

    }
}