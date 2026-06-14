package Conversor;

import java.util.Scanner;

public class ConversorMoeda implements ConversaoFinanceira{

    private double real;
    private double dolar = 5.06;

    public double getReal() {
        return real;
    }

    public void setReal(double real) {
        this.real = real;
    }

    public double getDolar() {
        return dolar;
    }

    public void setDolar(double dolar) {
        this.dolar = dolar;
    }

    @Override
    public double converterDolarParaReal() {
        return real/dolar;
    }

    public double converterRealParaDolar(){
        return real*dolar;
    }
}
