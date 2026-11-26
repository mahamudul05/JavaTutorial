package encapsulation;

public class Encapsulation {

private int a=44;
int b=34;
protected int c=11;
public  int d=10;

public static void main(String[] args){
    Encapsulation n1=new Encapsulation();

    System.out.println("The variable value is "+n1.a);
}

public int getA(){
    return a;
}

public void setA(int a){

    this.a=a;
}

}

