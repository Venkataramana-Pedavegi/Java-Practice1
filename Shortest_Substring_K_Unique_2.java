
import java.util.*;

class Shortest_Substring_K_Unique_2 {

    static int shortestSub(String s, int k) {
        int n = s.length();
        int hm[]=new int[26];
        int size=0;
        int l = 0, r = 0;
        int ans = Integer.MAX_VALUE;
        while (r < n) {
            char ch = s.charAt(r);
            if(hm[ch-'a']==0)
            {
                size++;
            }
            hm[ch-'a']++;
            while (size > k) {
                char ch1 = s.charAt(l);
                if(hm[ch1-'a']==1)
                {
                    size--;
                }
                hm[ch1-'a']--;
                l++;
            }
            if (size == k) {
                ans = Math.min(ans, r - l + 1);
            }
            r++;
        }
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.next();
        System.out.print("Enter K value: ");
        int k = sc.nextInt();
        System.out.println("Shortest_Substring_K_Unique : " + shortestSub(s, k));
    }
}
