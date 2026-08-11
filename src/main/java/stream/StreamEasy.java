package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamEasy {
    static void main() {
        List<Integer> list = Arrays.asList(1,2,3,4,6,7,10,11,12);

        list.stream().filter(n -> n%2 ==0).forEach(System.out::println);

        list.stream().map(n -> n*n ).forEach(System.out::println);

        Optional<Integer> result = list.stream().filter(n -> n > 10).findFirst();

        System.out.println(result);

        System.out.println(list.stream().filter(n -> n>5).count());

        long sum = list.stream().mapToLong(Integer::intValue).sum();

        System.out.println("Sum :"+sum);

        System.out.println("Product :"+list.stream().reduce(1,(a,b) -> a*b));
    }
}
