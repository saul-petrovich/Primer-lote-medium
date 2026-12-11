class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maximo = 0;

        for (int i = 0; i < s.length(); i++) {
            boolean[] visto = new boolean[256];
            int j = i;

            while (j < s.length() && !visto[s.charAt(j)]) {
                visto[s.charAt(j)] = true;
                j++;
            }

            if (j - i > maximo) {
                maximo = j - i;
            }
        }

        return maximo;
    }
}
