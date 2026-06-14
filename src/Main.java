import CalculadoraDeSala.CalculadoraSala;
import Conversor.ConversorMoeda;
import Livraria.Livro;
import Livraria.ProdutoFisico;
import Tabuada.TabuadaMultiplicacao;
import Temperatura.ConversorDeTemperatura;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int opcao;

        Scanner sc = new Scanner(System.in);

        String text = """
                1- Conversor de moeda
                2- Calculadora de sala
                3- Tabuada
                4- Conversor de temperatura
                5- Calculável
                6- Vendavel
                """;

        System.out.println("Escolha uma opção abaixo:");
        System.out.println(text);
        System.out.println("digite sua opção: ");

        do {
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    metodoConversorMoeda(); break;
                case 2:
                    metodoCalculadoraDeSala();  break;
                case 3:
                    metodoTabuadaMultiplicacao();  break;
                case 4:
                    metodoConversorDeTemperatura();   break;
                case 5:
                    metodoCalculavel(); break;
                default:
                    System.out.println("opção invalida");
            }
        }while (opcao==0);

        sc.close();
    }

    public static void metodoConversorMoeda(){
        ConversorMoeda conversor = new ConversorMoeda();
        Scanner sc = new Scanner(System.in);
        System.out.println("Conversor Financeiro");

        System.out.println("digite quando dólares tem: ");
        double meuDolar = sc.nextDouble();
        conversor.setReal(meuDolar);

        System.out.println("Tenho "+conversor.getReal()+" Dólares");
        System.out.printf("Então tenho %.2f Reais \n",conversor.converterRealParaDolar());

        sc.close();
    }

    public static void metodoCalculadoraDeSala(){
        CalculadoraSala calcSala = new CalculadoraSala();
        Scanner sc = new Scanner(System.in);

        System.out.println("deseja calcular area ou perímetro? (1 ou 2)");
        int opCDS= sc.nextInt();
        if (opCDS == 1){
            System.out.println("digite a altura da sala: ");
            double altura = sc.nextDouble();

            System.out.println("digite a largura da sala: ");
            double largura = sc.nextDouble();

            calcSala.setAlturaSala(altura);
            calcSala.setLarguraSala(largura);

            System.out.printf("a sala tem %.2fm de altura e %.2fm de largura, totalizando %.2fm de Area quadrada \n",calcSala.getAlturaSala(),calcSala.getLarguraSala(),calcSala.calcularArea());

        } else if (opCDS == 2) {
            System.out.println("digite lado da frente da sala: ");
            double salaF = sc.nextDouble();

            System.out.println("digite lado de trás da sala: ");
            double salaT = sc.nextDouble();

            System.out.println("digite lado da esquerda da sala: ");
            double salaE = sc.nextDouble();

            System.out.println("digite lado da direita da sala: ");
            double salaD = sc.nextDouble();

            calcSala.setPerimetroF(salaF);
            calcSala.setPerimetroT(salaT);
            calcSala.setPerimetroE(salaE);
            calcSala.setPerimetroD(salaD);

            System.out.printf("a sala tem:\n %.2fm de frente\n %.2fm de trás\n %.2fm de esquerda\n %.2fm de direita\n Assim totalizando %.2fm de Perímetro! \n",calcSala.getPerimetroF(),calcSala.getPerimetroT(),calcSala.getPerimetroE(),calcSala.getPerimetroD(),calcSala.calcularPerimetro());

        } else {
            System.out.println("opção invalida");
        }
    }

    public static void metodoTabuadaMultiplicacao(){
        TabuadaMultiplicacao tabM = new TabuadaMultiplicacao();
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o numero que deseja a tabuada: ");
        int meuN = sc.nextInt();
        tabM.setMeuN(meuN);
        tabM.mostrarTabuada();

    }

    public static void metodoConversorDeTemperatura(){
        ConversorDeTemperatura ConvT = new ConversorDeTemperatura();
        Scanner sc = new Scanner(System.in);

        System.out.println("""
                selecione uma opção:
                
                1- converter célsius para fahrenheit
                2- converter fahrenheit para célsius
                """);
        int op = sc.nextInt();

        if (op == 1){
            System.out.println("digite a temperatura em Celsius para a conversão em Fahrenheit");

            double celsius = sc.nextDouble();
            ConvT.setCelsius(celsius);
            System.out.printf("\na sala tem %.2f °F",ConvT.celsiusParaFahrenheit());
        } else if (op ==2) {
            System.out.println("digite a temperatura em Fahrenheit para a conversão em Celsius");
            double fahrenheit = sc.nextDouble();
            ConvT.setFahrenheit(fahrenheit);
            System.out.printf("\na sala tem %.2f °C",ConvT.fahrenheitParaCelsius());

        } else {
            System.out.println("opção invalida.");
        }


    }

    public static void metodoCalculavel(){
        Livro calcL = new Livro();
        ProdutoFisico calcPF = new ProdutoFisico();

        calcL.setAutor("monteiro lobato");
        calcL.setPreco(59.99);
        System.out.printf("\nvocê está comprando um livro de %s!\nseu preço é de %.2f R$",calcL.getAutor(),calcL.getPreco());
        System.out.printf("\nrecebendo desconto na compra da versão digital total dde %.2f R$ ",calcL.calcularPrecoFinal());

        calcPF.setPreco(59.99);
        System.out.printf("\ne o mesmo livro na sua versão física fica no valor de %.2f R$ com valores extra de serviço!",calcPF.calcularPrecoFinal());
    }
}