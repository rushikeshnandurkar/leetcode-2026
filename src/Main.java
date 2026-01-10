public class Main {

    static void main() {
        System.out.println("Hello World");
        Solution solution = new Solution();

//        https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
        int[] numbers = new int[] {5,25,75};
        System.out.println(solution.twoSum2_2(numbers, 100)[0]);
        System.out.println(solution.twoSum2_2(numbers, 100)[1]);

//        https://leetcode.com/problems/longest-substring-without-repeating-characters/
        System.out.println("https://leetcode.com/problems/longest-substring-without-repeating-characters/");
        System.out.println(solution.lengthOfLongestSubstring("abcabcbb"));
        System.out.println(solution.lengthOfLongestSubstring("bbbbb"));
        System.out.println(solution.lengthOfLongestSubstring("pwwkew"));
        System.out.println(solution.lengthOfLongestSubstring("abba"));
        System.out.println(solution.lengthOfLongestSubstring("dvdf"));
    }
}