public class Personaje implements ElementoDinamico, Destruible {
    private String nombre;
    private int vida;
    private int posicionX;
    private int posicionY;

    public Personaje(String nombre, int vida, int posicionX, int posicionY) {
        this.nombre = nombre;
        this.vida = vida;
        this.posicionX = posicionX;
        this.posicionY = posicionY;
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getPosicionX() { return posicionX; }
    public int getPosicionY() { return posicionY; }

    public void setPosicionX(int x) { this.posicionX = x; }
    public void setPosicionY(int y) { this.posicionY = y; }

    public void recibirDaño(int daño) {
        this.vida -= daño;
        System.out.println(this.nombre + " ha recibido " + daño + " puntos de daño. Vida restante: " + this.vida);

        // Si la vida cae a 0 o menos, el personaje se destruye
        if (this.vida <= 0) {
            this.vida = 0; // Opcional: para que no muestre vida en números negativos
            this.destruye();
        }
    }

    @Override
    public void destruye() {
        System.out.println("¡" + this.nombre + " ha perdido toda su vida y ha sido destruido (Game Over)!");
    }

    @Override

    public void mover(String direccion, int distancia) {
        // Convertimos a minúsculas para evitar errores si el usuario escribe "Norte" o "norte"
        switch (direccion.toLowerCase()) {
            case "norte":
                this.posicionY += distancia;
                break;
            case "sur":
                this.posicionY -= distancia;
                break;
            case "este":
                this.posicionX += distancia;
                break;
            case "oeste":
                this.posicionX -= distancia;
                break;
            default:
                System.out.println("Dirección desconocida. Te quedas en tu lugar.");
                return; // Salimos del método si la dirección no existe
        }
        System.out.println("Te has movido al " + direccion + ". Nueva posición: (" + this.posicionX + ", " + this.posicionY + ")");
    }

}