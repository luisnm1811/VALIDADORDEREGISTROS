public class ValidadorRegistros {
    private final RegistroSensor[] registros;
    private int cantidad;

    public ValidadorRegistros(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("La capacidad debe ser positiva.");
        registros = new RegistroSensor[capacidad];
        cantidad = 0;
    }

    public int getCantidad() { return cantidad; }
    public int getCapacidad() { return registros.length; }

    public boolean agregar(RegistroSensor registro) {
        if (registro == null) throw new IllegalArgumentException("El registro no puede ser null.");
        if (cantidad == registros.length || existeId(registro.getId())) return false;
        registros[cantidad++] = registro;
        return true;
    }

    public boolean existeId(int id) {
        for (int i = 0; i < cantidad; i++)
            if (registros[i].getId() == id) return true;
        return false;
    }

    public RegistroSensor buscarPorId(int id) {
        for (int i = 0; i < cantidad; i++)
            if (registros[i].getId() == id) return registros[i];
        return null;
    }

    public void mostrarTodos() {
        if (cantidad == 0) {
            System.out.println("No hay registros almacenados.");
            return;
        }
        for (int i = 0; i < cantidad; i++)
            System.out.println((i + 1) + ". " + registros[i]);
    }

    public double calcularPromedioTemperatura() {
        if (cantidad == 0) throw new IllegalStateException("No hay registros para calcular promedio.");
        double suma = 0;
        for (int i = 0; i < cantidad; i++) suma += registros[i].getTemperatura();
        return suma / cantidad;
    }

    public boolean eliminarPorId(int id) {
        for (int i = 0; i < cantidad; i++) {
            if (registros[i].getId() == id) {
                for (int j = i; j < cantidad - 1; j++) registros[j] = registros[j + 1];
                registros[--cantidad] = null;
                return true;
            }
        }
        return false;
    }
}
