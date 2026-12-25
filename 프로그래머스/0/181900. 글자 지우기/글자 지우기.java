import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Collectors;

class Solution {
    public String solution(String my_string, int[] indices) {
        String result;
        List<Integer> indicesLst = Arrays.stream(indices)
                                        .boxed()
                                        .collect(Collectors.toList());
        
        return IntStream.range(0, my_string.length())
                        .filter(i -> !indicesLst.contains(i))
                        .mapToObj(i -> my_string.charAt(i))
                        .map(String::valueOf)
                        .collect(Collectors.joining());
    }
}