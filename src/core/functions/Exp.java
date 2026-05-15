package core.functions;

import core.base.Calculator;
import core.interfaces.TaylorAbstraction;

public class Exp  extends Calculator
        implements TaylorAbstraction{

    public Exp(double a) {
        super(a,  0);
    }

    public double f(){
        return f(a);
    }


    @Override
    public int getStep(int i) {
        // TODO Auto-generated method stub
        return i;
    }

    @Override
    public int getInitialValue() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public boolean hasNegativeTerms() {
        // TODO Auto-generated method stub
        return false;
    }

}

