import java.lang.Math;

public class GenericNumber<T extends Number> {
    T num;

    public GenericNumber(T num) {
        this.num = num;
    }
    
    public double reciprocal(){
        return 1.0 /num.doubleValue();
    }

    double fraction() {
        return num.doubleValue() - num.intValue();
    }

    static <T extends Number, U extends Number> boolean absEqual(T n1, U n2) {
        return Math.abs(n1.doubleValue()) == Math.abs(n2.doubleValue());
    }
}
