import java.util.*;
class Solution {
    public static String trafficSignal(int timer) {
        if(timer==0){
            return "Green";
        } else if(timer==30){
            return "Orange";
        }else if(timer> 30&&timer <= 90){
            return "Red";
        }else {
            return "Invalid";
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("timer=");
        int timer=sc.nextInt();
        String result=trafficSignal(timer);
        System.out.print(result);
        sc.close();
    } 
}