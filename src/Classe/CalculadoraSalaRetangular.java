package Classe;

import Interface.CalculoGeometrico;

public class CalculadoraSalaRetangular implements CalculoGeometrico {

    private double area;
    private double perimetro;

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    @Override
    public void calcularArea(double altura, double largura) {
        area = altura * largura;

        System.out.println("\nA área do seu retangulo é: " + area + "²cm");
    }

    @Override
    public void calcularPerimetro(double altura, double largura) {
        perimetro = 2 * (altura + largura);

        System.out.println("\nO perimetro do seu retangulo é: " + perimetro + "²cm");
    }
}
