import java.util.ArrayList;
import java.util.List;
public class ArrayPermutation {
    public static void permutation(int[] nums,List<Integer> ds, boolean[] isValid,List<List<Integer>> list){
        if(ds.size() == nums.length){
            List<Integer> ans = new ArrayList<>();
            for(int i = 0; i<ds.size(); i++){
                ans.add(ds.get(i));
            }
            list.add(ans);
            return;
        }
        for(int i = 0; i<nums.length; i++){
            if(isValid[i] == false){
                int x = nums[i];
                isValid[i] = true;
                ds.add(x);
                permutation(nums, ds, isValid, list);
                isValid[i] = false;
                ds.remove(ds.size()-1);
            }
            
        }
    }
    public static void main(String[] args) {
        int[] num = {1,2,3};
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        boolean[] isValid = new boolean[num.length];
        permutation(num, ds, isValid, list);
        System.out.println(list);
    }
}









































