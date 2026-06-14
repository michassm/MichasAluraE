package CalculadoraDeSala;

public class CalculadoraSala implements CalculoGeometrico{

    public void setPerimetroF(double perimetroF) {
        this.perimetroF = perimetroF;
    }

    public void setPerimetroT(double perimetroT) {
        this.perimetroT = perimetroT;
    }

    public void setPerimetroE(double perimetroE) {
        this.perimetroE = perimetroE;
    }

    public void setPerimetroD(double perimetroD) {
        this.perimetroD = perimetroD;
    }

    public double getPerimetroF() {
        return perimetroF;
    }

    public double getPerimetroT() {
        return perimetroT;
    }

    public double getPerimetroE() {
        return perimetroE;
    }

    public double getPerimetroD() {
        return perimetroD;
    }

    private double perimetroF;
    private double perimetroT;
    private double perimetroE;
    private double perimetroD;

    public double getLarguraSala() {
        return larguraSala;
    }

    public void setLarguraSala(double larguraSala) {
        this.larguraSala = larguraSala;
    }

    public double getAlturaSala() {
        return alturaSala;
    }

    public void setAlturaSala(double alturaSala) {
        this.alturaSala = alturaSala;
    }

    private double alturaSala;
    private double larguraSala;

    @Override
    public double calcularArea() {
        return alturaSala*larguraSala;
    }

    @Override
    public double calcularPerimetro() {
        return perimetroF+perimetroT+perimetroE+perimetroD;
    }
}
