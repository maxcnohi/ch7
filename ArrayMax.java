public class ArrayMax {
    public static int indexOfMax(int[] nums) {
        int index = 0;
        int mValue = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > mValue) {
                index = i;
                mValue = nums[i];
            }
        }
        return index;
    }
    
    public static void main(String[] args) {
        int[] numbers = {5, 12, 7, 20, 3, 15};
        int mIndex = indexOfMax(numbers);
        System.out.println("Index of max value: " + mIndex);
        System.out.println("Max value: " + numbers[mIndex]);
    }
}