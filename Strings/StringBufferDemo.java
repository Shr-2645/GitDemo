package Strings;

public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Ram");
        System.out.println(stringBuffer.hashCode());

        stringBuffer.insert(1, "xyz");

        stringBuffer.append("Khadka");
        System.out.println(stringBuffer.hashCode());

        System.out.println(stringBuffer);
        String fullname = stringBuffer.toString();
    }
}
