import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=0;
        for(int i=0;i<arr.length;i++){
            int freq=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    freq++;
                }
            }
            if(freq==1){
                count++;
             if(count==k){
                return arr[i];
             }
            }
        }
        return "";

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        String[] arr=new String[size];
        for(int i =0;i<size;i++){
            arr[i]=sc.next();
        }
        int k=sc.nextInt();
        Solution obj=new Solution();
        String result=obj.kthDistinct(arr,k);
        System.out.print(result);
        sc.close();
    }
}