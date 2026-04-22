package src.model;

public class Temperatura{
    private double celsius;

    public Temperatura (double celsius){
        this.celsius = celsius;
    }

    public double Fahrenheit() {
        return  (celsius*1.8 + 32);
    }

    public double Kelvin() {
        return (celsius + 273.15);
    }
}