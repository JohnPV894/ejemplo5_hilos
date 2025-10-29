public class Cliente extends Thread {

    private String nombre;
    private long paciencia;
    private Cafeteria cafeteria;
    private boolean atendido = false;
    private long tiempoPreparacion = 0;

    public Cliente(String nombre, int pacienciaMinima, Cafeteria cafeteria) {
        this.nombre = nombre;
        this.cafeteria = cafeteria;
        this.paciencia = (long) (Math.random() * 10000) + pacienciaMinima;
    }

    @Override
    public void run() {
        try {
            // El cliente se demora un poquito en llegar
            Thread.sleep((long) (Math.random() * 3000));
            System.out.println(nombre + " llegó con paciencia de " + paciencia + "ms");

            cafeteria.agregarClienteCola(this);

            // Guardamos cuándo empezó a esperar
            long inicio = System.currentTimeMillis();

            // Este bucle es como si el cliente estuviera mirando el reloj, esperando el café
            while (!atendido && System.currentTimeMillis() - inicio < paciencia) {
                Thread.sleep(200); // cada 200ms revisa si ya le sirvieron
            }

            if (atendido) {
                System.out.println("BIEN " + nombre + " recibió su café (tardó " + tiempoPreparacion + "ms)");
            } else {
                System.out.println("MAL " + nombre + " se aburrió y se fue sin café");
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Cuando el camarero le sirve el café
    public void servirCafe(long tiempo) {
        atendido = true;
        tiempoPreparacion = tiempo;
    }

    // El camarero revisa si todavía lo puede atender
    public boolean sigueEsperando() {
        return !atendido;
    }

    public String getNombre() {
        return nombre;
    }
}
