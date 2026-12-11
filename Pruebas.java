public class Pruebas {
    private static int aprobadas = 0;
    private static int total = 0;

    public static void main(String[] args) {
        ValidadorRegistros v = new ValidadorRegistros(2);
        verificar(v.getCantidad() == 0, "Contenedor inicialmente vacío");

        RegistroSensor r = new RegistroSensor(1, "2026-12-10T10:30:00",
                "Nicolás Romero", 23.5, 45.0, true, 'A');
        verificar(v.agregar(r), "Registro válido");
        verificar(!v.agregar(r), "ID duplicado");
        verificar(v.buscarPorId(1) != null, "Búsqueda existente");
        verificar(v.buscarPorId(99) == null, "Búsqueda inexistente");
        verificar(Math.abs(v.calcularPromedioTemperatura() - 23.5) < 0.0001, "Promedio");
        verificar(v.eliminarPorId(1), "Eliminar existente");
        verificar(v.getCantidad() == 0, "Cantidad después de eliminar");

        probarInvalido(() -> new RegistroSensor(2, "2026-12-10T10:30:00", "Parque", 120, 50, true, 'A'), "Temperatura fuera de rango");
        probarInvalido(() -> new RegistroSensor(2, "2026-12-10T10:30:00", "Parque", 20, 150, true, 'A'), "Humedad fuera de rango");
        probarInvalido(() -> new RegistroSensor(2, "10/12/2026", "Parque", 20, 50, true, 'A'), "Fecha inválida");
        probarInvalido(() -> new RegistroSensor(2, "2026-12-10T10:30:00", " ", 20, 50, true, 'A'), "Ubicación vacía");
        probarInvalido(() -> new RegistroSensor(0, "2026-12-10T10:30:00", "Parque", 20, 50, true, 'A'), "ID no positivo");

        System.out.println("Pruebas aprobadas: " + aprobadas + " de " + total);
        if (aprobadas != total) throw new AssertionError("Fallaron pruebas.");
    }

    private static void verificar(boolean condicion, String nombre) {
        total++;
        if (condicion) aprobadas++;
        else System.out.println("FALLÓ: " + nombre);
    }

    private static void probarInvalido(Runnable accion, String nombre) {
        boolean rechazo = false;
        try { accion.run(); }
        catch (IllegalArgumentException ex) { rechazo = true; }
        verificar(rechazo, nombre);
    }
}
