package com.hard;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
	
	/*
	 * Longest Substring With At Most K Distinct Characters
	 * 
	 * Given a string s and an integer k.Find the length of the longest substring
	 * with at most k distinct characters.
	 */
	
	public static void main(String[] args) {
		System.out.println(kDistinctChar( "aababbcaacc", 2));//expected 6
		System.out.println(kDistinctChar( "abcddefg", 3));//expected 4
	}
	
	public static int kDistinctChar(String s, int k) {
        //your code goes here
        Map<Character, Integer> map = new HashMap<Character, Integer>();
        int l =0; 
        int r =0;
        int maxlen = 0;

        while (r < s.length()) {
            char c = s.charAt(r);
            map.put(c, map.getOrDefault(c,0)+1);

            if (map.size() > k) {
                c = s.charAt(l);
                map.put(c, map.get(c)-1);

                if(map.get(c) == 0) {
                    map.remove(c);
                }
                l++;
            }
            
            if(map.size() <= k)
                maxlen = Math.max(r-l+1, maxlen);
                
            r++;
        }

        return maxlen;
    }
}
