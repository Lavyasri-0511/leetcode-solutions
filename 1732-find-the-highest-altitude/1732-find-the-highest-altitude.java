class Solution {
    public int largestAltitude(int[] gain) {

        int[] prefix = new int[gain.length];

        prefix[0] = gain[0];

        int maxAltitude = Math.max(0, prefix[0]);

        for (int i = 1; i < gain.length; i++) {

            prefix[i] = prefix[i - 1] + gain[i];

            maxAltitude = Math.max(maxAltitude, prefix[i]);
        }

        return maxAltitude;
    }
}