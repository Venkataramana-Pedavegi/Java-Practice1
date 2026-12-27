
import java.util.*;

class Shortest_Substring_K_Unique_1 {

    static int shortestSub(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> hm = new HashMap<>();
        int l = 0, r = 0;
        int ans = Integer.MAX_VALUE;
        while (r < n) {
            char ch = s.charAt(r);
            hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            while (hm.size() > k) {
                char ch1 = s.charAt(l);
                hm.put(ch1, hm.get(ch1) - 1);
                if (hm.get(ch1) == 0) {
                    hm.remove(ch1);
                }
                l++;
            }
            if (hm.size() == k) {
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

