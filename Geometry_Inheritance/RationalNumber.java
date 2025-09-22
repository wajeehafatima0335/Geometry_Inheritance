package Geometry_Inheritance;

public class RationalNumber extends Fraction implements  Cloneable{

    public RationalNumber(int num, int den){
        super(num,den);
    }
    //addition
    public RationalNumber add(RationalNumber other){
        int newNum = this.getNum()*other.getDen() + this.getDen()*other.getNum();
        int newDen = this.getDen()*other.getDen();
        return new RationalNumber(newNum,newDen);
    }
    //subtraction
    public RationalNumber sub(RationalNumber other) {
        int newNum = this.getNum() * other.getDen() - this.getDen() * other.getNum();
        int newDen = this.getDen() * other.getDen();
        return new RationalNumber(newNum, newDen);
    }
    //multiply
    public RationalNumber mul(RationalNumber other) {
        int newNum = this.getNum() * other.getNum();
        int newDen = this.getDen() * other.getDen();
        return new RationalNumber(newNum, newDen);
    }
    //division
    public RationalNumber div(RationalNumber other){
        if(other.getNum() == 0)
            throw new ArithmeticException("cannot be divide by zero");
        int newNum = this.getNum()*other.getDen();
        int newDen = this.getDen()*other.getNum();
        return new RationalNumber(newNum,newDen);
    }
    //clone
    public RationalNumber clone(){
        try {
            return (RationalNumber)
                    super.clone();  //shallow copy is fine(num, den) are primitives
        } catch (CloneNotSupportedException e){
            throw  new AssertionError("Cloning not supported", e);
        }
    }
    public String toString() {
        if (den == 1)
            return "" + num;
        return num + "/" + den;
    }
}
