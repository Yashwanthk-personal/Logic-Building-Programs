package CodingPrograms.ArrayPrograms;

import java.util.*;

// 7 + 2 = 9 target
public class TwoSum {

	public static void main(String[] args) {
		int[] arr = { 1, 20, 7, 2, 11, 15, 6 };
		int target = 26;

		HashSet<Integer> map = new HashSet<Integer>();

		for (int num : arr) {
			int complement = target - num;

			if (map.contains(complement)) {
				System.out.println("Pair: " + complement + ", " + num);
				return;
			}

			map.add(num);
		}
	}
}