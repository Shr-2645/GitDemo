package array;

import accessmodifier.AccessModifierDemo;

public class ArrayDemo {
    public static void main(String[] args) {
        //System.out.println(new AccessModifierDemo().State);
        //new AccessModifierDemo().testMethod();
        //Array Declaration
        //datatype[] variable_name, datatype variable_name[]
        float[] marks;//float marks[];

        //Array instantiation
        marks = new float[6]; //Create/occupy memory block

        //Array initialization
        marks[0] = 71.5f;
        marks[1] = 81.5f;
        marks[2] = 88.5f;
        marks[3] = 61.5f;
        marks[4] = 76.3f;
        marks[5] = 77.8f;

        System.out.println(marks[2]);

    }
}
