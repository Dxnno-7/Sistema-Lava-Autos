public class Servicio {
    private int idServicio;
    private String descripcion;
    private double precio;
    private int duracion;
    private String observacion;

    public Servicio(int idServicio, String descripcion, double precio, int duracion, String observacion) {
        this.idServicio = idServicio;
        this.descripcion = descripcion;
        this.precio = precio;
        this.duracion = duracion;
        this.observacion = observacion;
    }

    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    @Override
    public String toString() {
        return idServicio + " - " + descripcion + " $" + precio;
    }
}