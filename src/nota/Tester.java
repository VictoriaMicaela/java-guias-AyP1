package nota;

public class Tester {
    public static void main(String[] args) {
        verduleria v = new verduleria();  // crear objeto

        for (int i = 0; i < v.frutas.length && !v.encontrado; i++) {
            if (v.frutas[i] == v.buscar) {
                v.encontrado = true;
                v.indice = i;
                System.out.println("la posicion es " + v.indice);
            }
        }
    }
}