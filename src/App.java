public class App {
    public static void main(String[] args) throws Exception {

        Figura f1 = new Cuadrado("Cuadrado", 30, 20);
        f1.area();

        Figura f2 = new Triangulo("Triangulo", 20, 40);
        f2.area();

        Figura f3 = new Rectangulo("Rectangulo", 25, 30);
        f3.area();

        Figura f4 = new Circulo("Circulo", 54);
        f4.area();
        
    }
}
