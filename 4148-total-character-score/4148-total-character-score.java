import java.util.*;
class Solution {
    public static int calculateScore(String word, String chars, int[] limits) {
        int num=0;
        for(int i=0;i<chars.length();i++){
            int count=0;
            for(int j=0;j<word.length();j++){
                if(chars.charAt(i)==word.charAt(j)&&count<limits[i]){
                    count++;
                    num++;
                }
            }
        }
        return num;
    }
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Word=");
        String word=sc.next();
        System.out.print("chars");
        String chars=sc.next();
        System.out.print("limits=");
        int []limits=new int[chars.length()];
        for(int i=0;i<=chars.length();i++){
            limits[i]=sc.nextInt();
        }
        int result=calculateScore(word,chars,limits);
        System.out.print(result);
        sc.close();
    }
}