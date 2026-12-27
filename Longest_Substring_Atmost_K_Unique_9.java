
import java.util.*;

class Longest_Substring_Atmost_K_Unique_9 {

    static int longestSub(String s, int k) {
        int n = s.length();
        int ans = 0;
        for(int i=0;i<n;i++)
        {
            HashSet<Character> hs = new HashSet<>();
            for(int j=i;j<n;j++)
            {
                char ch=s.charAt(j);
                hs.add(ch);
                if(hs.size() > k)
                {
                    break;
                }
                ans++;
            }
        }
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.next();
        System.out.print("Enter K value: ");
        int k = sc.nextInt();
        System.out.println("Longest_Substring_Atmost_K_Unique : " + longestSub(s, k));
    }
}

