package core.interfaces;
public interface TaylorAbstraction {
    int steps = 10;

    default double f(double x) {
        x = limit(x);
        double accum = 0;
        for(int j = getInitialValue(); j<=steps; j++) {
            double i = getStep(j);
            accum+=Math.pow(x, i)*((hasNegativeTerms())?Math.pow(-1, j):1)/factorial(i);
        }
        return accum;
    }
    default double limit(double x) {
        if(Math.abs(x)>Math.PI/2) return Math.PI/2*Math.signum(x);
        return x;
    }

    default double factorial(double x) {
        if(x<=1)return 1;
        return x * factorial(x-1);
    }
    int getStep(int i);
    int getInitialValue();
    boolean hasNegativeTerms();
}