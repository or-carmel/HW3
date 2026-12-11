package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> stringCounts = counts.get(c);
				for (String s : dict.get(c)) {
					stringCounts.put(s, stringCounts.getOrDefault(s, 0) + 1);
				}
			}
		}

		for (Character c : counts.keySet()) {
			int max = 0;
			for (Integer count : counts.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			result.put(c, max);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);

		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				double cosA = Math.cos(a % p);
				double cosB = Math.cos(b % p);
				return Double.compare(cosA, cosB);
			}
		};

		Collections.sort(result, comparator);
		return result;
	}
}
