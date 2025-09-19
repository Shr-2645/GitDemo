package accessmodifier;

//protected vayo vane eutai package bata pani access garna milxa but aru package ma mildaina
//private vayo vane tei class ma bahek aru ma access garna mildaina
//public chai jun package or class ma pani access garna milxa
//default chai same package,same class, same package sub-class and same package non-subclass ma access garna milxa
public class AccessModifierTest {
    public static void main(String[] args) {
        System.out.println(new AccessModifierDemo().State);
        new AccessModifierDemo().testMethod();

    }
}
