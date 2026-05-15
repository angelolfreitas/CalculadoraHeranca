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

    int steps = 10;

    public double f(double x) {
        x = limit(x);
        double accum = 0;
        for(int j = getInitialValue(); j<=steps; j++) {
            double i = getStep(j);
            accum+=Math.pow(x, i)*((hasNegativeTerms())?Math.pow(-1, j):1)/factorial(i);
        }
        return accum;
    }
    double limit(double x) {
        if(Math.abs(x)>Math.PI/2) return Math.PI/2*Math.signum(x);
        return x;
    }

    double factorial(double x) {
        if(x<=1)return 1;
        return x * factorial(x-1);
    }
    public int getStep(int i){
         return 0;
    };
    public int getInitialValue(){
        return 0;
    };

    public boolean hasNegativeTerms(){
        return false;
    };
}