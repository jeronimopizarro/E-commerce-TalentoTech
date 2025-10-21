import java.util.ArrayList;

public class Pedido {
    private int id;
    private ArrayList<LineaPedido> detalles;

    public Pedido() {
        this.detalles = new ArrayList<>();
    }

    public double obtenerTotal() {
        double total = 0;
        for (LineaPedido linea : detalles) {
            total += linea.calcularSubtotal();
        }
        return total;
    }

    public void agregarLinea(Producto producto, int cantidad) throws StockInsuficienteException{

        if(cantidad > producto.getStock()){
            throw new StockInsuficienteException(
                    "Stock insuficiente. Disponible: " + producto.getStock() + ", solicitado: " + cantidad
            );
        }

        LineaPedido detalle = new LineaPedido(producto, cantidad, producto.getPrecio());
        detalles.add(detalle);

        producto.setStock(producto.getStock() - cantidad);
    }

    public ArrayList<LineaPedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(ArrayList<LineaPedido> detalles) {
        this.detalles = detalles;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", detalles=" + detalles +
                '}';
    }
}
