class Solution {
    public int[] constructRectangle(int area) {
        int w = (int) Math.floor(Math.sqrt(area));
        while (w > 0) {
            if (area % w == 0) {
                int L = area / w;
                int W = w;
                return new int[]{L, W};
            }
            w--;
        }
        return new int[]{area, 1};
    }
}