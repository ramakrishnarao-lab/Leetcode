public class LongestCommonPrefix14 {
    public static void main(String args[]) {
        String[] strs = {"dog","racecar","car"};
        System.out.println(longestCommonPrefix(strs));
    }

    public static String longestCommonPrefix(String[] strs) {
        if(strs==null || strs.length==0)
            return "";
        String longestCommonPrefix = strs[0];
        for(int strIndex=1; strIndex<strs.length; strIndex++){
            String smallerString = longestCommonPrefix;
            String comparingString = strs[strIndex];
            if(longestCommonPrefix.length()>strs[strIndex].length()){
                smallerString = strs[strIndex];
                comparingString = longestCommonPrefix;
            }
            int itrSmallerString = 0;
            StringBuilder tempLongestCommonPrefix = new StringBuilder();
            while(itrSmallerString<smallerString.length() && comparingString.charAt(itrSmallerString)==smallerString.charAt(itrSmallerString)) {
                tempLongestCommonPrefix.append(smallerString.charAt(itrSmallerString));
                itrSmallerString++;
            }
            longestCommonPrefix = tempLongestCommonPrefix.toString();
        }
        return longestCommonPrefix;
    }
}
