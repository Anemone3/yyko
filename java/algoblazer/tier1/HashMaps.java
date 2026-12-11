/*
    by: s_ariku
    @codewars ref: https://algoblazer.com/learn/category/hash-maps
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public String[] mostIndebted(String[] borrowers, String[] lenders, int[] amounts) {
        Map<String, Long> m = new HashMap<>();

        for (int i = 0; i < borrowers.length; i++) {
            long dinero = amounts[i];
            m.merge(borrowers[i], -dinero, Long::sum);
            m.merge(lenders[i], dinero, Long::sum);
        }

        List<String> result = new ArrayList<>();
        long minimum = Long.MAX_VALUE;

        for (Map.Entry<String, Long> entry : m.entrySet()) {
            long balance = entry.getValue();

            if (balance < minimum) {
                minimum = balance;
                result.clear();
            }

            if (balance == minimum) {
                result.add(entry.getKey());
            }
        }
        Collections.sort(result);

        return result.toArray(new String[0]);
    }

    public static int countEqualPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int n : nums) {
            int frequency = map.getOrDefault(n, 0);
            count += frequency;
            map.put(n, frequency + 1);
        }

        return count;
    }

    public int[] topKByFrequency(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int element = nums[i];
            map.merge(element, 1, Integer::sum);
        }

        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());

        entries.sort((a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return Integer.compare(b.getKey(), a.getKey());
            }

            return Integer.compare(b.getValue(), a.getValue());
        });

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = entries.get(i).getKey();
        }

        return result;
    }

    public int[][] anagramIndexGroups(String[] words) {
        Map<String, ArrayList<Integer>> map = new LinkedHashMap<>();

        for (int i = 0; i < words.length; i++) {
            String[] word = words[i].split("");
            Arrays.sort(word);
            String key = String.join("", word);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
        }

        return map.values().stream()
                .map(list -> list.stream()
                        .mapToInt(Integer::intValue)
                        .toArray())
                .toArray(int[][]::new);
    }
}