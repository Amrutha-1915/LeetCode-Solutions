class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        boolean flush = true;
        for (int i = 1; i < 5; i++) {
            if (suits[i] != suits[0]) {
                flush = false;
                break;
            }
        }
        if (flush) {
            return "Flush";
        }
        int[] count = new int[14];
        for (int i = 0; i < 5; i++) {
            count[ranks[i]]++;
        }
        boolean pair = false;
        for (int i = 1; i <= 13; i++) {
            if (count[i] >= 3) {
                return "Three of a Kind";
            }
            if (count[i] >= 2) {
                pair = true;
            }
        }
        if (pair) {
            return "Pair";
        }
        return "High Card";
        }
    }
