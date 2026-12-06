class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = max(piles);
        while (left < right) {
            int mid = (left + right ) / 2;
            long hours = 0;
            for (int pile : piles) {
                hours += (int) Math.ceil((double) pile / mid);
            }

            if (hours <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private int max(int[] array) {
        int max = 0;
        for (int n : array) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }
}
