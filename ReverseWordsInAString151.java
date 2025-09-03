import java.util.Deque;
import java.util.LinkedList;

public class ReverseWordsInAString151 {


    public static void main(String[] args) {
        String s = "a good   example";
        System.out.println(reverseWords(s));
        System.out.println(reverseWordsTest(s));
    }


    public static String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder newSentence = new StringBuilder();
        for(int word=words.length-1; word>=0; word--) {
            String wordTemp = words[word].trim();
            newSentence.append(wordTemp);
            if(wordTemp.length()!=0)  newSentence.append(" ");
        }
        return newSentence.toString().trim();
    }

    public static String reverseWordsTest(String s) {
        int left = 0, right = s.length() - 1;
        // Step 1: Trim leading and trailing spaces
        while (left <= right && s.charAt(left) == ' ') left++;
        while (left <= right && s.charAt(right) == ' ') right--;

        Deque<String> d = new LinkedList<>();
        StringBuilder word = new StringBuilder();

        // Step 2: Go from the last character to the first
        while (left <= right) {
            char c = s.charAt(left);

            // If it's a space and a word has been completely read
            if ((word.length() != 0) && (c == ' ')) {
                d.offerFirst(word.toString());
                word.setLength(0); // Reset the word
            } else if (c != ' ') {
                word.append(c); // Add non-space characters to the current word
            }
            left++;
        }

        // Add the last word
        d.offerFirst(word.toString());

        // Return the joined words in the order they were added to deque
        return String.join(" ", d);
    }
}
