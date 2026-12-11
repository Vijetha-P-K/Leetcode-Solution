#include <string>
#include <vector>

using namespace std;

class Solution {
public:
    bool canMakeSubsequence(string s, string t) {
        int m = static_cast<int>(s.size());
        int n = static_cast<int>(t.size());
        if (m > n) return false;

        // pref[k]: earliest index in t such that s[0..k-1] is a subsequence of t[0..pref[k]]
        // -1 means impossible
        vector<int> pref(m + 1, -1);
        pref[0] = -1;
        int ti = 0;
        for (int i = 0; i < m; ++i) {
            while (ti < n && t[ti] != s[i]) {
                ++ti;
            }
            if (ti == n) break;
            pref[i + 1] = ti;
            ++ti;
        }

        // Already a subsequence without any replacement
        if (pref[m] != -1) return true;

        // suff[k]: latest index in t such that s[k..m-1] is a subsequence of t[suff[k]..n-1]
        // n means impossible
        vector<int> suff(m + 1, n);
        suff[m] = n;
        int tj = n - 1;
        for (int i = m - 1; i >= 0; --i) {
            while (tj >= 0 && t[tj] != s[i]) {
                --tj;
            }
            if (tj < 0) break;
            suff[i] = tj;
            --tj;
        }

        // Try replacing character at index i (0 <= i < m)
        for (int i = 0; i < m; ++i) {
            int leftEnd = pref[i];     // last matched index of s[0..i-1], or -1 if i == 0
            int rightStart = suff[i + 1]; // first matched index of s[i+1..m-1], or n if i == m - 1

            if (leftEnd != -1 || i == 0) {
                if (rightStart != n || i == m - 1) {
                    // Need at least one index in t strictly between leftEnd and rightStart
                    if (rightStart - leftEnd >= 2) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
};