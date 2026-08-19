public abstract class Sensor {
    private final String id;
    private final String ubicacion;
    private volatile boolean activo;

    public Sensor(String id, String ubicacion, boolean activo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID no puede ser nulo ni vacío.");
        }
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException("La ubicación no puede ser nula ni vacía.");
        }
        this.id = id;
        this.ubicacion = ubicacion;
        this.activo = activo;
    }

    public abstract double tomarLectura();
    public abstract boolean esCritico();

    public String getId() {
        return id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String evaluarEstado() {
        return activo ? "Operativo" : "Inactivo";
    }
}
