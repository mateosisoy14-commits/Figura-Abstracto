public abstract class Figura  {

    private String tipo;

    public Figura(String tipo){this.tipo = tipo;}
    
    public String gettipo(){return tipo;}

    public abstract double area();
    
}
