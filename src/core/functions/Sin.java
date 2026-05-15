package core.functions;

import core.base.Calculator;
import core.interfaces.TaylorAbstraction;


public class Sin  extends Calculator
        implements TaylorAbstraction{

    public Sin(double a) {
        super(a, 0);
    }


    public double f(){
        return f(a);
    }

    @Override
    public int getStep(int i) {
        return 2*i+1;
    }
    @Override
    public int getInitialValue() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public boolean hasNegativeTerms() {
        // TODO Auto-generated method stub
        return true;
    }


}


