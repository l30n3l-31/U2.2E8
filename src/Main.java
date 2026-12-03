public class MainEjercicio8 {
    public static void main(String[] args) {
        ImpresoraFiscal impresora = new ImpresoraFiscal("Epson TM-T88VI");
        CajaRegistradora caja = new CajaRegistradora(1, impresora);

        Factura factura = new Factura("B-0001-00000412", "Consumidor Final");
        factura.agregarItem(new ItemFactura("Bife de chorizo", 1, 14500.0));
        factura.agregarItem(new ItemFactura("Agua mineral", 2, 1800.0));

        caja.cerrarVenta(factura);
    }
}