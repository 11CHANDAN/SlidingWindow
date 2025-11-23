package com.medium;

public class LongestRepeatingCharacterReplacement {

	/*
	 * Given an integer k and a string s, any character in the string can be
	 * selected and changed to any other uppercase English character. This operation
	 * can be performed up to k times. After completing these steps, return the
	 * length of the longest substring that contains the same letter.
	 */
	public static void main(String[] args) {
		System.out.println(characterReplacement_bf("BAABAABBBAAA", 2)); // expected 6
		System.out.println(characterReplacement_better("BAABAABBBAAA", 2)); // expected 6
	}

	public int characterReplacement_optimal(String s, int k) {
		// your code goes here
		int maxlen = 0, l = 0, r = 0, maxfreq = 0;
		int[] hash = new int[26];

		while (r < s.length()) {
			hash[s.charAt(r) - 'A']++;
			maxfreq = Math.max(maxfreq, hash[s.charAt(r) - 'A']);

			if(((r - l + 1) - maxfreq) > k) {
				hash[s.charAt(l) - 'A']--;

				maxfreq = 0;
				for (int i = 0; i < 26; i++) {
					maxfreq = Math.max(maxfreq, hash[i]);
				}

				l++;
			}

			if(((r - l + 1) - maxfreq) <= k) {
				maxlen = Math.max(maxlen, r - l + 1);
			}

			r++;
		}

		return maxlen;
	}

	public static int characterReplacement_better(String s, int k) {
		// your code goes here
		int maxlen = 0, l = 0, r = 0, maxfreq = 0;
		int[] hash = new int[26];

		while (r < s.length()) {
			hash[s.charAt(r) - 'A']++;
			maxfreq = Math.max(maxfreq, hash[s.charAt(r) - 'A']);

			while (((r - l + 1) - maxfreq) > k) {
				hash[s.charAt(l) - 'A']--;

				maxfreq = 0;
				for (int i = 0; i < 26; i++) {
					maxfreq = Math.max(maxfreq, hash[i]);
				}

				l++;
			}

			maxlen = Math.max(maxlen, r - l + 1);
			r++;
		}

		return maxlen;
	}

	public static int characterReplacement_bf(String s, int k) {
		//your code goes here
		int maxlen = 0;
		for(int i=0; i<s.length(); i++) {
			int[] arr = new int[26];
			int maxFreq = 0;
			for(int j=i; j<s.length(); j++){
				arr[s.charAt(j) - 'A']++;
				maxFreq = Math.max(arr[s.charAt(j) - 'A'], maxFreq);
				int changes = (j-i+1) - maxFreq;

				if(changes > k) {
					break;
				}

				maxlen = Math.max(j-i+1, maxlen);
			}
		}
		return maxlen;
	}

}
