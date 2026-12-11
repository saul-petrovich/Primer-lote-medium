class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        int signo = 1;
        if (i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            if (s.charAt(i) == '-') {
                signo = -1;
            }
            i++;
        }

        int resultado = 0;
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digito = s.charAt(i) - '0';

            if (resultado > Integer.MAX_VALUE / 10
                    || (resultado == Integer.MAX_VALUE / 10 && digito > 7)) {
                if (signo == 1) {
                    return Integer.MAX_VALUE;
                } else {
                    return Integer.MIN_VALUE;
                }
            }

            resultado = resultado * 10 + digito;
            i++;
        }

        return signo * resultado;
    }
}
