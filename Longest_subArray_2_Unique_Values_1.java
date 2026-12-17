
import java.util.*;

class Longest_subArray_2_Unique_Values_1 {

    static int[] longest(int a[], int n) {
        int rs = Integer.MIN_VALUE;
        int ans[]=new int[2];
        for (int i = 0; i < n; i++) {
            HashMap<Integer,Integer> hm=new HashMap<>();
            for (int j = i; j < n; j++) {
                hm.put(a[j],hm.getOrDefault(a[j],0)+1);
                if (hm.size()>2) {
                    break;
                }
                if(hm.size()==2)
                {
                    if(rs<(j-i+1))
                    {
                        ans[0]=i;
                        ans[1]=j;
                        rs=j-i+1;
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Ssize of the array: ");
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

