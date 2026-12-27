
import java.util.*;

class Shortest_Substring_K_Unique_6 {

    static String shortestSub(String s, int k) {
        int n = s.length();
        int ans = Integer.MAX_VALUE;
        String res="";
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
                if(hs.size()==k)
                {
                    if((j-i+1)<ans)
                    {
                        ans=j-i+1;
                        res=s.substring(i,j+1);
                    }
                }
            }
        }
        return res;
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

