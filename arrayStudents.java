class students{
    int rollNo;
    String name;
    int marks;
}


public class arrayStudents {
    public static void main(String a[]){
        students s1=new students();
        s1.rollNo=101;
        s1.name="chinni";
        s1.marks=88;

        students s2=new students();
        s2.rollNo=104;
        s2.name="satya";
        s2.marks=78;

        students s3=new students();
        s3.rollNo=101;
        s3.name="pavani";
        s3.marks=98;

        students s[] = new students[3]; 
        s[0]=s1;
        s[1]=s2;
        s[2]=s3;
        for(int i=0;i<s.length;i++){
            System.out.println(s[i].name+ " : " +s[i].marks+ " ");
           // System.out.println(s2.name+ " : " +s2.marks+ " ");
            //System.out.println(s3.name+ " : " +s3.marks+ " ");

        }


    }
    
}
