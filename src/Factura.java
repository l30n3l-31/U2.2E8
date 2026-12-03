import java.util.ArrayList;
import java.util.List;

public class Factura {
    private String numero;
    private String cliente;
    private List<ItemFactura> items;

    public Factura(String numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.items = new ArrayList<>();
    }

    public String getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public List<ItemFactura> getItems() {
        return items;
    }

    public void agregarItem(ItemFactura item) {
        if (item != null) {
            items.add(item);
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemFactura item : items) {
            total += item.getSubtotal();
        }
        return total;
    }
}
