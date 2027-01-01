public class Sample1 {
    public static void main(String[] args) {
        java.util.Scanner sc=new java.util.Scanner(System.in);
        int n=sc.nextInt();
        char m='a';
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print(m + "  ");
                m++;
            }
            System.out.println();
        }
        sc.close();
    }
    
}
