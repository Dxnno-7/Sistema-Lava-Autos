
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Orden {

    private int idOrden;
    private String fechaIngreso;
    private String fechaSalida;
    private double costoFinal;
    private int idServicio;
    private int idCliente;
    private int idVehiculo;
    private String observaciones;
    private boolean reservacion;
    private String horaReservacion;
    private String fechaPago;
    private String tipoPago;
    private LocalTime horaEntrada;
    private LocalTime horaSalidaEstimada;
    private LocalTime horaSalidaReal;

    // totalMinutos para calcular la salida
    public Orden(int idOrden, int totalMinutos, String fechaIngreso, String fechaSalida, double costoFinal,
            int idServicio, int idCliente, int idVehiculo, String observaciones,
            boolean reservacion, String horaReservacion) {
        this.idOrden = idOrden;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.costoFinal = costoFinal;
        this.idServicio = idServicio;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.observaciones = observaciones;
        this.reservacion = reservacion;
        this.horaReservacion = horaReservacion;
        this.horaEntrada = LocalTime.now();
        this.horaSalidaEstimada = horaEntrada.plusMinutes(totalMinutos);
    }

    public String getHoraSalidaFormateada() {
        return horaSalidaEstimada.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public double getCostoFinal() {
        return costoFinal;
    }

    public void setCostoFinal(double costoFinal) {
        this.costoFinal = costoFinal;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isReservacion() {
        return reservacion;
    }

    public void setReservacion(boolean reservacion) {
        this.reservacion = reservacion;
    }

    public String getHoraReservacion() {
        return horaReservacion;
    }

    public void setHoraReservacion(String horaReservacion) {
        this.horaReservacion = horaReservacion;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public LocalTime getHoraEntrada() {
        return this.horaEntrada;
    }

    public int getDuracionTotal() {
        return (int) java.time.Duration.between(this.horaEntrada, this.horaSalidaEstimada).toMinutes();
    }
    
    public void registrarSalidaReal() {
        this.horaSalidaReal = LocalTime.now();
    }

    public LocalTime getHoraSalidaReal() {
        return this.horaSalidaReal;
    }

  
    public boolean isFinalizada() {
        return this.horaSalidaReal != null;
    }

    public long getDuracionRealMinutos() {
        LocalTime referencia = (this.horaSalidaReal != null) ? this.horaSalidaReal : LocalTime.now();
        return java.time.Duration.between(this.horaEntrada, referencia).toMinutes();
    }

    public String getDuracionRealFormateada() {
        long minutos = getDuracionRealMinutos();
        long horas = minutos / 60;
        long resto = minutos % 60;
        return (horas > 0) ? (horas + "h " + resto + "min") : (resto + " min");
    }

    public String getHoraSalidaRealFormateada() {
        return (this.horaSalidaReal != null)
                ? this.horaSalidaReal.format(DateTimeFormatter.ofPattern("HH:mm"))
                : "En servicio";
    }
    public String getHoraSalidaCalculada() {
    try {
    
        java.time.LocalTime entrada = java.time.LocalTime.parse(this.getHoraEntrada().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")), 
                                     java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
       
        return entrada.plusMinutes(this.getDuracionTotal()).format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
    } catch (Exception e) {
        return "Error";
    }
}
    @Override
    public String toString() {
        return idOrden + " - Cliente: " + idCliente + " Vehiculo: " + idVehiculo;
    }
}
