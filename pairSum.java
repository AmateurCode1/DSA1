import java.util.HashSet; 

public class pairSum {
    public static int[] solve(int[] arr, int target){
        HashSet<Integer> map = new HashSet<>();
        int[] ans = new int[2];
        for(int num : arr){
            
            int complimentary = target - num;
            if(map.contains(complimentary)){
                ans[0] = num;
                ans[1] = complimentary;
                return ans;
            }
            map.add(num);

        }
        return ans;
    }

    public static void main(){
        int[] arr = {1,3,4,7,8};
        int[] ans = solve(arr,10);
        System.out.println(Arrays.toString(ans));
    }
}