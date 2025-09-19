package accessmodifier;

//Access Specifier
//Access Modifier
    //1.private
    //2.public
    //3.protected
    //4.default
public class AccessModifierDemo {
     String State = "Virginia";

     public void testMethod() {
        System.out.println("Test method");
    }

    public static void main(String[] args) {
        System.out.println(new AccessModifierDemo().State);
        new AccessModifierDemo().testMethod();

    }
}
