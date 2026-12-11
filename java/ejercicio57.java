class Solution {
    public int maxArea(int[] height) {
        int izquierda = 0;
        int derecha = height.length - 1;
        int maximo = 0;

        while (izquierda < derecha) {
            int alto;
            if (height[izquierda] < height[derecha]) {
                alto = height[izquierda];
            } else {
                alto = height[derecha];
            }

            int area = alto * (derecha - izquierda);
            if (area > maximo) {
                maximo = area;
            }

            if (height[izquierda] < height[derecha]) {
                izquierda++;
            } else {
                derecha--;
            }
        }

        return maximo;
    }
}
