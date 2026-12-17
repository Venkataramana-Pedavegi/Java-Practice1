public class isSubArray {
    Boolean isSubArray(int a[], int n,int target){
        int l=0;
        int r=0;
        int sum=0;
        while(r<n){
           sum = sum + a[r];

            while (sum > target && l <= r) {
                sum = sum - a[l];
                l++;
            }

            if (sum == target) {
                return true;
            }

            r++;
        }
        return false;
    }
    public static void main(String[] args) {
        isSubArray obj = new isSubArray();
        int a[] = {1,2,3,7,5};
        int target = 12;
        boolean result =obj.isSubArray(a,a.length,target);
        System.out.println(result);
    }
    
}

