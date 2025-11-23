package com.medium;

public class NumberOfSubstrings {
	
	/*
	 * Number of Substrings Containing All Three Characters
	 * 
	 * Given a string s , consisting only of characters 'a' , 'b' , 'c'.Find the
	 * number of substrings that contain at least one occurrence of all these
	 * characters 'a' , 'b' , 'c'. Examples:
	 * 
	 * Input : s = "abcba"
	 * 
	 * Output : 5
	 * 
	 * Explanation : The substrings containing at least one occurrence of the
	 * characters 'a' , 'b' , 'c' are "abc" , "abcb" , "abcba" , "bcba" , "cba".
	 */
	public static void main(String[] args) {
		System.out.println(numberOfSubstrings("abcba"));
		System.out.println(numberOfSubstrings("ccabcc"));
	}
	
	public static int numberOfSubstrings(String s) {
        //your code goes here
        int[] lastOccurrence = {-1,-1,-1};

        int r=0, cnt=0;

        while (r < s.length()) {
            lastOccurrence[s.charAt(r) - 'a'] = r;

            if(lastOccurrence[0] != -1
                    && lastOccurrence[1] != -1
                    && lastOccurrence[2] != -1) {
                int min = Math.min(Math.min(lastOccurrence[0] , lastOccurrence[1]), lastOccurrence[2]);

                cnt += min + 1;
            }

            r++;
        }
        return cnt;
    }

}
