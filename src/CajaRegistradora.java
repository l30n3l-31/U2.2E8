public class CajaRegistradora {
    private int numeroCaja;
    private ImpresoraFiscal impresora;

    public CajaRegistradora(int numeroCaja, ImpresoraFiscal impresora) {
        this.numeroCaja = numeroCaja;
        this.impresora = impresora;
    }

    public void cerrarVenta(Factura factura) {
        System.out.println("[Caja #" + numeroCaja + "] Cerrando venta de factura " + factura.getNumero() + "...");
        impresora.imprimirDocumento(factura);
    }
}