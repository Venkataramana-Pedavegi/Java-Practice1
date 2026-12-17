public class Switch4 {
    public static void main(String[] args) {
        int marks=40;
        switch (marks) {
            case 99 -> System.out.println("s grade");
            case 90 -> System.out.println(" A grade");
            case 87 -> System.out.println("B grade");
            default -> System.out.println("please enter valid number");
        }
    }
    
}
