package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<Character, Integer>();
		// For each character: how many dictionaries mapped it to each string so far.
		Map<Character, Map<String, Integer>> counts = new HashMap<Character, Map<String, Integer>>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				// Register the key, even if it is mapped only to an empty set (value stays 0).
				if (!result.containsKey(c)) {
					result.put(c, 0);
					counts.put(c, new HashMap<String, Integer>());
				}

				Map<String, Integer> stringCounts = counts.get(c);
				for (String s : dict.get(c)) {
					int newCount = stringCounts.getOrDefault(s, 0) + 1;
					stringCounts.put(s, newCount);
					if (newCount > result.get(c)) {
						result.put(c, newCount);
					}
				}
			}
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<Integer>(lst);
		Collections.sort(result, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));
		return result;
	}
}
