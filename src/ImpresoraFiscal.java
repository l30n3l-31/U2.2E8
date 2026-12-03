public class ImpresoraFiscal {
    private String modelo;

    public ImpresoraFiscal(String modelo) {
        this.modelo = modelo;
    }

    public void imprimirDocumento(Factura factura) {
        System.out.println("==========================================");
        System.out.println("IMPRESORA FISCAL [" + modelo + "]");
        System.out.println("FACTURA N°: " + factura.getNumero());
        System.out.println("CLIENTE:    " + factura.getCliente());
        System.out.println("------------------------------------------");
        for (ItemFactura item : factura.getItems()) {
            System.out.printf("%-20s x%-2d $%8.2f%n",
                    item.getDescripcion(), item.getCantidad(), item.getSubtotal());
        }
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL A PAGAR:              $%8.2f%n", factura.calcularTotal());
        System.out.println("==========================================");
    }
}
