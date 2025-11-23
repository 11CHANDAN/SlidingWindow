package com.medium;

import java.util.HashMap;
import java.util.Map;

public class CountNumberofNiceSubarrays {
	
	/*
	 * Count number of Nice subarrays
	 * 
	 * Given an array nums and an integer k. An array is called nice if and only if
	 * it contains k odd numbers. Find the number of nice subarrays in the given
	 * array nums.
	 * 
	 * A subarray is continuous part of the array.
	 * 
	 * Input : nums = [1, 1, 2, 1, 1] , k = 3
	 * 
	 * Output : 2
	 * 
	 * Explanation : The subarrays with three odd numbers are
	 * 
	 * [1, 1, 2, 1]
	 * 
	 * [1, 2, 1, 1]
	 */

	public static void main(String[] args) {
		int[] nums = {1, 1, 2, 1, 1};
		int k = 3;
		System.out.println(numberOfOddSubarrays(nums, k));
	}
	
	public static int numberOfOddSubarrays(int[] nums, int k) {
	    // your code goes here

	    Map<Integer, Integer> map = new HashMap<>();
	    map.put(0,1);
	    int prefixSum = 0, currentsum = 0;
	    int totalSubArr = 0;
	    
	    for(int i=0; i<nums.length; i++) {
	        currentsum += nums[i] % 2;

	        prefixSum = currentsum - k;

	        totalSubArr += map.getOrDefault(prefixSum,0);

	        map.put(currentsum , map.getOrDefault(currentsum,0)+1);
	    }

	    return totalSubArr;
	  }

}
