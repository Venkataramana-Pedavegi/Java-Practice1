public class stringbuffer1 {
    public static void main(String args[]){
        StringBuffer sb =new StringBuffer("chinni");
        System.out.println(sb.capacity());
        sb.append("chin");
        System.out.println(sb);
        sb.charAt(2);
        System.out.println(sb.charAt(2));
        System.out.println(sb.isEmpty());
        System.out.println(sb.hashCode());
        System.out.println(sb.toString());
        System.out.println(sb.substring(2));
        System.out.println(sb.deleteCharAt(4));
        System.out.println(sb.insert(4,sb));
        //sb.notifyAll();
    }
    
}
