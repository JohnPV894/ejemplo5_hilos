public class Camarero extends Thread {

    private String nombre;
    private Cafeteria cafeteria;

    public Camarero(String nombre, Cafeteria cafeteria) {
        this.nombre = nombre;
        this.cafeteria = cafeteria;
    }

    @Override
    public void run() {
        System.out.println("Camarero " + nombre + " llegó a trabajar, bien firme.");

        while (cafeteria.estaAbierta()) {
            Cliente cliente = cafeteria.tomarProximoCliente();

            if (cliente != null) {
                if (cliente.sigueEsperando()) {
                    prepararCafe(cliente);
                } else {
                    System.out.println("Camarero " + nombre + ": " + cliente.getNombre() + " ya se fue, ni modo.");
                }
            } else {
                // Si no hay nadie, el camarero se toma un descanso corto
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("Camarero " + getNombre() + " se fue pa' la casa, se acabó la jornada.");
    }

    // Acá el parcero prepara el café del cliente
    private void prepararCafe(Cliente cliente) {
        long tiempo = (long) (Math.random() * 10000) + 4000; // entre 4 y 14 segundos
        System.out.println(getNombre() + " está preparando el café de " + cliente.getNombre() + " (tardará " + tiempo + "ms)");

        try {
            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Ya quedó el café, se lo entregamos al cliente
        cliente.servirCafe(tiempo);
        System.out.println(nombre + " le entregó el café a " + cliente.getNombre());
    }

    public String getNombre() {
        return nombre;
    }
}
