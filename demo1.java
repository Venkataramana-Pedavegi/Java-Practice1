class computer{
    public void playMusic(){
        System.out.println("music is playing..");
    }
    public String giveMePen(int cost){
        if(cost >10)
            return "pen";
        else 
            return "nothing";
        

    }
}

public class demo1 {
    public static void main(String args[]){
         computer com=new computer();
         com.playMusic();
        String s= com.giveMePen(2);
        System.out.println(s);
    }
    
}
