
import java.util.*;

class Longest_subArray_2_Unique_Values_2 {

    static int[] longest(int a[], int n) {
        int rs = Integer.MIN_VALUE;
        int l=0,r=0;
        int ans[]=new int[2];
        HashMap<Integer,Integer> hm=new HashMap<>();
        while(r<n)
        {
            hm.put(a[r],hm.getOrDefault(a[r],0)+1);
            while(l<r && hm.size()>2)
            {
                hm.put(a[l],hm.get(a[l])-1);
                if(hm.get(a[l])==0)
                {
                    hm.remove(a[l]);
                }
                l++;
            }
            if(hm.size()==2)
            {
                if(rs<(r-l+1))
                {
                    ans[0]=l;
                    ans[1]=r;
                    rs=r-l+1;
                }
            }
            r++;
        }
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.print("Enter array values: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int ans[]=longest(a,n);
        System.out.println("Longest_subArray_2_Unique_values_range_1 : " + ans[0]+" "+ans[1]);
    }
}
