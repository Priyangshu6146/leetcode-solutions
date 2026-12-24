import java.util.*;
class Solution {
    public static int numberOfSteps(int num) {
        int count=0;
        while(num>0){
            if(num%2==0){
               num/=2; 
               count++;
            }else {
             num--;
             count++;
          }
        }
     return count ;
      }

public static void main (String []args){
System.out.print("num=");
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int n= numberOfSteps(num);
System.out.print(n);
 sc.close();
    }
    }
