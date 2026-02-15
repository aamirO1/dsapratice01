public class day1 {

    public int largestElement(int[] nums) {
        int largest = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largest) {
                largest = nums[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        day1 obj = new day1();   // ✅ corrected
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int result = obj.largestElement(arr);
        System.out.println(result);
    }
}
