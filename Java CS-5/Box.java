// 2. Generic Box //
class Box<T> {
    T value;

    public void setValue(T v) {
        value = v;
    }

    public T getValue() {
        return value;
    }
}

class BoxMain {
    public static void main(String[] args) {

        Box<Integer> i = new Box<> ();
        i.setValue(42);

        Box<String> s = new Box<> ();
        s.setValue("Hello Java");

        Box<Double> d = new Box<> ();
        d.setValue(99.56);

        System.out.println(i.getValue());
        System.out.println(s.getValue());
        System.out.println(d.getValue());

    }
}
