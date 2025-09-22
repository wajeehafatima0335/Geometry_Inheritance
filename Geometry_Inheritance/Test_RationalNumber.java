package Geometry_Inheritance;

public class Test_RationalNumber {
    public static void main(String[]args){
        try {

            RationalNumber r1 = new RationalNumber(3, 7);
            RationalNumber r2 = new RationalNumber(4, 8);

            System.out.println("r1 = " + r1);
            System.out.println("r2 = " + r2);

            System.out.println("r1+r2 = " + r1.add(r2));
            System.out.println("r1-r2 = " + r1.sub(r2));
            System.out.println("r1*r2 = " + r1.mul(r2));
            System.out.println("r1/r2 = " + r1.div(r2));


            //clone demonstration
            RationalNumber r1Clone = (RationalNumber) r1.clone();
            RationalNumber r2Clone = (RationalNumber) r2.clone();
            System.out.println("Cloned r1 = " + r1Clone);
            System.out.println("Cloned r2 = " + r2Clone);
            System.out.println("r1 and r1Clone are same object? " +(r1==r1Clone));
            System.out.println("r2 and r2Clone are same object? " +(r2==r2Clone));


            RationalNumber invalid = new RationalNumber(8,0);
        } catch(ArithmeticException e){
            System.out.println("error" + e.getMessage());
        }
    }
}