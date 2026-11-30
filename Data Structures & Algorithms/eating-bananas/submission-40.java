class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int largest = piles[piles.length - 1];
        int len = piles.length;

        if (len == h) {
            return (int) largest;
        }

        double div = (double) h / (double) len;
        int upperK = (int) Math.ceil((double) largest / div);
        int lowerK = 1;

        int working = upperK;

        while (lowerK <= upperK) {
            int mid = lowerK + ((upperK - lowerK) / 2);
            System.out.println("Lower: " + lowerK + " Mid: " + mid +" upper: " + upperK );
            if (check(piles, h, mid)) {
                working = mid;
                upperK = mid - 1;
            } else {
                lowerK = mid + 1;
            }
        }

        return working;
    }

    boolean check(int[] piles, int h, int k) {
        int time = 0;
        for (int height : piles) {
            time += Math.ceil((double) height / (double) k);
        }

        return time <= h;
    }
}
