import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class RegistroSensor {
    private final int id;
    private final String marcaTiempo;
    private final String ubicacion;
    private final double temperatura;
    private final double humedad;
    private final boolean activo;
    private final char calidad;

    public RegistroSensor(int id, String marcaTiempo, String ubicacion,
                          double temperatura, double humedad,
                          boolean activo, char calidad) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        validarFecha(marcaTiempo);
        if (ubicacion == null || ubicacion.isBlank())
            throw new IllegalArgumentException("La ubicación es obligatoria.");
        if (!Double.isFinite(temperatura) || temperatura < -50 || temperatura > 80)
            throw new IllegalArgumentException("Temperatura fuera del rango -50 a 80 °C.");
        if (!Double.isFinite(humedad) || humedad < 0 || humedad > 100)
            throw new IllegalArgumentException("Humedad fuera del rango 0 a 100 %.");
        if (calidad != 'A' && calidad != 'B' && calidad != 'C')
            throw new IllegalArgumentException("Calidad debe ser A, B o C.");
        this.id = id;
        this.marcaTiempo = marcaTiempo.trim();
        this.ubicacion = ubicacion.trim();
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.activo = activo;
        this.calidad = calidad;
    }

    private static void validarFecha(String valor) {
        if (valor == null || valor.isBlank())
            throw new IllegalArgumentException("La marca de tiempo es obligatoria.");
        try {
            LocalDateTime.parse(valor.trim());
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Use fecha/hora válida: yyyy-MM-ddTHH:mm:ss.");
        }
    }

    public int getId() { return id; }
    public String getMarcaTiempo() { return marcaTiempo; }
    public String getUbicacion() { return ubicacion; }
    public double getTemperatura() { return temperatura; }
    public double getHumedad() { return humedad; }
    public boolean isActivo() { return activo; }
    public char getCalidad() { return calidad; }

    @Override
    public String toString() {
        return String.format("ID=%d | Fecha=%s | Ubicación=%s | Temperatura=%.2f °C | Humedad=%.2f %% | Activo=%s | Calidad=%c",
                id, marcaTiempo, ubicacion, temperatura, humedad, activo, calidad);
    }
}
