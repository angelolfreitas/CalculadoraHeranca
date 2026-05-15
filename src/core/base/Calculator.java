package core.base;

public class Calculator {

    protected final double a, b;

    public Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double sum(){
        return a+b;
    }
    public double div(){
        if(b==0) throw new RuntimeException("divisao por zero");
        return a/b;
    }
    public double prod(){
        return a*b;
    }
    public double dif(){
        return a-b;
    }

    public double getA(){
        return a;
    }
    public double getB(){
        return b;
    }
}
