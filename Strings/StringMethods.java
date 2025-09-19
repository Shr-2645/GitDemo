package Strings;

public class StringMethods {
    public static void main(String[] args) {
        String fname = "Shraddha";
      //  String lname = "Bijukxe";
        String lname = "   ";

       // System.out.println(fname.concat(" ").concat(lname));
       // System.out.println(fname.indexOf('a'));
       // System.out.println(lname.indexOf('a'));
       // System.out.println(lname.lastIndexOf('r'));
       // System.out.println(lname.lastIndexOf("ch"));
      //  System.out.println(fname.equals("Shraddha"));
      //  System.out.println(fname.equalsIgnoreCase("shraddha"));
      //  System.out.println(lname.isBlank()); // space or empty
      //  System.out.println(lname.isEmpty()); // checks the length even if its blank
      //  System.out.println(fname.repeat(3));
      //  System.out.println(fname.replace('a', 'x'));
      //  System.out.println(fname.replace("dd", "a"));
      //  System.out.println(fname.replaceFirst("a", "x")); //for this one we need to use double quotation

        System.out.println(fname.substring(1));
        System.out.println(fname.substring(1, 3));
    }
}
