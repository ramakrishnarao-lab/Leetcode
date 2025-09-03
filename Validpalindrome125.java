public class Validpalindrome125 {

    public static void main(String args[]) {
        String s=" ";
        System.out.println(isPalindrome(s));
    }

    public static boolean isPalindrome(String s) {
        if(s.trim().isEmpty()) return true;
        StringBuilder sBuilder = new StringBuilder();
        s=s.toLowerCase();
        for (int i=0; i<s.length(); i++){
            if((s.charAt(i)>=48 && s.charAt(i)<=57) || (s.charAt(i)>=97 && s.charAt(i)<=122))
            {
                sBuilder=sBuilder.append(s.charAt(i));
            }
        }
        s=sBuilder.toString();
        int incrmentor=0, decrementor=s.length();
        while(incrmentor<s.length()/2) {
            if(s.charAt(incrmentor)!=s.charAt(decrementor-1)) return false;
            incrmentor++;
            decrementor--;
        }
        return true;
    }


    public static boolean isPalindromeSpaceOptimized(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left<right) {
            while (left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false; // Not a palindrome if any mismatch occurs
            }

            // Move pointers inward
            left++;
            right--;
        }

        return true;
    }
}
