import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> resultado = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                int izquierda = i + 1;
                int derecha = nums.length - 1;

                while (izquierda < derecha) {
                    int suma = nums[i] + nums[izquierda] + nums[derecha];

                    if (suma == 0) {
                        resultado.add(Arrays.asList(nums[i], nums[izquierda], nums[derecha]));
                        izquierda++;
                        derecha--;

                        while (izquierda < derecha && nums[izquierda] == nums[izquierda - 1]) {
                            izquierda++;
                        }
                        while (izquierda < derecha && nums[derecha] == nums[derecha + 1]) {
                            derecha--;
                        }
                    } else if (suma < 0) {
                        izquierda++;
                    } else {
                        derecha--;
                    }
                }
            }
        }

        return resultado;
    }
}
