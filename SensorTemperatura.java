import java.util.concurrent.ThreadLocalRandom;

public class SensorTemperatura extends Sensor {
    private double ultimaTempCelsius;

    public SensorTemperatura(String id, String ubicacion, boolean activo) {
        super(id, ubicacion, activo);
        this.ultimaTempCelsius = 0.0;
    }

    @Override
    public double tomarLectura() {
        this.ultimaTempCelsius = ThreadLocalRandom.current().nextDouble(15.0, 45.0);
        return this.ultimaTempCelsius;
    }

    @Override
    public boolean esCritico() {
        return isActivo() && ultimaTempCelsius > 38.0;
    }

    public double getUltimaTempCelsius() {
        return ultimaTempCelsius;
    }
}
