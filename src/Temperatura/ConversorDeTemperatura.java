package Temperatura;

public class ConversorDeTemperatura implements ConversorTemperaturaPadrao{

    public double getFahrenheit() {
        return fahrenheit;
    }

    public void setFahrenheit(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    private double fahrenheit;
    private double celsius;

    @Override
    public double celsiusParaFahrenheit() {
        return celsius * 1.8 + 32;
    }

    @Override
    public double fahrenheitParaCelsius() {
        return (fahrenheit-32)/1.8;
    }
}
