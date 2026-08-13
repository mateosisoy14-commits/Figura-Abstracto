public class Rectangulo extends Figura{

    private int lado1;
    private int lado2;

    public Rectangulo(String tipo, int lado1, int lado2){
        super(tipo);
        this.lado1 = lado1;
        this.lado2 = lado2;}

    public double area(){

        System.out.println("El area del Rectangulo es: " + lado1 * lado2);
        return lado1 * lado2;
    }


    
}
