public class Circulo extends Figura {

    private double radio;

    public Circulo(String tipo, double radio){
        super(tipo);
        this.radio = radio;
    }


    public double area(){

System.out.println("El area del Circulo es: " + 3.14 * radio * radio);
return 3.14 *radio *radio;
        
    }
    
}
