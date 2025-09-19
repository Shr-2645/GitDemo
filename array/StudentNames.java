package array;

import java.util.Arrays;

public class StudentNames {
    public static void main(String[] args) {
        //String[] studentnames;
        // studentnames = new String[16];
        //OR
        String[] studentNames = new String[16];

        studentNames[0] = "Akriti";
        studentNames[1] = "Abina";
        studentNames[15] = "Saugyan";

        // System.out.println(studentNames[1]);
        //  for(String name : studentNames) {
        //     System.out.println(name);
    //}
            System.out.println(Arrays.toString(studentNames));

    }
}
