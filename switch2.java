public class switch2 {
    public static void main(String[] args){
        String day="monday";
        switch(day){
            case "monday" -> System.out.println("7am");
            case "Sunday" , "saturday" -> System.out.println("9am");
            default -> System.out.println("6am");

        }
    }
    
}
