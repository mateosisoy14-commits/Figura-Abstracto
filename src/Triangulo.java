public class Triangulo extends Figura{

    private int base;
    private int altura;

    public Triangulo(String tipo, int base, int altura){
        super(tipo);
        this.altura = altura;
        this.base = base;
    }


    public double area(){
        System.out.println("El area del Triangulo es: " + base * altura / 2);
        return base * altura / 2 ;
    }


    
}
