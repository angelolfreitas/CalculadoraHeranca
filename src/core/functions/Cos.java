package core.functions;

import core.base.Calculator;

public class Cos
        extends Calculator {
    public Cos(double a) {
        super(a, 0);
    }
    public double f(){
        return f(a);
    }

    @Override
    public int getInitialValue() {
        return 0;
    }

    @Override
    public int getStep(int i) {
        return 2*i;
    }

    @Override
    public boolean hasNegativeTerms() {
        return true;
    }
}
