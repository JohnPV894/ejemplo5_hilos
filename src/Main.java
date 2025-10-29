import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Creando la cafetería
        Cafeteria cafeteria = new Cafeteria("Cafetería Colombiana");

        // Definimos cuánta paciencia mínima tiene cada cliente
        final int pacienciaMinima = 5000; // 5 segundos mínimo de aguante

        // Se arma la lista de clientes que van llegando
        ArrayList<Cliente> listaClientes = new ArrayList<>(Arrays.asList(
                new Cliente("John", pacienciaMinima, cafeteria),
                new Cliente("Rafa", pacienciaMinima, cafeteria),
                new Cliente("Johny", pacienciaMinima, cafeteria),
                new Cliente("Roberto", pacienciaMinima, cafeteria),
                new Cliente("Jose", pacienciaMinima, cafeteria),
                new Cliente("Randy", pacienciaMinima, cafeteria),
                new Cliente("Joel", pacienciaMinima, cafeteria),
                new Cliente("Ricardo", pacienciaMinima, cafeteria),
                new Cliente("Johana", pacienciaMinima, cafeteria),
                new Cliente("Ronaldinho", pacienciaMinima, cafeteria)
        ));

        // Camareros
        ArrayList<Camarero> listaCamareros = new ArrayList<>(Arrays.asList(
                new Camarero("Camilo", cafeteria),
                new Camarero("Camila", cafeteria),
                new Camarero("Carlos", cafeteria)
        ));

        // Se asignan las listas a la cafetería
        cafeteria.setListaClientes(listaClientes);
        cafeteria.setListaCamareros(listaCamareros);

        cafeteria.start();
    }
}
