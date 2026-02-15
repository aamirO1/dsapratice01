package dsa.array;
// Example 1:
//Input: nums = [2,7,11,15], target = 9
//Output: [0,1]
//Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
public class question3 {
    public int[] twoSum(int[] nums, int target){
        int[] ans = new int[2];
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                    return ans;
                }

            }
        }
        return ans;
    }
    public static void main(String[] args) {
        question3 obj = new question3();
        int[] arr = {2,7,11,15};
        int[] result = obj.twoSum(arr, 9);

        System.out.println(result[0] + " " + result[1]);
    }
}
