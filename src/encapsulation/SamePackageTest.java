package encapsulation;

public class SamePackageTest {

    public static void main(String[] args){

        Encapsulation obj1=new Encapsulation();
        System.out.println("The variable value is "+obj1.b);
        System.out.println("The variable value is "+obj1.c);
        System.out.println("The variable value is "+obj1.d);
        System.out.println("The variable value a Before changing "+obj1.getA());
        obj1.setA(100);

        System.out.println("The variable value a is "+obj1.getA());


    }

}
