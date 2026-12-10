
import java.util.*;

public class variableSW3 {

    static String longestSubstring(String s) {

        int l = 0, r = 0, max_len = 0;
        int start = 0;

        boolean visited[] = new boolean[26];

        while (r < s.length()) {

            char ch = s.charAt(r);

            while (visited[ch - 'a'] == true) {
                visited[s.charAt(l) - 'a'] = false;
                l++;
            }

            visited[ch - 'a'] = true;

            if (r - l + 1 > max_len) {
                max_len = r - l + 1;
                start = l;
            }

            r++;
        }

        return s.substring(start, start + max_len);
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
