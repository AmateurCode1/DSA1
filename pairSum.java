import java.util.*; 

public class pairSum {
    public static int[] solve(int[] arr, int target){
        int[] ans = new int[2];
        for(int i=0; i < arr.length; i++){
            for(int j=0; j < arr.length; j++){
                if(arr[i] + arr[j] == target){
                    ans[0] = i;
                    ans[1] = j;
                }
            }
        }
        return ans;
    }

    public static void main(){
        int[] arr = {1,3,4,7,8};
        int[] ans = solve(arr,10);
        System.out.println(ans[0]);
        System.out.println(Arrays.toString(ans));
    }
}