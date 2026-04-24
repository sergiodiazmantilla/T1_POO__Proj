import java.util.*;

public class Main {

    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Libro> libros = new ArrayList<>();
    static ArrayList<Venta> ventas = new ArrayList<>();
    static ArrayList<Reserva> reservas = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static int idClienteAuto = 1;
    static int idLibroAuto = 1;
    static int idVentaAuto = 1;
    static int idReservaAuto = 1;

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n=== SISTEMA LIBRERIA ===");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Registrar Libro");
            System.out.println("3. Comprar Libro");
            System.out.println("4. Reservar Libro");
            System.out.println("5. Ver Reporte");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> registrarLibro();
                case 3 -> comprarLibro();
                case 4 -> reservarLibro();
                case 5 -> reporte();
            }

        } while (opcion != 0);
    }

    // ================= REGISTRAR =================

    static void registrarCliente() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("DNI: ");
        String dni = sc.nextLine();
        System.out.print("Correo: ");
        String correo = sc.nextLine();

        clientes.add(new Cliente(idClienteAuto++, nombre, dni, correo));
        System.out.println("Cliente registrado.");
    }

    static void registrarLibro() {
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("ISBN: ");
        String isbn = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();
        sc.nextLine();

        libros.add(new Libro(idLibroAuto++, titulo, autor, isbn, precio, stock));
        System.out.println("Libro registrado.");
    }

    // ================= LISTAR =================

    static void listarClientes() {
        for (Cliente c : clientes) {
            System.out.println(c);
        }
    }

    static void listarLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    // ================= BUSCAR =================

    static Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getIdCliente() == id) return c;
        }
        return null;
    }

    static Libro buscarLibro(int id) {
        for (Libro l : libros) {
            if (l.getIdLibro() == id) return l;
        }
        return null;
    }

    // ================= COMPRAR =================

    static void comprarLibro() {

        if (clientes.isEmpty() || libros.isEmpty()) {
            System.out.println("Debe registrar clientes y libros primero.");
            return;
        }

        System.out.println("\n--- CLIENTES ---");
        listarClientes();
        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        Cliente cliente = buscarCliente(idCliente);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.println("\n--- LIBROS ---");
        listarLibros();
        System.out.print("ID Libro: ");
        int idLibro = sc.nextInt();

        Libro libro = buscarLibro(idLibro);
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        if (libro.getStock() > 0) {
            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine();

            Venta venta = new Venta(idVentaAuto++, cliente, libro, cantidad);
            ventas.add(venta);

            System.out.println("Venta realizada.");
        } else {
            System.out.println("Sin stock.");
        }
    }

    // ================= RESERVAR =================

    static void reservarLibro() {

        if (clientes.isEmpty() || libros.isEmpty()) {
            System.out.println("Debe registrar clientes y libros primero.");
            return;
        }

        System.out.println("\n-- CLIENTES --");
        listarClientes();
        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        Cliente cliente = buscarCliente(idCliente);

        System.out.println("\n--- LIBROS ---");
        listarLibros();
        System.out.print("ID Libro: ");
        int idLibro = sc.nextInt();

        Libro libro = buscarLibro(idLibro);

        reservas.add(new Reserva(idReservaAuto++, cliente, libro));
        System.out.println("Reversa registrada.");
    }

    // ================= REPORTE =================

    static void reporte() {

        System.out.println("\n--- VENTAS --");
        for (Venta v : ventas) {
            System.out.println(v);
        }

        System.out.println("\n---  RESERVAS ---");
        for (Reserva r : reservas) {
            System.out.println(r);
        }
    }
}