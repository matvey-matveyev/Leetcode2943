class Solution {

    private int getMaxGap(int[] bars) {
        if (bars.length == 0) {
            return 0;
        }
        if (bars.length == 1) {
            return 1;
        }

        java.util.Arrays.sort(bars);
        int max = 1, maxCandidate = 1;
        for (int i = 1; i < bars.length; i++) {
            if (bars[i] == bars[i - 1] + 1) {
                maxCandidate++;
            } else {
                if (maxCandidate > max) {
                    max = maxCandidate;
                }
                maxCandidate = 1;
            }
        }
        if (maxCandidate > max) {
            max = maxCandidate;
        }
        return max;
    }

    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        int maxXGap = getMaxGap(hBars);
        int maxYGap = getMaxGap(vBars);
        int maxGap = Math.min(maxXGap, maxYGap) + 1;
        return maxGap * maxGap;
    }
}