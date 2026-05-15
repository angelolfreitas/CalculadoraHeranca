package core.functions;

import core.base.Calculator;
import core.interfaces.TaylorAbstraction;

public class Tan
        extends Calculator
        implements TaylorAbstraction {
    public Tan(double a) {
        super(a, 0);
    }

    public double f(){
        return f(a);
    }
    @Override
    public double f(double x) {

        return new Sin(x).f(x)/new Cos(x).f(x);
    }

    @Override
    public int getInitialValue() {
        return 0;
    }

    @Override
    public int getStep(int i) {
        return 0;
    }

    @Override
    public boolean hasNegativeTerms() {
        return false;
    }
}
