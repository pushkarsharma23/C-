// 5. Generic Pair Class //
class Pair<K,V> {
    K key;
    V value;

    Pair(K k, V v) {
        key = k;
        value = v;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) {

        Pair<Integer,String> s = new Pair<>(1,"Rohit Sharma");

        System.out.println(" Student Details: ");
        System.out.println("Roll No: " + s.getKey());
        System.out.println("Name: " + s.getValue());

        System.out.println();

        Pair<String,Double> e = new Pair<>("EMP101",50000.00);

        System.out.println(" Employee Details: ");
        System.out.println("Employee ID: " + e.getKey());
        System.out.println("Salary: " + e.getValue());
    }   
}
