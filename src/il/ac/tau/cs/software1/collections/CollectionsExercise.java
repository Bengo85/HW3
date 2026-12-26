package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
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
		// TODO: implement
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> stringKeyCounts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			if (dict == null) {
				continue;
			}

			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character key = entry.getKey();
				Set<String> values = entry.getValue();

				result.putIfAbsent(key, 0);

				if (values == null || values.isEmpty()) {
					continue;
				}

				Map<String, Integer> counts = stringKeyCounts.computeIfAbsent(key, k -> new HashMap<>());
				for (String str : values) {
					int newCount = counts.getOrDefault(str, 0) + 1;
					counts.put(str, newCount);
					if (newCount > result.get(key)) {
						result.put(key, newCount);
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
		List<Integer> copy = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				if ((a % p) == (b % p)) return 0;
				else return Double.compare(Math.cos(a%p), Math.cos(b%p));
			}
		};

		Collections.sort(copy, comparator);
		return copy;
	}
}
