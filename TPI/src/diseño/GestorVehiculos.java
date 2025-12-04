package diseño;
import java.util.ArrayList; //Importa la clase ArrayList de la biblioteca de Java.
import java.util.List; //mporta la interfaz List (la abstracción de la lista).

public class GestorVehiculos<T> {  //Define la clase, <T> indica que es genérica.
    private List<T> ListaVehiculos;  //Declara una lista privada que guardará objetos de tipo T 

    public GestorVehiculos() {  //constructor para iniciar el arraylist
        this.ListaVehiculos = new ArrayList<>();  //inicializar la lista con un arraylist
    }

    public void agregarVehiculo (T vehiculo) {   ///metodo para agregar vehiculo que recibe objeto generico T
        if (vehiculo != null && !this.ListaVehiculos.contains(vehiculo)) { //valida que el objeto no sea nulo antes de agregarlo y evita duplicados
            this.ListaVehiculos.add(vehiculo); //si no es nulo, lo agrega a la colección
            System.out.println("Vehiculo agregado correctamente"); //confirma por consola
        }
    }

    // Metodo auxiliar para la carga desde persistencia (sin mensajes)
    public void agregarVehiculoSinMsj(T vehiculo) { //Método auxiliar idéntico al anterior pero sin print.
        if (vehiculo != null && !this.ListaVehiculos.contains(vehiculo)) { //valida nulo y evita duplicados
            this.ListaVehiculos.add(vehiculo); //agrega objeto a la lista
        }
    }

   public void mostrarVehiculos() {  //metodo para listar el contenido de la lista
    if (ListaVehiculos.isEmpty()) {  //verifica si esta vacia
        System.out.println("No hay vehiculos"); //avisa por consola que esta vacía
        return; //termina la ejecucion del metodo (si esta vacía)
    }
    System.out.println("Lista de vehiculos, existen " + ListaVehiculos.size() + " unidades."); //muestra el titulo y la cantidad total
    for (T Vehiculo : ListaVehiculos) { //recorre cada elemento de la lista
        System.out.println("-" + Vehiculo); //imprime el objeto llamadndo a toString()
    }
   }

   public List<T> getListaVehiculos() { //getter para obtener la lista completa
    return ListaVehiculos; //devuelve la referencia a la lista
   }


    // Método para obtener un vehículo por su índice
    public T obtenerVehiculo(int indice) {
        if (indice >= 0 && indice < ListaVehiculos.size()) {
            return ListaVehiculos.get(indice);
        }
        return null;
    }

    // Método para eliminar un vehículo 
    public void eliminarVehiculo(T vehiculo) {
        if (this.ListaVehiculos.remove(vehiculo)) {
            System.out.println("El vehículo ha sido eliminado de la lista (VENDIDO).");
        } else {
            System.out.println("No se pudo encontrar el vehículo para eliminar.");
        }
    }
}
