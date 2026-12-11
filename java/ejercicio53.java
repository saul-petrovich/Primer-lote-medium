class Solution {
    public String longestPalindrome(String s) {
        int inicioMejor = 0;
        int largoMejor = 1;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                int a = i;
                int b = j;

                while (a < b && s.charAt(a) == s.charAt(b)) {
                    a++;
                    b--;
                }

                boolean esPalindromo = a >= b;

                if (esPalindromo && j - i + 1 > largoMejor) {
                    inicioMejor = i;
                    largoMejor = j - i + 1;
                }
            }
        }

        return s.substring(inicioMejor, inicioMejor + largoMejor);
    }
}
