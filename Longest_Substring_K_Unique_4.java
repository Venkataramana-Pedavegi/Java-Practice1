//return longest substring
import java.util.*;

class Longest_Substring_K_Unique_4 {

    static String longestSub(String s, int k) {
        int n = s.length();
        HashMap<Character, Integer> hm = new HashMap<>();
        int l = 0, r = 0;
        int ans = -1;
        String res="";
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
                if((r-l+1)>ans)
                {
                    ans=r-l+1;
                    res=s.substring(l,r+1);
                }
            }
            r++;
        }
        return res;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.next();
        System.out.print("Enter K value: ");
        int k = sc.nextInt();
        System.out.println("Longest_Substring_K_Unique : " + longestSub(s, k));
    }
}
