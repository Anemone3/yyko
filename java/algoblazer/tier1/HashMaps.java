/*
    by: s_ariku
    @codewars ref: https://algoblazer.com/learn/category/hash-maps
*/

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class HashMaps {

    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> sets = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (!sets.add(nums[i])) {
                return true;
            }
            ;
        }
        return false;
    }

    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int element = nums[i];
            if (map.containsKey(element)) {
                return new int[] { map.get(element), i };
            }
            int rest = target - element;
            map.put(rest, i);
        }
        return new int[] {};
    }

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.compare(c1, c2) == 0;
    }
}