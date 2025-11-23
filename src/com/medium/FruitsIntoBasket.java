package com.medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FruitsIntoBasket {

	/*
	 * There is only one row of fruit trees on the farm, oriented left to right. An
	 * integer array called fruits represents the trees, where fruits[i] denotes the
	 * kind of fruit produced by the ith tree.
	 * 
	 * 
	 * 
	 * The goal is to gather as much fruit as possible, adhering to the owner's
	 * stringent rules:
	 * 
	 * 
	 * 
	 * 1) There are two baskets available, and each basket can only contain one kind
	 * of fruit. The quantity of fruit each basket can contain is unlimited.
	 * 
	 * 2) Start at any tree, but as you proceed to the right, select exactly one
	 * fruit from each tree, including the starting tree. One of the baskets must
	 * hold the harvested fruits.
	 * 
	 * 3) Once reaching a tree with fruit that cannot fit into any basket, stop.
	 * 
	 * 
	 * 
	 * Return the maximum number of fruits that can be picked.
	 */

	public static void main(String[] args) {
		int[] fruits = {1, 2, 3, 2, 2};

		System.out.println(totalFruits_bf(fruits));
		System.out.println(totalFruits_better(fruits));
		System.out.println(totalFruits_optimal(fruits));
	}

	public static int totalFruits_optimal(int[] fruits) {
		//your code goes here
		int maxFruitSize = 0;
		int l=0, r=0, n=fruits.length;
		Map<Integer, Integer> map = new HashMap<>();

		while(r < n) {
			map.put(fruits[r], map.getOrDefault(fruits[r],0)+1);

			if(map.size() > 2) {
				map.put(fruits[l], map.get(fruits[l])-1);
				if(map.get(fruits[l]) == 0) {
					map.remove(fruits[l]);
				}
				l++;
			}

			if(map.size() <= 2) {
				maxFruitSize = Math.max(maxFruitSize, r-l+1);
			}

			r++;
		}

		return maxFruitSize;
	}

	public static int totalFruits_better(int[] fruits) {
		int maxFruitSize = 0;
		int l=0, r=0, n=fruits.length;
		Map<Integer, Integer> map = new HashMap<>();

		while(r < n) {
			map.put(fruits[r], map.getOrDefault(fruits[r],0)+1);

			while(map.size() > 2) {
				map.put(fruits[l], map.get(fruits[l])-1);
				if(map.get(fruits[l]) == 0) {
					map.remove(fruits[l]);
				}
				l++;
			}

			maxFruitSize = Math.max(maxFruitSize, r-l+1);

			r++;
		}

		return maxFruitSize;
	}

	public static int totalFruits_bf(int[] fruits) {
		//your code goes here
		int maxFruitSize = 0;

		for(int i=0; i<fruits.length; i++) {
			int count = 0; 
			List<Integer> arr = new ArrayList<Integer>();

			for(int j=i; j<fruits.length; j++) {
				if(!arr.contains(fruits[j])){
					count++;
				}

				if(count > 2) {
					break;
				}
				arr.add(fruits[j]);
			}

			maxFruitSize = Math.max(maxFruitSize, arr.size());
		}

		return maxFruitSize;
	}

}
