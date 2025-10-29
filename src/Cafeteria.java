import java.util.ArrayList;

public class Cafeteria extends Thread {

    private String nombre;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Camarero> listaCamareros;
    private ArrayList<Cliente> colaClientes = new ArrayList<>();
    private boolean abierta = true;

    public Cafeteria(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        System.out.println("Se abrió " + getNombre() + ", bienvenidos parceros ☕");

        // Se prenden los hilos de los camareros
        for (Camarero camarero : listaCamareros) {
            camarero.start();
        }

        // Se prenden los hilos de los clientes
        for (Cliente cliente : listaClientes) {
            cliente.start();
        }

        // Esperamos a que todos los clientes terminen
        for (Cliente c : listaClientes) {
            try {
                c.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Cuando ya no queda ni un cliente se cierra la vuelta
        System.out.println("\nTodos los clientes se fueron, hora de cerrar " + getNombre());

        // Se marca la cafetería como cerrada
        abierta = false;
    }

    // Los clientes llegan a la cola
    public void agregarClienteCola(Cliente cliente) {
        colaClientes.add(cliente);
        System.out.println("COLA: " + cliente.getNombre() + " se puso en la fila. Hay " + colaClientes.size() + " esperando.");
    }

    // Los camareros recogen clientes de la cola
    public Cliente tomarProximoCliente() {
        if (!colaClientes.isEmpty()) {
            return colaClientes.removeFirst();
        }
        return null;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public void setListaCamareros(ArrayList<Camarero> listaCamareros) {
        this.listaCamareros = listaCamareros;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
