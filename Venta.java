import java.util.Date;

public class Venta {
    private int idVenta;
    private Date fecha;
    private int cantidad;

    private Cliente cliente;
    private Libro libro;

    public Venta(){

    }
    
    public Venta(int idVenta, Cliente cliente, Libro libro, int cantidad) {
        this.idVenta = idVenta;
        this.cliente = cliente;
        this.libro = libro;
        this.cantidad = cantidad;
        this.fecha = new Date();

        libro.disminuirStock(cantidad);
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return libro.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente.getNombre() +
               " | Libro: " + libro.getTitulo() +
               " | Cantidad: " + cantidad +
               " | Total: " + calcularTotal();
    }
}