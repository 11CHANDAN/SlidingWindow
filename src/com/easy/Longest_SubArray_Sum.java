package com.easy;

public class Longest_SubArray_Sum {
	
	/* Longest subarray length where sum is less than or equal to k */

	public static void main(String[] args) {
		int[] arr = {2,1,5,8,10};
		System.out.println(longestSubArrayLength(arr, 14));
	}
	
	public static int longestSubArrayLength(int[] arr , int k) {
		int n = arr.length;
		int l = 0, r = 0, sum = 0, maxlen = Integer.MIN_VALUE;
		
		while(r < n) {
			sum += arr[r];
			
			while(sum > k) {
				sum -= arr[l];
				l++;
			}
			
			if (sum == k) {
			    maxlen = Math.max(maxlen, r - l + 1);
			}
			
			r++;
		}
		
		return maxlen;
	}
}
