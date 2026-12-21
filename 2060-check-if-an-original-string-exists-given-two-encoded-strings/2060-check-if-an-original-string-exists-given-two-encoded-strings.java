class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        // Offset diff by 1000 so array indices are non-negative
        Boolean[][][] memo = new Boolean[m + 1][n + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        int offset = diff + 1000;
        if (offset < 0 || offset >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        // 1. Consume a number from s1 (adds to diff)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            int k = i;
            while (k < m && Character.isDigit(s1.charAt(k))) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // 2. Consume a number from s2 (subtracts from diff)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            int k = j;
            while (k < n && Character.isDigit(s2.charAt(k))) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
                k++;
            }
        }
        // 3. Both are letters (or one side ended while the other still has a letter)
        else {
            if (diff == 0) {
                if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
                }
            } else if (diff > 0) {
                // s1 has extra wildcard chars; consume one letter from s2
                if (j < n) {
                    ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
                }
            } else {
                // s2 has extra wildcard chars; consume one letter from s1
                if (i < m) {
                    ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            }
        }

        memo[i][j][offset] = ans;
        return ans;
    }
}