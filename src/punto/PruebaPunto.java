package punto;

public class PruebaPunto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Punto p1 = new Punto(3, 0);
		Punto p2 = new Punto(0, -5);
		Punto p3 = new Punto(0, 0);

		System.out.println("p1 = " + p1);
		System.out.println("¿p1 sobre eje X? " + p1.estaSobreEjeX());
		System.out.println("¿p1 sobre eje Y? " + p1.estaSobreEjeY());
		System.out.println("¿p1 es el origen? " + p1.esElOrigen());

		System.out.println("p2 = " + p2);
		System.out.println("¿p2 sobre eje Y? " + p2.estaSobreEjeY());

		System.out.println("p3 = " + p3);
		System.out.println("¿p3 es el origen? " + p3.esElOrigen());

		p1.cambiarX(10);
		System.out.println("p1 después de cambiar X = " + p1);
	}

}
