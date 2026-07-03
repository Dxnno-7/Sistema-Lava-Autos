
public class ControladorOrden {

    private Orden[] ordenes;
    private int contador;
    private static final int CAPACIDAD = 100;

    public ControladorOrden() {
        ordenes = new Orden[CAPACIDAD];
        contador = 0;
    }

    public void agregarOrden(Orden o) {
        if (contador < CAPACIDAD) {
            ordenes[contador] = o;
            contador++;
        }
    }

    public void eliminarOrden(int idOrden) {
        for (int i = 0; i < contador; i++) {
            if (ordenes[i] != null && ordenes[i].getIdOrden() == idOrden) {
                // movemos los elementos a la izquierda para cerrar el hueco
                for (int j = i; j < contador - 1; j++) {
                    ordenes[j] = ordenes[j + 1];
                }
                ordenes[contador - 1] = null; 
                contador--; 
                break;
            }
        }
    }

    public int generarId() {
        return contador + 1;
    }

    public Orden buscarOrden(int idOrden) {
        for (int i = 0; i < contador; i++) {
            if (ordenes[i] != null && ordenes[i].getIdOrden() == idOrden) {
                return ordenes[i];
            }
        }
        return null;
    }

    public Orden[] getOrdenes() {
        return ordenes;
    }

    public int getContador() {
        return contador;
    }
}
