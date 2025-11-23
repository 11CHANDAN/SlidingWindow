package com.medium;

public class MaxConsecutiveOnesIII {

	/*
	 * Given a binary array nums and an integer k, flip at most k 0's.
	 * 
	 * Return the maximum number of consecutive 1's after performing the flipping
	 * operation.
	 */
	public static void main(String[] args) {
		int[] nums = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};

		System.out.println(longestOnes_bf(nums, 3)); // expected = 10
		System.out.println(longestOnes_better(nums, 3)); // expected = 10
		System.out.println(longestOnes_Optimal(nums, 3)); // expected = 10
	}
	
	public static int longestOnes_Optimal(int[] nums, int k) {
        int maxlen = 0 , l =0, r = 0 , n = nums.length , zeros = 0;

       while(r<n) {
           if(nums[r] == 0) {
               zeros++;
           }

           if(zeros > k) {
               if(nums[l] == 0) {
                   zeros--;
               }
               l++;
           }

           if(zeros <= k) {
               maxlen = Math.max(maxlen, r-l+1);
           }
           r++;
       }
       
       return maxlen; 
   }


	public static int longestOnes_better(int[] nums, int k) {
		//your code goes here
		int maxlen = 0 , l =0, r = 0 , n = nums.length , zeros = 0;

		while(r<n) {
			if(nums[r] == 0) {
				zeros++;
			}

			while(zeros > k) {
				if(nums[l] == 0) zeros--;
				l++;
			}

			maxlen = Math.max(maxlen, r-l+1);
			r++;
		}

		return maxlen; 
	}

	public static int longestOnes_bf(int[] nums, int k) {
		//your code goes here
		int maxlen = 0;

		for(int i=0; i<nums.length; i++) {
			int zeros = 0;
			for(int j = i; j<nums.length; j++) {
				if(nums[j] == 0) {
					zeros++;
				}

				if(zeros > k) {
					break;
				}

				maxlen = Math.max(maxlen, j-i+1);
			}
		}

		return maxlen;
	}

}
