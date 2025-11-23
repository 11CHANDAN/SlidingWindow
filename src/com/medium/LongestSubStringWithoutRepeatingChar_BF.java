package com.medium;

public class LongestSubStringWithoutRepeatingChar_BF {

	public static void main(String[] args) {
		System.out.println(longestNonRepeatingSubstring("abcddabac"));
		System.out.println(longestNonRepeatingSubstring("aaabbbccc"));
		System.out.println(longestNonRepeatingSubstring("aaaa"));
	}
	
	public static int longestNonRepeatingSubstring(String s) {
		int[] arr;
		int maxlen = 0;
		
		for(int i=0; i<s.length(); i++) {
			arr = new int[256];
			
			for(int j=i; j<s.length(); j++) {
				if (arr[s.charAt(j)] == 1) {
					maxlen = Math.max(maxlen, j-i);
					break;
				}
				arr[s.charAt(j)]++;
				
				if (j == s.length() - 1) {
		            maxlen = Math.max(maxlen, j - i + 1);
		        }

			}
		}
		return maxlen;
	}

}
