public class Main {
    public static void main(String[] args) {
        EstacionMonitoreo estacion = new EstacionMonitoreo();

        estacion.registrarSensor(new SensorHumedadSuelo("HS-101", "Sector Lote A - Arroz", true));
        estacion.registrarSensor(new SensorTemperatura("ST-201", "Invernadero Palma 1", true));
        estacion.registrarSensor(new SensorHumedadSuelo("HS-102", "Sector Lote B - Maíz", true));
        estacion.registrarSensor(new SensorTemperatura("ST-202", "Tanque de Riego Principal", false));

        estacion.procesarLecturas();

        System.out.println("\n=== ALERTA: SENSORES EN ESTADO CRÍTICO ===");
        for (Sensor s : estacion.obtenerSensoresCriticos()) {
            System.out.println("CRÍTICO -> ID: " + s.getId() + " | Ubicación: " + s.getUbicacion());
        }
    }
}
