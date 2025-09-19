package oop;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
//        String name = null;
//        if(name != null) {
//            System.out.println(name.length());
//        }

        Optional<String> name = Optional.ofNullable(null);
       System.out.println(name.orElse("test"));

//        if(name.isPresent()) {
//            System.out.println(name.get().length());
//        } else {
//            System.out.println("Value not present");
//        }
    }
}
