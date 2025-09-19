package stream;

import java.util.List;

public class NumberStream {
    public static void main(String[] args) {
        List<Integer> nums = List.of(10, 23, 413, 123, 23, 45);
      // Integer min = nums.stream()
                //.min(Integer::compareTo).get();
              // .max(Integer::compareTo).get();
        //System.out.println(min);

       // var total = nums.stream().count();
       // System.out.println(total);

        var total = nums.stream()
                .reduce(0,(n1, n2) -> n1 + n2);
        System.out.println(total);
    }
}
