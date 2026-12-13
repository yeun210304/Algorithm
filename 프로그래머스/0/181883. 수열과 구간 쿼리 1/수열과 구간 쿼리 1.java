import java.util.Arrays;
import java.util.stream.IntStream;

class Solution {
    public int[] solution(int[] arr, int[][] queries) {

        Arrays.stream(queries)
            .forEach(query -> {
               IntStream.range(0, arr.length)
                   .forEach(i -> {
                        if (query[0] <= i && i <= query[1]) {
                            arr[i] += 1;
                        }
                   });
            });

        return arr;
    }
}