
import java.util.*;

class Longest_subArray_2_Unique_1 {

    static int longest(int a[], int n) {
        int rs = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            HashMap<Integer,Integer> hm=new HashMap<>();
            for (int j = i; j < n; j++) {
                hm.put(a[j],hm.getOrDefault(a[j],0)+1);
                if (hm.size()>2) {
                    break;
                }
                if(hm.size()==2)
                {
                    rs=Math.max(rs,j-i+1);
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
        System.out.println("Longest_subArray_2_Unique_1 : " + longest(a,n));
    }
}
