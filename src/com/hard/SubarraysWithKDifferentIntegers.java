package com.hard;

import java.util.HashMap;
import java.util.Map;

public class SubarraysWithKDifferentIntegers {

	/*
	 * Subarrays with K Different Integers
	 * 
	 * You are given an integer array nums and an integer k.
	 * 
	 * Return the number of good subarrays of nums.
	 * 
	 * 
	 * A good subarray is defined as a contiguous subarray of nums that contains
	 * exactly k distinct integers.
	 * 
	 * A subarray is a contiguous part of the array.
	 */
	public static void main(String[] args) {
		int[] nums = {1, 2, 1, 2, 3};
		System.out.println(subarraysWithKDistinct(nums, 2)); // Output: 7

		nums = new int[]{1, 2, 1, 3, 4};
		System.out.println(subarraysWithKDistinct(nums, 3)); // Output: 3

	}

	public static int subarraysWithKDistinct(int[] nums, int k) {
		/*
		 * Intution behind this problem
		 * 
		 * People aged ≤ 20” − “People aged ≤ 19” = “People aged exactly 20.
		 * 
		 * so we can subarrays which are exactly equals to k
		 */
		return countsubArrays(nums, k) - countsubArrays(nums, k-1);
	}

	public static int countsubArrays(int[] nums, int k) {
		Map<Integer, Integer> frequency = new HashMap<>();

		int l=0, r=0, count=0;

		while (r < nums.length) {
			frequency.put(nums[r],frequency.getOrDefault(nums[r], 0)+1);

			while(frequency.size() > k) {
				frequency.put(nums[l], frequency.get(nums[l])-1);


				if(frequency.get(nums[l]) == 0) {
					frequency.remove(nums[l]);
				}

				l++;
			}

			count = count + (r-l+1);
			r++;
		}

		return count;
	}

}
