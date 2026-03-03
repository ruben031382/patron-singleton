package co.uniquindio.poo;

public class Facturacion {

    public void imprimirFactura() {

        Impresora impresora = Impresora.getInstancia();

        impresora.imprimir("Factura del cliente");

    }

}
