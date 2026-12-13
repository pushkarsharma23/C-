// 1.  Generic Calculator //
class Calculator<T extends Number> {
private T num1;
private T num2;

public Calculator(T n1, T n2) {
    num1 = n1;
    num2 = n2;
}

public void Operations() {
      double a = num1.doubleValue();
      double b = num2.doubleValue();

      System.out.println("Addition: " + (a+b));
      System.out.println("Subtraction: " + (a-b));
      System.out.println("Multiplication: " + (a*b));

      if(b == 0) {
        System.out.println("Division: Error! Cannot divide by zero.");
      }
      else {
        System.out.println("Division: " + (a/b));
      }
}
}

class CalculatorMain {
    public static void main(String[] args) {
        System.out.println(" Integer Calculation (10,5) ");
        Calculator<Integer> i = new Calculator<> (10,5);
        i.Operations();

        System.out.println("  Double Calculator (12.5,10.5)  ");
        Calculator<Double> d = new Calculator<> (12.5,10.5);
        d.Operations();
    }
}
