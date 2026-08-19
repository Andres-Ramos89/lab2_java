import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EstacionMonitoreo {
    private final List<Sensor> sensores;

    public EstacionMonitoreo() {
        this.sensores = new ArrayList<>();
    }

    public void registrarSensor(Sensor sensor) {
        if (sensor != null) {
            this.sensores.add(sensor);
        }
    }

    public void procesarLecturas() {
        System.out.println("=== PROCESANDO LECTURAS DE CAMPO - AGROTECH LLANO ===");
        for (Sensor sensor : sensores) {
            if (sensor.isActivo()) {
                double lectura = sensor.tomarLectura();
                System.out.printf("Sensor [%s] en %s - Estado: %s | Lectura actual: %.2f%n",
                        sensor.getId(), sensor.getUbicacion(), sensor.evaluarEstado(), lectura);
            }
        }
    }

    public List<Sensor> obtenerSensoresCriticos() {
        List<Sensor> criticos = new ArrayList<>();
        for (Sensor sensor : sensores) {
            if (sensor.esCritico()) {
                criticos.add(sensor);
            }
        }
        return Collections.unmodifiableList(criticos);
    }

    public List<Sensor> getSensores() {
        return Collections.unmodifiableList(sensores);
    }
}
