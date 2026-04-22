package src.app;

import java.util.Scanner;
import src.model.Temperatura;


public class Main{
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite a temperatura em Celsius:   ");
    double celsius = sc.nextDouble();

    Temperatura temp = new Temperatura(celsius);
    double fahrenheit = temp.Fahrenheit();
    double kelvin = temp.Kelvin();

    System.out.println("A sua temperatura em fahrenheits é igual a: " + fahrenheit + ", e a temperatura em Kelvin é igual a: " + kelvin + ";");
    }
}