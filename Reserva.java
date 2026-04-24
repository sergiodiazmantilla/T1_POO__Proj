import java.util.Date;

public class Reserva {
    private int idReserva;
    private Date fecha;
    
    private Cliente cliente;
    private Libro libro;
    
    public Reserva(){

    }
    
    public Reserva(int idReserva, Cliente cliente, Libro libro) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.libro = libro;
        this.fecha = new Date();
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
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
    
    @Override
    public String toString() {
        return "Cliente: " + cliente.getNombre() +
               " | Libro: " + libro.getTitulo() +
               " | Fecha: " + fecha;
    }
}   