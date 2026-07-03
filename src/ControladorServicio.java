import java.util.ArrayList;

public class ControladorServicio {
    private ArrayList<Servicio> servicios;
    private ArrayList<String> serviciosSeleccionados;

    public ControladorServicio() {
        servicios = new ArrayList<>();
        serviciosSeleccionados = new ArrayList<>();
    }

    public void agregarServicioSeleccionado(String servicio) {
        serviciosSeleccionados.add(servicio);
    }

    public ArrayList<String> getServiciosSeleccionados() {
        return serviciosSeleccionados;
    }

    public int getContadorSeleccionados() {
        return serviciosSeleccionados.size();
    }

    public void limpiarSeleccionados() {
        serviciosSeleccionados.clear();
    }
    
    public void agregarServicio(Servicio s) {
        servicios.add(s);
    }

    public int generarId() {
        return servicios.size() + 1;
    }

    public ArrayList<Servicio> getServicios() { 
        return servicios; 
    }
    
    public int getContador() { 
        return servicios.size(); 
    }
}