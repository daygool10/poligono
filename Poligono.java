public abstract class Poligono {
    
    private int numLados; 
    
    public Poligono(int numLados){

        this.numLados = numLados;
    }
    
    
    public abstract double calcularArea();

    void main(){
        
       Quadrado q = new Quadrado(4, 5);
       System.out.println("Area quadrado: " + q.calcularArea());
        
    }
}
