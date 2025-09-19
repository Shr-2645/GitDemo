package oop;

public class TypeCastingDemo {
    public static void main(String[] args) {
        //Implicit/Widening casting => automatically handles by compiler
        int num = 5;
        double d = num;
        //byte -> short -> int -> long -> float -> double

        //Explicit/Narrowing casting => programmer
        double d1 = 5.2;
        int i1 = (int) d1; // typecasting gareko ho kunai datatype lai arko datatype ma lageko like double lai jabarjasti int ma convert gareko
        System.out.println(i1); // 5 output aauxa
    }
}
