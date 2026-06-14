package Tabuada;

public class TabuadaMultiplicacao implements Tabuada{
    public int getMeuN() {
        return meuN;
    }

    public void setMeuN(int meuN) {
        this.meuN = meuN;
    }

    private int meuN;

    @Override
    public void mostrarTabuada() {
        for (int i = 0; i <= 10; i++) {
            System.out.println("Tabuda de " + meuN + " X " + i + " é: " + meuN * i);
        }
    }
}
