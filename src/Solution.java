import java.util.HashMap;
import java.util.Map;

public class Solution {

    // https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
    public int[] twoSum2(int[] numbers, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            Integer currentNumber = numbers[i];
            Integer requiredNumber = target - currentNumber;
            if (numMap.containsKey(requiredNumber)) {
                int firstIndex = numMap.get(requiredNumber) + 1;
                int secondIndex = i+1;
                return new int []{firstIndex, secondIndex};
            }
            numMap.put(currentNumber, i);
        }
        return null;
    }

    public int[] twoSum2_2(int[] numbers, int target) {
        int front = 0;
        int next = numbers.length - 1;
        while (front < next) {
            int sum = numbers[front] + numbers[next];
            if (sum == target) {
                return new int[]{front+1, next+1};
            }
            if (sum < target) front++;
            if (sum > target) next--;
        }
        return null;
    }
}
