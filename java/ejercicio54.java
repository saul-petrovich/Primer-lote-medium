class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }

        StringBuilder[] filas = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            filas[i] = new StringBuilder();
        }

        int fila = 0;
        int direccion = 1;

        for (int i = 0; i < s.length(); i++) {
            filas[fila].append(s.charAt(i));

            if (fila == 0) {
                direccion = 1;
            } else if (fila == numRows - 1) {
                direccion = -1;
            }

            fila = fila + direccion;
        }

        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            resultado.append(filas[i]);
        }

        return resultado.toString();
    }
}
