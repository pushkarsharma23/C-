// 3. Generic Method to Find Maximum //
public class MaxFinder {

    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;

        if(b.compareTo(max) > 0) {
            max = b;
        }

        if(c.compareTo(max) > 0) {
            max = c;
        }

        return max;
    }

    public static void main(String[] args) {

        System.out.println("Max Integer: " + findMax(10,25,15));

        System.out.println("Max Double: " + findMax(11.3,20.5,15.6));

        System.out.println("Max String: " + findMax("Apple","Mango","Zebra"));


    }
    
}
