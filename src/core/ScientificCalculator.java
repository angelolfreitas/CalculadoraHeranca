package core;

import core.base.Calculator;
import core.functions.Cos;
import core.functions.Exp;
import core.functions.Sin;
import core.functions.Tan;

public class ScientificCalculator extends Calculator {
    public ScientificCalculator(double a, double b) {
        super(a, b);
    }
    public double tg(){
        return new Tan(a).f();
    }
    public double sin(){
        return new Sin(a).f();
    }
    public double cos(){
        return new Cos(a).f();
    }
    public double exp(){
        return new Exp(a).f();
    }

    public static void main(String[] args) {
        ScientificCalculator calculator = new ScientificCalculator(Math.PI,0);

        System.out.println(calculator.tg());
        System.out.println(calculator.sin());
        System.out.println(calculator.cos());
        System.out.println(calculator.exp());
    }
}
