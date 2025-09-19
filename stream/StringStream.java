package stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class StringStream {
    public static void main(String[] args) {
        List<String> states = List.of("Texas","Texas", "Virginia", "Ohio", "Vermont", "Tennesse");

        System.out.println(states.stream().count());

        //boolean noneMatch = states.stream()
        //       .noneMatch(state -> state.startsWith("B"));

       // boolean anyMatch = states.stream()
        //        .anyMatch(state -> state.startsWith("B"));

        //boolean allMatch = states.stream()
          //      .allMatch(state -> state.startsWith("V"));

       // System.out.println(noneMatch);

     /*   Optional<String> st= states.stream()
                .filter(state -> state.startsWith("V"))
                        .findAny();
               // .findFirst();

               // .collect(Collectors.toList());

        System.out.println(st.get()); */



      /*  List<String> newStates = states.stream()
                .filter(state -> state.startsWith("V"))
                .distinct()
                //.collect(new ArrayList());
                .collect(Collectors.toList());

        System.out.println(newStates); */








        //var length = states.size();
         //states.stream()
                 //.sorted(Comparator.reverseOrder()) // prints from z to a
                 //.forEach(s -> System.out.println(s));
                // .distinct() // doesnot provide duplicate value
               //  .forEach(s -> System.out.println(s));
                // .sorted() // in alphabetical order
               //  .forEach(s -> System.out.println(s));
                //.map(state -> state.toUpperCase())
                // .filter(state -> state.startsWith("V"))
                // .forEach(state -> System.out.println(state))
                 //.filter(state -> state.endsWith("O"))
               // .forEach(s -> System.out.println(s));
               //  .skip(n : 2)
                // .limit(2)
                // .skip(length - 2)






    }
}
