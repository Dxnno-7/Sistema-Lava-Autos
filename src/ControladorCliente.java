import java.util.ArrayList;

public class ControladorCliente {
    private ArrayList<Cliente> clientes;

    public ControladorCliente() {
        clientes = new ArrayList<>();
    }

    public void agregarCliente(Cliente c) {
        clientes.add(c);
    }

    public boolean validarCliente(String nombre, String apellidos, String telefono) {
        if (nombre.isEmpty() || apellidos.isEmpty() || telefono.isEmpty()) {
            return false;
        }
        return true;
    }
    
    public int generarId() {
        return clientes.size() + 1;
    }

    public Cliente registrarCliente(String nombre, String apellidos, String telefono) {
        if (!validarCliente(nombre, apellidos, telefono)) {
            return null; 
        }
        int id = generarId();
        Cliente nuevoCliente = new Cliente(id, nombre, apellidos, telefono);
        agregarCliente(nuevoCliente);
        return nuevoCliente;
    }
    public void buscarClientePorNombre(String nombre) {
        for (Cliente a : clientes) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("CLiente encontrado por nombre: " + a);
                return;
            }
        }
        System.out.println("Cliente no encontrado por nombre: " + nombre);
    }

    public ArrayList<Cliente> getClientes() { 
        return clientes; 
    }
    
    public int getContador() { 
        return clientes.size(); 
    }
}