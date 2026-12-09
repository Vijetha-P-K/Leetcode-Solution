class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // ASCII covers uppercase/lowercase English letters and digits easily
        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }

        for (int start = 0; start <= n - m; start++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(start + j);
                if (subChar != sChar && !canMap[subChar][sChar]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}