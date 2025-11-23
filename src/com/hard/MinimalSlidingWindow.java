package com.hard;

import java.util.*;

public class MinimalSlidingWindow {

	public static void main(String[] args) {
		String s = "ABsd" , t = "ABsdEh";
		System.out.println(minWindow(s, t));

		s = "ADOBECODEBANC" ;
		t = "ABC";
		System.out.println(minWindow(s, t));

		s = "AAABBC";
		t = "AABC";
		System.out.println(minWindow(s, t));
	}

	public static String minWindow(String s, String t) {
		//your code goes here
		int l=0, r=0;
		int minLen = Integer.MAX_VALUE;
		int start =0, count =0;
		Map<Character, Integer> map = new HashMap<>();

		for(int i=0; i<t.length(); i++) {
			map.put(t.charAt(i), map.getOrDefault(t.charAt(i),0)+1);
		}

		while (r < s.length()) {
			if (map.containsKey(s.charAt(r))) {
			    map.put(s.charAt(r), map.get(s.charAt(r)) - 1);
			    if (map.get(s.charAt(r)) >= 0) count++;
			}


			while(count == t.length()) {
				if (r - l + 1 < minLen) {
					minLen = r - l + 1;
					start = l;
				}


				if(map.containsKey(s.charAt(l))) {
					map.put(s.charAt(l), map.get(s.charAt(l))+1);
					if(map.get(s.charAt(l)) > 0)
						count--;
				}

				l++;
			}
			r++;
		}

		if(minLen == Integer.MAX_VALUE) {
			return "";
		}

		return s.substring(start, start + minLen);
	}

}
