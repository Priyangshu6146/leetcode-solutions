import java.util.*;
class Solution {
    public static int singleNonDuplicate(int[] nums) {
        int size=nums.length;
        for(int i=0;i<size-1;i+=2){
            if(nums[i]!=nums[i+1]){
                return nums[i];
        }
    }
        return nums[size-1];
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int size=sc.nextInt();
        int nums[]=new int[size];
        for(int i=0;i<size;i++){
            nums[i]=sc.nextInt();
        }
        int result=singleNonDuplicate(nums);
        System.out.print(result);
        sc.close();
    }
}