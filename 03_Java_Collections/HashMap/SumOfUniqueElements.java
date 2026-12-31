import java.util.HashMap;

public class SumOfUniqueElements {
    public static void main(String[] args) {
        int[] nums = {1,2,3,2}; 
       int ans =  sumOfUnique(nums);
       System.out.println(ans);
    }
    
 static int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> map =  new HashMap<>();
        for(int i  =0; i < nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i]) + 1);
            }else{
                map.put(nums[i],1);
            }
        }
        System.out.println(map);
        int sum  = 0;
        for(int key: map.keySet()){
            if(map.get(key) == 1){
                sum = sum + key;
            }
        }
        return sum;
    }

}
