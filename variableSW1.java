
import java.util.*;

public class variableSW1 {

    static String longestSubstring(String s) {
        int max = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            boolean visited[] = new boolean[26];

            for (int j = i; j < s.length(); j++) {
                char ch = s.charAt(j);

                if (visited[ch - 'a'] == true)
                    break;
                else {
                    visited[ch - 'a'] = true;

                    if (j - i + 1 > max) {
                        max = j - i + 1;
                        start = i;
                    }
                }
            }
        }

        return s.substring(start, start + max);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String ans = longestSubstring(s);

        System.out.println("Longest Substring: " + ans);
        System.out.println("Length: " + ans.length());

        sc.close();
    }
}
