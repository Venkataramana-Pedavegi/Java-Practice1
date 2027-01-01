public class Sample3 {
    
    public static void main(String[] args) {
        java.util.Scanner sc=new java.util.Scanner(System.in);
        int n=sc.nextInt();
        char m='a';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                //System.out.print(" " +i );
                System.out.print(m + " "  );
                m++;
            }
            System.out.println();
        }
        sc.close();
    }
}
