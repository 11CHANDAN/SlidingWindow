package com.medium;

public class MaximumPoints {
	
	/*
	 * Maximum Points You Can Obtain from Cards
	 * 
	 * Given N cards arranged in a row, each card has an associated score denoted by
	 * the cardScore array. Choose exactly k cards. In each step, a card can be
	 * chosen either from the beginning or the end of the row. The score is the sum
	 * of the scores of the chosen cards.
	 * 
	 * 
	 * Return the maximum score that can be obtained.
	 */

	public static void main(String[] args) {
		int[] cardScore = {1, 2, 3, 4, 5, 6};
		int k = 3;
		
		System.out.println(maxScore(cardScore, k));//expected 15
		
		cardScore = new int[] {5, 4, 1, 8, 7, 1, 3};
		k = 3;
		
		System.out.println(maxScore(cardScore, k));//expected 12
	}
	
	public static int maxScore(int[] cardScore, int k) {
        int maxsum = 0;
        int ls = 0;
        int rs = 0;

        for (int i=0; i<k; i++) {
          ls += cardScore[i];
        }

        maxsum = ls;
        int l = k-1;
        int r = cardScore.length - 1;
        int count = 0;
        while (count < k) {
          ls -= cardScore[l--];
          rs += cardScore[r--];

          maxsum = Math.max(maxsum , ls + rs);

          count ++;
        }

        return maxsum;
    }
	

}
