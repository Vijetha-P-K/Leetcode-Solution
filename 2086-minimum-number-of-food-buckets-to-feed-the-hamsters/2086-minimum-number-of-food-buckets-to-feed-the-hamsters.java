class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                boolean canRight = (i + 1 < n && hamsters.charAt(i + 1) == '.');
                boolean canLeft = (i - 1 >= 0 && hamsters.charAt(i - 1) == '.');

                if (!canRight && !canLeft) {
                    return -1;
                }

                if (canRight) {
                    buckets++;
                    // Bucket at i + 1 feeds hamster at i and potentially i + 2;
                    // skip i + 1 and advance past i + 2 so we don't add a duplicate bucket.
                    i += 2;
                } else {
                    buckets++;
                }
            }
        }

        return buckets;
    }
}