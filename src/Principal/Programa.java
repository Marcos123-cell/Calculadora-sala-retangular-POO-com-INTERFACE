package Principal;

import Classe.CalculadoraSalaRetangular;

import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CalculadoraSalaRetangular calcSalaRetang = new CalculadoraSalaRetangular();

        System.out.println("""
                
                Aqui calculamos a area e o perimetro de um retangulo!
                
                Me diga a altura e a largura do seu retangulo.
                
                Altura em cm:
                """);
        double altura = sc.nextDouble();

        System.out.println("\nLargura em cm:");
        double largura  = sc.nextDouble();

        calcSalaRetang.calcularArea(altura, largura);
        calcSalaRetang.calcularPerimetro(altura, largura);

    }
}
