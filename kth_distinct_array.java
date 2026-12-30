import java.util.HashMap;

public class kth_distinct_array {
    public String kthDistinctString(String[] arr, int k){
        HashMap<String, Integer> map = new HashMap<>();
        
        for(String s: arr){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for(String s: arr){
            if(map.get(s) == 1){
                k--;
            }
            if(k == 0)   
                return s;
        }
        return "";
    }

    public void main(){
        String[] arr = {"d","b","c","b","c","a"};
        String ans = kthDistinctString(arr, 2);
        System.out.println(ans);
    }
}
