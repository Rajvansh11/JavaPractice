import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Testing {
    public static void main(String[] args) {

        String s="Hii Hii Priyank How Are Are You Today Today Today";
        String arr[]=s.split(" ");
        System.out.println(Arrays.asList(arr).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
    }
}