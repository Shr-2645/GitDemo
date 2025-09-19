package Strings;
//immutable means cannot be changed
public class ImmutableString {
    public static void main(String[] args) {
        String name = "Ram";
        System.out.println(name.hashCode());
        name = "Hari";
        System.out.println(name.hashCode());
    }
}
