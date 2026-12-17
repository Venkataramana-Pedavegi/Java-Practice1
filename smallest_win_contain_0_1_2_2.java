
import java.util.*;

class smallest_win_contain_0_1_2_2 {

    static int smallest(String s) {
        int n = s.length();
        int ans = Integer.MAX_VALUE;
        HashMap<Character,Integer> hm=new HashMap<>();
        int l=0,r=0;
        while(r<n)
        {
            while(r<n && hm.size()<3)
            {
                char ch=s.charAt(r);
                hm.put(ch,hm.getOrDefault(ch,0)+1);
                r++;
            }
            char ch=s.charAt(l);
            while(l<r && hm.get(ch)>1)
            {
                hm.put(ch,hm.get(ch)-1);
                l++;
                ch=s.charAt(l);
            }
            if(hm.size()==3)
            {
                //System.out.println(r+" "+l);
                ans=Math.min(ans,r-l);
                hm.remove(ch);
            }
            l++;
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
