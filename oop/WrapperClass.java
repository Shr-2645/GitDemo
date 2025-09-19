package oop;

public class WrapperClass {
    //primitive data type -> Wrapper Class
    //Wrapper class ko default value null hunxa
   /* byte -> Byte
    short -> Short
    int -> Integer
    long -> Long // long ko primitive default value 0 hunxa
    float -> Float // float ko primitive default value pani 0.0 hunxa
    double -> Double
    char -> Character
    boolean -> Boolean */

    public static void main(String[] args) {
        int num = 5;
        //Boxing = primitive type to corresponding wrapper class
        Integer wrapperNum = Integer.valueOf(num);
        Integer autoBoxing = num;

        //Unboxing= wrapper class to corresponding primitive type
        int unbox = autoBoxing.intValue();
        int n = autoBoxing;
    }
}
