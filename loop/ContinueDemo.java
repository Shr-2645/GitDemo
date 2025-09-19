package loop;

public class ContinueDemo {
    public static void main(String[] args) {
        int years[] = {7,2,3,11,5,12};

        for(int year : years) {
            if(year <= 5) {
                continue; //skip
            }
            System.out.println(year);
        }
    }
}
