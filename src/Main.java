import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Creamos el hashmap
        Map<String, Integer> paginasVisitadas = new HashMap<>();
        boolean programa = true;
        String nombre;

        while (programa) {

//Pedimos el nombre de la web que se quiera añadir
            System.out.println("Dime el nombre de la web que quieres añadir (fin para salir)");
            nombre = sc.nextLine();

//Aqui comprobamos que si ya existe la pagina le añadiremos un valor de visita
            if (paginasVisitadas.containsKey(nombre)) {
                System.out.println("Ya existe esa pagina, se va a añadir un valor de visita");
                paginasVisitadas.put(nombre, paginasVisitadas.get(nombre) + 1);
                //Aquí comprobamos que si se pone fin que el programa acabe y que muestre todas las webs
            } else if (nombre.equalsIgnoreCase("fin")) {
                programa = false;
                for (var entrada : paginasVisitadas.entrySet()) {
                    System.out.println("Clave: " + entrada.getKey() + ", Valor: " +
                            entrada.getValue());
                }
                //Y por último ponemos que si la web no existe y no se ha puesto fin que se añada la página
            } else {
                paginasVisitadas.put(nombre, 1);
                System.out.println("Se ha añadido la pagina: " + nombre + " "+paginasVisitadas.get(nombre));
            }


        }
    }
}

