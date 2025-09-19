package Strings;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Ram");
        System.out.println(stringBuilder.hashCode());

        stringBuilder.insert(1, "xyz");

        stringBuilder.append("Khadka");
        System.out.println(stringBuilder.hashCode());

        System.out.println(stringBuilder);
        String fullname = stringBuilder.toString();

    }
}
