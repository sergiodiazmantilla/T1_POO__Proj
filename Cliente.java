public class Cliente {
    private int idCliente;
    private String nombre;
    private String dni;
    private String correo;

    public Cliente(){
        
    }

    public Cliente(int idCliente, String nombre, String dni, String correo) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.dni = dni;
        this.correo = correo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "ID: " + idCliente + " | Nombre: " + nombre;
    }
}