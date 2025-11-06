package FORMASGEOMETRICAAS;

public class Retangulo {

    double perímetro;
    double base;
    double altura;

    //métodos
    //método construtor
   public Retangulo(double perímetro) {
    this.perímetro = perímetro;
    }

    public Retangulo(double base) {
        this.base = base;
    }

   public Retangulo(double altura) {
        this.altura = altura;
    
    }

    //Métodos
    //Método construtor
    Quadrado(double lado) {
        this.lado = lado;
        this.area = lado * lado;
        this.perimetro = lado * 4;
    }

    // Métodos próprios
    void calcularArea() {
        this.area = lado * lado;
    }

    void calcularPerimetro() {
        this.perimetro = lado * 4;
    }

    void imprimir() {
        System.out.println("Lado: " + lado);
        System.out.println("Área: " + area);
        System.out.println("Perímetro: " + perimetro);
    }
}