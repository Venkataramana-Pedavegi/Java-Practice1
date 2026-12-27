

import java.util.*;

class Minimum_size_subarray_sum_gte_to_target_2 {

    static int minLength(int a[], int n, int t) {
        int rs = Integer.MAX_VALUE;
        int l=0,r=0,sum=0;

        while(r<n)
        {
            sum+=a[r];
            while(l<r && sum-a[l]>=t)
            {
                sum-=a[l];
                l++;
            }
            if(sum>=t)
            {
                rs=Math.min(rs,r-l+1);
            }
            r++;
        }
        return rs;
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
        System.out.print("Enter target value: ");
        int t = sc.nextInt();
        System.out.println("Minimum_size_subarray_sum_gte_to_target : " + minLength(a, n, t));
    }
}
