public class IsSubsequence_392 {
    public static void main(String args[]){
        String s="aaaaaa", t="bbaaaa";
        System.out.println(isSubsequence(s,t));
    }

    public static boolean isSubsequenceOld(String s, String t) {
        int prevIndex=0;
        char[] tChars = t.toCharArray();
        char[] sChars = s.toCharArray();
        boolean isFound = false;
        if(sChars.length==0) return true;
        //if(sChars.length> tChars.length) return false;
        for (char c:sChars) {
            int curIndex=prevIndex;
            isFound = false;
            while(curIndex<tChars.length) {
                if(c == tChars[curIndex] && curIndex>=prevIndex) {
                    prevIndex=curIndex;
                    isFound=true;
                    break;
                } else if(c == tChars[curIndex] && curIndex<prevIndex) {
                    return false;
                }
                curIndex++;
            }
            if(!isFound) return isFound;
        }
        return isFound;
    }

    public static boolean isSubsequence(String s, String t) {
        int i=0, j=0;
        while(i<s.length() && j<t.length()) {
            if(s.charAt(i)==t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i==s.length();
    }
}
