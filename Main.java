public class Main {
    public static void main(String[] args) {

        // Pair of String and Integer
        GenericPair<String, Integer> p1 = new GenericPair<>("Age", 20);
        System.out.println(p1);

        // Pair of Double and Double
        GenericPair<Double, Double> p2 = new GenericPair<>(3.14, 2.71);
        System.out.println(p2);

        // Modify values
        p1.setValue(21);
        System.out.println("Updated: " + p1);

        // Access values
        System.out.println("Key: " + p1.getKey());
        System.out.println("Value: " + p1.getValue());
        
        GenericNumber<Double> num1 = new GenericNumber<>(9.76);
        GenericNumber<Integer> num2 = new GenericNumber<>(-5);

        // reciprocal
        System.out.println("Reciprocal: " + num1.reciprocal());

        // fractional part
        System.out.println("Fractional part: " + num1.fraction());

        // absolute value comparison
        boolean result = GenericNumber.absEqual(-5.0, 5.0f);
        System.out.println("Absolute values equal: " + result);
    }
}