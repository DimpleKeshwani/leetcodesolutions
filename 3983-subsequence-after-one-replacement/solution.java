class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        

        int[] prefix = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            prefix[i] = j;
            if (j < m) {
                j++;
            }
        }

        if (prefix[n - 1] < m) {
            return true;
        }
        int[] suffix = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            suffix[i] = j;
            if (j >= 0) {
                j--;
            }
        }
        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : prefix[i - 1];
            int rightStart = (i == n - 1) ? m : suffix[i + 1];
            
            if (leftEnd < m && rightStart >= 0 && rightStart - leftEnd > 1) {
                return true;
            }
        }
        
        return false;
    }
}
