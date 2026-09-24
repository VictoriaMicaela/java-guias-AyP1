package punto;

public class Punto {
    
    private double x;
    private double y;
    
    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public double obtenerX() {
        return x;
    }
    
    public void cambiarX(double nuevoX) {
        this.x = nuevoX;
    }
    
    public double obtenerY() {
        return y;
    }
    
    public void cambiarY(double nuevoY) {
        this.y = nuevoY;
    }
    
    public boolean estaSobreEjeX() {
        return y == 0;
    }
    
    public boolean estaSobreEjeY() {
        return x == 0;
    }
    
    public boolean esElOrigen() {
        return x == 0 && y == 0;
    }
    
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}