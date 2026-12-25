class Solution {
    public boolean carPooling(int[][] trips, int capacity) {

        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));

        int sum = 0;
        int[] curr = trips[0];

        for (int i = 0; i < trips.length; i++) {

            curr = trips[i];

            // Remove passengers whose trips have ended
            for (int j = 0; j < i; j++) {
                if (trips[j][2] <= curr[1] && trips[j][0] > 0) {
                    sum -= trips[j][0];
                    trips[j][0] = 0;
                }
            }

            // Add passengers from current trip
            sum += curr[0];

            if (sum > capacity) {
                return false;
            }
        }

        return true;
    }
}