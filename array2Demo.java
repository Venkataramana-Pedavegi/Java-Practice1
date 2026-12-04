public class array2Demo {
    public static void main(String a[]){
        int ar[][]=new int[3][4];
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
            ar[i][j]=(int)(Math.random()*10);
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print(ar[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}
