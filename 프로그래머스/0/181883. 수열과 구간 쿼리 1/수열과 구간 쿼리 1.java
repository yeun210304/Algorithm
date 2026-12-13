import java.util.Arrays;
import java.util.stream.IntStream;

class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int[] answer = {};
//         IntStream.range(0, arr.length)
//             .forEach(i -> {
//                 Arrays.stream(queries)
                    
//             });
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < queries.length; j++) {
                if (queries[j][0] <= i && i <= queries[j][1]) {
                    arr[i] += 1;
                }
            }
        }

        return arr;
    }
}