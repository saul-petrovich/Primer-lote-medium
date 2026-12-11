class Solution {
    public int reverse(int x) {
        int resultado = 0;

        while (x != 0) {
            int digito = x % 10;

            if (resultado > Integer.MAX_VALUE / 10
                    || (resultado == Integer.MAX_VALUE / 10 && digito > 7)) {
                return 0;
            }

            if (resultado < Integer.MIN_VALUE / 10
                    || (resultado == Integer.MIN_VALUE / 10 && digito < -8)) {
                return 0;
            }

            resultado = resultado * 10 + digito;
            x = x / 10;
        }

        return resultado;
    }
}
