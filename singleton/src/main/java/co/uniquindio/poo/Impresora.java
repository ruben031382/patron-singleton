package co.uniquindio.poo;

public class Impresora {

    //variable estatica
    private static Impresora instancia;

    // constructor privado
    private Impresora() {
        System.out.println("Impresora inicializada");
    }

    // método publico  que sea estático para obtener la única instancia
    public static Impresora getInstancia() {

        if (instancia == null) {
            instancia = new Impresora();
        }

        return instancia;
    }

    //Método del singleton
    public void imprimir(String documento) {
        System.out.println("Imprimiendo: " + documento);
    }

}
