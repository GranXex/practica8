import java.util.Scanner;

public class Main {
    // Colores para la consola
    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_CYAN = "\u001B[36m";
    private static final String ANSI_RESET = "\u001B[0m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(ANSI_CYAN + "========================================" + ANSI_RESET);
        System.out.println(ANSI_CYAN + "        BIENVENIDO AL VIDEOJUEGO        " + ANSI_RESET);
        System.out.println(ANSI_CYAN + "========================================" + ANSI_RESET);

        System.out.println(ANSI_BLUE + "\nIngresa tu nombre:" + ANSI_RESET);
        String nombreJugador = scanner.nextLine();

        // Preparación del nivel y elementos
        Inventario inventarioNivel = new Inventario(10);
        Nivel nivel = new Nivel("El Bosque Oscuro", 1, "Media", inventarioNivel);
        Personaje heroe = new Personaje(nombreJugador, 100, 0, 0);

        // --- SOLUCIÓN: Agregar los elementos al nivel ---
        nivel.agregarElementoDinamico(heroe);

        // Vamos a agregar un elemento extra para ver cómo se mueve aleatoriamente
        Utileria murcielago = new Utileria("Murciélago Molesto", "Vuela por ahí", 5, 5);
        nivel.agregarElementoDinamico(murcielago);
        // ------------------------------------------------

        // Agregamos algunos elementos de prueba
        Arma espada = new Arma("Espada de Hierro", 25, 1.5);
        inventarioNivel.agregarItem(espada);
        nivel.agregarObstaculo(new Obstaculo("Trampa de Fuego", 40, 5, 5));

        System.out.println(ANSI_GREEN + "\n¡Nivel cargado! Tu aventura comienza..." + ANSI_RESET);

        // --- GAME LOOP ---
        boolean jugando = true;

        while (jugando && heroe.getVida() > 0) {
            System.out.println(ANSI_YELLOW + "\n--- TU TURNO ---" + ANSI_RESET);
            System.out.println("Vida: " + heroe.getVida() + " | Posición: (" + heroe.getPosicionX() + ", " + heroe.getPosicionY() + ")");
            System.out.println("1. Moverse manualmente");
            System.out.println("2. Ver Inventario");
            System.out.println("3. Pasar turno (Mover TODOS los elementos aleatoriamente)");
            System.out.println("4. Salir del juego");
            System.out.print("Elige una acción (1-4): ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("¿Hacia dónde? (Norte, Sur, Este, Oeste): ");
                    String dir = scanner.nextLine();
                    System.out.print("¿Cuántos pasos? (Ej: 1, 2, 3): ");
                    try {
                        int dist = Integer.parseInt(scanner.nextLine());
                        heroe.mover(dir, dist);
                    } catch (NumberFormatException e) {
                        System.out.println(ANSI_RED + "Por favor, ingresa un número válido para los pasos." + ANSI_RESET);
                    }
                    break;

                case "2":
                    inventarioNivel.listarItems();
                    break;

                case "3":
                    System.out.println(ANSI_CYAN + "El mundo a tu alrededor se mueve..." + ANSI_RESET);
                    nivel.moverElementosDinamicos(); // Esto ahora moverá al héroe y al murciélago al azar
                    break;

                case "4":
                    System.out.println("Saliendo del juego... ¡Hasta la próxima!");
                    jugando = false;
                    break;

                default:
                    System.out.println(ANSI_RED + "Opción no válida. Intenta de nuevo." + ANSI_RESET);
                    break;
            }
        }

        if (heroe.getVida() <= 0) {
            System.out.println(ANSI_RED + "\n=== GAME OVER ===" + ANSI_RESET);
        }

        scanner.close();
    }
}