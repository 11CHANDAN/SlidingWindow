package com.medium;

public class LongestSubStringWithoutRepeatingChar_Optimal {

	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcddabac"));
		System.out.println(lengthOfLongestSubstring("aaabbbccc"));
		System.out.println(lengthOfLongestSubstring("aaaa"));
	}

	public static int lengthOfLongestSubstring(String s) {
		int l=0,r=0;
		int result = 0;
		int[] hash = new int[256];
		
		while(r < s.length()) {
			char c = s.charAt(r);
			
			while(hash[c] > 0) {
				hash[s.charAt(l)]--;
				l++;
			}
			result = Math.max(r-l+1, result);
			hash[c]++;
			r++;
		}
		
		return result;
	}

}