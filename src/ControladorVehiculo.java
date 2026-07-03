import java.util.ArrayList;

public class ControladorVehiculo {
    private ArrayList<Vehiculo> vehiculos;

    public ControladorVehiculo() {
        vehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo v) {
        vehiculos.add(v);
    }

    public boolean validarVehiculo(String marca, String modelo, String color, String tipo) {
        if (marca.isEmpty() || modelo.isEmpty() || color.isEmpty() || tipo.isEmpty()) {
            return false;
        }
        return true;
    }
    
    public int generarId() {
        return vehiculos.size() + 1;
    }
    
    public Vehiculo registrarVehiculo(String marca, String modelo, String color, String tipo, String observaciones) {
        if (!validarVehiculo(marca, modelo, color, tipo)) {
            return null; 
        }
        
        int id = generarId();
        Vehiculo nuevoVehiculo = new Vehiculo(id, marca, modelo, color, tipo, observaciones);
        agregarVehiculo(nuevoVehiculo);
        
        return nuevoVehiculo;
    }

    public ArrayList<Vehiculo> getVehiculos() { 
        return vehiculos; 
    }
    
    public int getContador() { 
        return vehiculos.size(); 
    }
}