package Geometry_Inheritance;

public class Fraction implements Cloneable {
    protected int num;
    protected int den;

    public Fraction(int num, int den) {
        if (den == 0)
            throw new ArithmeticException(" denominator cannot be zero ");
        if (den < 0) {
            num = -num;
            den = -den;
        }
        int gcd = gcd(Math.abs(num), Math.abs(den));
        this.num = num / gcd;
        this.den = den / gcd;
    }
    private int gcd(int a, int b){
        if(b==0)
            return a;
        return gcd(b,a%b);
    }
    //getters
    public int getNum(){
        return num;
    }
    public  int getDen(){
        return den;
    }
    //clone(shallow copy is enough(only primitives inside))
    public Object clone()
        throws CloneNotSupportedException {
            return super.clone();
        }
    public String toString(){
        if(den == 1)
            return "" + num;
        return num + "/" +den;
    }
}

