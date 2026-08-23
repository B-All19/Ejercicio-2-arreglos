/**
 * Clase Jugador - Representa un jugador del torneo universitario de videojuegos
 * Almacena la información personal del jugador y sus puntajes obtenidos en las partidas
 */
public class Jugador {
    // Atributos privados
    private String nombre;
    private String nickname;
    private int edad;
    private int[] puntajes;
    private int cantidadPartidas;
    
    private static final int MAX_PARTIDAS = 10;
    private static final int MIN_PUNTAJE = 0;
    private static final int MAX_PUNTAJE = 100;
    
    /**
     * Constructor de la clase Jugador
     * @param nombre Nombre completo del jugador
     * @param nickname Nombre de usuario del jugador
     * @param edad Edad del jugador
     */
    public Jugador(String nombre, String nickname, int edad) {
        this.nombre = nombre;
        this.nickname = nickname;
        this.edad = edad;
        this.puntajes = new int[MAX_PARTIDAS];
        this.cantidadPartidas = 0;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNickname() {
        return nickname;
    }
    
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    /**
     * Obtiene la cantidad de partidas jugadas
     * @return Cantidad de partidas registradas
     */
    public int getCantidadPartidas() {
        return cantidadPartidas;
    }
    
    /**
     * Obtiene la cantidad de partidas disponibles
     * @return Partidas disponibles (MAX_PARTIDAS - cantidadPartidas)
     */
    public int getPartidasDisponibles() {
        return MAX_PARTIDAS - cantidadPartidas;
    }
    
    /**
     * Registra un nuevo puntaje en la siguiente posición disponible del arreglo
     * Valida que el puntaje esté entre 0 y 100, y que exista espacio disponible
     * @param puntaje Puntaje a registrar (0-100)
     * @return true si se registró correctamente, false si hay error
     */
    public boolean registrarPartida(int puntaje) {
        // Validar que el puntaje esté en rango
        if (puntaje < MIN_PUNTAJE || puntaje > MAX_PUNTAJE) {
            return false;
        }
        
        // Validar que exista espacio disponible
        if (cantidadPartidas >= MAX_PARTIDAS) {
            return false;
        }
        
        // Almacenar el puntaje en la siguiente posición disponible
        puntajes[cantidadPartidas] = puntaje;
        cantidadPartidas++;
        return true;
    }
    
    /**
     * Consulta el puntaje de una partida específica
     * @param numeroPartida Número de partida (1-10)
     * @return Puntaje de la partida o -1 si es inválida
     */
    public int consultarPuntaje(int numeroPartida) {
        // Validar que el número de partida sea válido
        if (numeroPartida < 1 || numeroPartida > cantidadPartidas) {
            return -1;
        }
        
        // Los índices comienzan en 0, pero las partidas en 1
        return puntajes[numeroPartida - 1];
    }
    
    /**
     * Modifica el puntaje de una partida previamente registrada
     * @param numeroPartida Número de partida a modificar (1-10)
     * @param nuevoPuntaje Nuevo puntaje (0-100)
     * @return true si se modificó correctamente, false si hay error
     */
    public boolean modificarPuntaje(int numeroPartida, int nuevoPuntaje) {
        // Validar que el nuevo puntaje esté en rango
        if (nuevoPuntaje < MIN_PUNTAJE || nuevoPuntaje > MAX_PUNTAJE) {
            return false;
        }
        
        // Validar que el número de partida sea válido
        if (numeroPartida < 1 || numeroPartida > cantidadPartidas) {
            return false;
        }
        
        // Modificar el puntaje
        puntajes[numeroPartida - 1] = nuevoPuntaje;
        return true;
    }
    
    /**
     * Calcula el promedio de los puntajes registrados
     * Considera solo las partidas que han sido registradas
     * @return Promedio de puntajes
     */
    public double calcularPromedio() {
        if (cantidadPartidas == 0) {
            return 0.0;
        }
        
        int suma = 0;
        for (int i = 0; i < cantidadPartidas; i++) {
            suma += puntajes[i];
        }
        
        return (double) suma / cantidadPartidas;
    }
    
    /**
     * Obtiene el puntaje más alto registrado
     * @return Puntaje máximo o -1 si no hay partidas
     */
    public int obtenerMejorPuntaje() {
        if (cantidadPartidas == 0) {
            return -1;
        }
        
        int mayor = puntajes[0];
        for (int i = 1; i < cantidadPartidas; i++) {
            if (puntajes[i] > mayor) {
                mayor = puntajes[i];
            }
        }
        
        return mayor;
    }
    
    /**
     * Obtiene el puntaje más bajo registrado
     * @return Puntaje mínimo o -1 si no hay partidas
     */
    public int obtenerPeorPuntaje() {
        if (cantidadPartidas == 0) {
            return -1;
        }
        
        int menor = puntajes[0];
        for (int i = 1; i < cantidadPartidas; i++) {
            if (puntajes[i] < menor) {
                menor = puntajes[i];
            }
        }
        
        return menor;
    }
    
    /**
     * Obtiene todos los puntajes registrados hasta el momento
     * @return Arreglo con los puntajes registrados
     */
    public int[] obtenerTodosPuntajes() {
        int[] resultado = new int[cantidadPartidas];
        for (int i = 0; i < cantidadPartidas; i++) {
            resultado[i] = puntajes[i];
        }
        return resultado;
    }
    
    /**
     * Muestra la información del jugador
     */
    @Override
    public String toString() {
        return "Jugador: " + nombre + " (" + nickname + "), Edad: " + edad;
    }
}
