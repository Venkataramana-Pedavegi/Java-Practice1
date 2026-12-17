
import java.util.*;

class Minimum_size_subarray_sum_gte_to_target_1 {

    static int minLength(int a[], int n, int t) {
        int rs = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += a[j];
                if (sum >= t) {
                    rs=Math.min(rs , j - i+1);
                    break;
                }
            }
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
        sc.close();
    }
}
