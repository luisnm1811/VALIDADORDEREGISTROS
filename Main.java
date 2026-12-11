import java.util.Scanner;

public class Main {
    private static final Scanner entrada = new Scanner(System.in);
    private static final ValidadorRegistros contenedor = new ValidadorRegistros(100);

    public static void main(String[] args) {
        int opcion;
        do {
            menu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> registrar();
                case 2 -> contenedor.mostrarTodos();
                case 3 -> buscar();
                case 4 -> eliminar();
                case 5 -> promedio();
                case 0 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        entrada.close();
    }

    private static void menu() {
        System.out.println("=== VALIDADOR DE REGISTROS AMBIENTALES ===");
        System.out.println("1. Registrar lectura");
        System.out.println("2. Mostrar Registros");
        System.out.println("3. Buscar por ID");
        System.out.println("4. Eliminar por ID");
        System.out.println("5. Promedio de temperatura");
        System.out.println("0. Salir");
    }

    private static void registrar() {
        try {
            int id = leerEntero("ID positivo: ");
            System.out.print("Fecha/hora (yyyy-MM-ddTHH:mm:ss): ");
            String fecha = entrada.nextLine();
            System.out.print("Ubicación: ");
            String ubicacion = entrada.nextLine();
            double temperatura = leerDouble("Temperatura (-50 a 80 °C): ");
            double humedad = leerDouble("Humedad (0 a 100 %): ");
            boolean activo = leerBoolean("¿Activo? (s/n): ");
            char calidad = leerCalidad("Calidad (A/B/C): ");
            RegistroSensor r = new RegistroSensor(id, fecha, ubicacion, temperatura, humedad, activo, calidad);
            System.out.println(contenedor.agregar(r)
                    ? "Registro almacenado." : "No se agregó: ID duplicado o capacidad completa.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Registro rechazado: " + ex.getMessage());
        }
    }

    private static void buscar() {
        RegistroSensor r = contenedor.buscarPorId(leerEntero("ID a buscar: "));
        System.out.println(r == null ? "No existe ese ID." : r.toString());
    }

    private static void eliminar() {
        System.out.println(contenedor.eliminarPorId(leerEntero("ID a eliminar: "))
                ? "Registro eliminado." : "No se encontró ese ID.");
    }

    private static void promedio() {
        try {
            System.out.printf("Promedio de temperatura: %.2f °C%n", contenedor.calcularPromedioTemperatura());
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double n = Double.parseDouble(entrada.nextLine().trim());
                if (Double.isFinite(n)) return n;
                System.out.println("El número debe ser finito.");
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un decimal válido.");
            }
        }
    }

    private static boolean leerBoolean(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String s = entrada.nextLine().trim().toLowerCase();
            if (s.equals("s") || s.equals("si")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Responda s/n.");
        }
    }

    private static char leerCalidad(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String s = entrada.nextLine().trim().toUpperCase();
            if (s.length() == 1 && "ABC".contains(s)) return s.charAt(0);
            System.out.println("Use A, B o C.");
        }
    }
}
