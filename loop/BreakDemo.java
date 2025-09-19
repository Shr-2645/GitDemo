package loop;

public class BreakDemo {
    public static void main(String[] args) {
        int[] years = {7,2,3,11,5,12};

      /*  for(int year : years) {
            if(year <= 5) {
                break;
            }
            System.out.println(year); */
        for ( int i=0; i<=6; i++) {
            if (years[i] > 5) {
                System.out.println(years[i]);
                break;
            }
        }
    }
}
