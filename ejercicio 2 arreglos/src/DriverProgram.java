import java.util.Scanner;

/**
 * Clase DriverProgram - Programa principal del sistema de torneo de videojuegos
 * Gestiona la interfaz con el usuario y las operaciones del torneo
 */
public class DriverProgram {
    private static Jugador jugadorActivo;
    private static Scanner scanner;
    
    /**
     * Método main - Punto de entrada de la aplicación
     */
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        jugadorActivo = null;
        
        System.out.println("================================================");
        System.out.println("  TORNEO UNIVERSITARIO DE VIDEOJUEGOS - UVG");
        System.out.println("================================================\n");
        
        boolean salir = false;
        
        while (!salir) {
            mostrarMenu();
            int opcion = obtenerOpcion();
            
            switch (opcion) {
                case 1:
                    crearNuevoJugador();
                    break;
                case 2:
                    registrarNuevaPartida();
                    break;
                case 3:
                    consultarPuntajes();
                    break;
                case 4:
                    consultarUnaPartida();
                    break;
                case 5:
                    modificarPuntaje();
                    break;
                case 6:
                    mostrarPromedio();
                    break;
                case 7:
                    mostrarMejorYPeorPuntaje();
                    break;
                case 8:
                    consultarPartidasDisponibles();
                    break;
                case 9:
                    salir = true;
                    System.out.println("\n¡Gracias por usar el sistema! Hasta luego.");
                    break;
                default:
                    System.out.println("\n⚠️  Opción inválida. Intente nuevamente.\n");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Muestra el menú principal de opciones
     */
    private static void mostrarMenu() {
        System.out.println("\n========== MENÚ PRINCIPAL ==========");
        if (jugadorActivo != null) {
            System.out.println("Jugador actual: " + jugadorActivo.getNombre() + 
                             " (" + jugadorActivo.getNickname() + ")");
        } else {
            System.out.println("⚠️  No hay jugador activo");
        }
        System.out.println("====================================");
        System.out.println("1. Nuevo jugador");
        System.out.println("2. Registrar nueva partida");
        System.out.println("3. Consultar puntajes");
        System.out.println("4. Consultar una partida");
        System.out.println("5. Modificar puntaje");
        System.out.println("6. Mostrar promedio");
        System.out.println("7. Mostrar mejor y peor puntaje");
        System.out.println("8. Consultar partidas disponibles");
        System.out.println("9. Salir");
        System.out.println("====================================");
    }
    
    /**
     * Obtiene la opción del usuario con validación
     */
    private static int obtenerOpcion() {
        System.out.print("Seleccione una opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Opción 1: Crear un nuevo jugador
     */
    private static void crearNuevoJugador() {
        System.out.println("\n========== NUEVO JUGADOR ==========");
        
        System.out.print("Ingrese el nombre del jugador: ");
        String nombre = scanner.nextLine().trim();
        
        System.out.print("Ingrese el nickname del jugador: ");
        String nickname = scanner.nextLine().trim();
        
        System.out.print("Ingrese la edad del jugador: ");
        int edad;
        try {
            edad = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Edad inválida.");
            return;
        }
        
        jugadorActivo = new Jugador(nombre, nickname, edad);
        System.out.println("✅ Jugador creado exitosamente: " + jugadorActivo.toString());
        System.out.println("El jugador comienza sin partidas registradas.\n");
    }
    
    /**
     * Opción 2: Registrar nueva partida
     */
    private static void registrarNuevaPartida() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== REGISTRAR NUEVA PARTIDA ==========");
        System.out.print("Ingrese el puntaje obtenido (0-100): ");
        int puntaje;
        try {
            puntaje = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Puntaje inválido.");
            return;
        }
        
        if (jugadorActivo.registrarPartida(puntaje)) {
            System.out.println("✅ Partida registrada exitosamente.");
            System.out.println("   Partida #" + jugadorActivo.getCantidadPartidas() + 
                             " - Puntaje: " + puntaje + " puntos");
        } else {
            if (jugadorActivo.getCantidadPartidas() >= 10) {
                System.out.println("❌ No se puede registrar más partidas. " +
                                 "El jugador ha alcanzado el máximo de 10 partidas.");
            } else {
                System.out.println("❌ El puntaje debe estar entre 0 y 100 puntos.");
            }
        }
        System.out.println();
    }
    
    /**
     * Opción 3: Consultar todos los puntajes
     */
    private static void consultarPuntajes() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== CONSULTAR PUNTAJES ==========");
        
        if (jugadorActivo.getCantidadPartidas() == 0) {
            System.out.println("⚠️  El jugador no tiene partidas registradas aún.");
        } else {
            int[] puntajes = jugadorActivo.obtenerTodosPuntajes();
            System.out.println("Puntajes registrados de " + jugadorActivo.getNickname() + ":");
            for (int i = 0; i < jugadorActivo.getCantidadPartidas(); i++) {
                System.out.println("  Partida " + (i + 1) + ": " + puntajes[i] + " puntos");
            }
        }
        System.out.println();
    }
    
    /**
     * Opción 4: Consultar puntaje de una partida específica
     */
    private static void consultarUnaPartida() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== CONSULTAR UNA PARTIDA ==========");
        System.out.print("Ingrese el número de partida (1-" + 
                        jugadorActivo.getCantidadPartidas() + "): ");
        
        int numeroPartida;
        try {
            numeroPartida = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Número de partida inválido.");
            return;
        }
        
        int puntaje = jugadorActivo.consultarPuntaje(numeroPartida);
        if (puntaje == -1) {
            System.out.println("❌ La partida #" + numeroPartida + 
                             " no existe o no ha sido registrada.");
        } else {
            System.out.println("✅ Partida #" + numeroPartida + 
                             ": " + puntaje + " puntos");
        }
        System.out.println();
    }
    
    /**
     * Opción 5: Modificar puntaje de una partida
     */
    private static void modificarPuntaje() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== MODIFICAR PUNTAJE ==========");
        System.out.print("Ingrese el número de partida a modificar (1-" + 
                        jugadorActivo.getCantidadPartidas() + "): ");
        
        int numeroPartida;
        try {
            numeroPartida = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Número de partida inválido.");
            return;
        }
        
        int puntajeActual = jugadorActivo.consultarPuntaje(numeroPartida);
        if (puntajeActual == -1) {
            System.out.println("❌ La partida #" + numeroPartida + 
                             " no existe o no ha sido registrada.");
            System.out.println();
            return;
        }
        
        System.out.println("Puntaje actual: " + puntajeActual + " puntos");
        System.out.print("Ingrese el nuevo puntaje (0-100): ");
        int nuevoPuntaje;
        try {
            nuevoPuntaje = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Puntaje inválido.");
            return;
        }
        
        if (jugadorActivo.modificarPuntaje(numeroPartida, nuevoPuntaje)) {
            System.out.println("✅ Puntaje modificado exitosamente.");
            System.out.println("   Partida #" + numeroPartida + 
                             ": " + puntajeActual + " → " + nuevoPuntaje + " puntos");
        } else {
            System.out.println("❌ El nuevo puntaje debe estar entre 0 y 100 puntos.");
        }
        System.out.println();
    }
    
    /**
     * Opción 6: Mostrar promedio de puntajes
     */
    private static void mostrarPromedio() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== PROMEDIO DE PUNTAJES ==========");
        
        if (jugadorActivo.getCantidadPartidas() == 0) {
            System.out.println("⚠️  El jugador no tiene partidas registradas aún.");
        } else {
            double promedio = jugadorActivo.calcularPromedio();
            System.out.println("Jugador: " + jugadorActivo.getNickname());
            System.out.println("Partidas jugadas: " + jugadorActivo.getCantidadPartidas());
            System.out.printf("Promedio de puntajes: %.2f puntos\n", promedio);
        }
        System.out.println();
    }
    
    /**
     * Opción 7: Mostrar mejor y peor puntaje
     */
    private static void mostrarMejorYPeorPuntaje() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== MEJOR Y PEOR PUNTAJE ==========");
        
        if (jugadorActivo.getCantidadPartidas() == 0) {
            System.out.println("⚠️  El jugador no tiene partidas registradas aún.");
        } else {
            int mejor = jugadorActivo.obtenerMejorPuntaje();
            int peor = jugadorActivo.obtenerPeorPuntaje();
            
            System.out.println("Jugador: " + jugadorActivo.getNickname());
            System.out.println("Mejor puntaje: " + mejor + " puntos 🏆");
            System.out.println("Peor puntaje: " + peor + " puntos");
        }
        System.out.println();
    }
    
    /**
     * Opción 8: Consultar partidas disponibles
     */
    private static void consultarPartidasDisponibles() {
        if (!verificarJugadorActivo()) {
            return;
        }
        
        System.out.println("\n========== PARTIDAS DISPONIBLES ==========");
        System.out.println("Jugador: " + jugadorActivo.getNickname());
        System.out.println("Partidas jugadas: " + jugadorActivo.getCantidadPartidas() + " / 10");
        System.out.println("Partidas disponibles: " + jugadorActivo.getPartidasDisponibles());
        
        // Mostrar barra de progreso
        int jugadas = jugadorActivo.getCantidadPartidas();
        System.out.print("Progreso: [");
        for (int i = 0; i < 10; i++) {
            if (i < jugadas) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("] " + (jugadas * 10) + "%");
        System.out.println();
    }
    
    /**
     * Verifica si hay un jugador activo
     * @return true si hay jugador activo, false en caso contrario
     */
    private static boolean verificarJugadorActivo() {
        if (jugadorActivo == null) {
            System.out.println("\n❌ Debe crear un jugador primero.");
            System.out.println("   Seleccione la opción 1 para crear un nuevo jugador.\n");
            return false;
        }
        return true;
    }
}
