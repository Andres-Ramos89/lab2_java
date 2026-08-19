import java.util.concurrent.ThreadLocalRandom;

public class SensorHumedadSuelo extends Sensor {
    private double ultimaHumedadPct;

    public SensorHumedadSuelo(String id, String ubicacion, boolean activo) {
        super(id, ubicacion, activo);
        this.ultimaHumedadPct = 0.0;
    }

    @Override
    public double tomarLectura() {
        this.ultimaHumedadPct = ThreadLocalRandom.current().nextDouble(0.0, 100.0);
        return this.ultimaHumedadPct;
    }

    @Override
    public boolean esCritico() {
        return isActivo() && ultimaHumedadPct < 20.0;
    }

    public double getUltimaHumedadPct() {
        return ultimaHumedadPct;
    }
}
