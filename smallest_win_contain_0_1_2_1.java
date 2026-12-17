
import java.util.*;

class smallest_win_contain_0_1_2_1 {

    static int smallest(String s) {
        int n = s.length();
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            HashSet<Character> hs = new HashSet<>();
            for(int j=i;j<n;j++)
            {
                char ch=s.charAt(j);
                hs.add(ch);
                if(hs.size()==3)
                {
                    ans=Math.min(ans,j-i+1);
                    break;
                }
            }
        }
        return ans == Integer.MAX_VALUE?-1:ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String: ");
        String s = sc.next();
        System.out.println("smallest_Substring_3_Unique : " + smallest(s));
    }
}
