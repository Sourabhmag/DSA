package arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


/**
 * @author smagdum
 * Problem - https://leetcode.com/problems/unique-number-of-occurrences/
 * Input: arr = [1,2,2,1,1,3]
 * Output: true
 * Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
 */
public class UniqueNumberOfOccurrences {
	public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int val : arr){
            map.put(val,map.getOrDefault(val, 0)+ 1);
        }

        for(int val : map.values()){
            if(!set.add(val)){
                return false;
            }
        }
        return true;
    }
}
