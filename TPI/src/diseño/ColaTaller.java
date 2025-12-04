package diseño;
import java.util.LinkedList;  //importar lista enlazada
import java.util.Queue;  //importa la interfaz cola (queue) de java

import negocio.IServicioVehiculoUsado;

public class ColaTaller {   //definición de la clase
    private Queue <IServicioVehiculoUsado> colaEspera;  //Declara una colección tipo Cola (Queue) que solo acepta objetos                                                 
    public ColaTaller() {  //constructor de la clase   //que cumplan el contrato de la interfaz IServicioVehiculoUsado.
        this.colaEspera = new LinkedList<>();    //Inicializa la cola usando LinkedList (que implementa Queue). Funciona como FIFO (First-In, First-Out).       
    }

    public void añadirVehiculo (IServicioVehiculoUsado vehiculo) {                   //metodo para agregar vehiculos a la cola recibiendo la interfaz,
        if (vehiculo != null) { //validacion para saber si la lista no esta vacia   // permite polimorfismo al aceptar cualquier herencia de la clase vehiculo
            colaEspera.add(vehiculo);  //agrega el vehiculo al final de la cola 
            System.out.println(vehiculo + " añadido a la cola del taller");  //mustra por pantalla que se añadio
        }
    }

        public IServicioVehiculoUsado procesarProximo() throws ListaVaciaException {  //metodo para atender el sig vehiculo, puede lanzar exepcion propia 
            IServicioVehiculoUsado vehiculo = colaEspera.poll();  //Recupera y elimina el primer elemento (cabeza) de la cola. Retorna null si está vacía.

            if (vehiculo == null) {  //verifica si la cola estaba vacia 
                throw new ListaVaciaException();  //lanza exepcion propia, detiene la ejecucion del metoodo 
            }

            System.out.println("Servicio técnico para: " + vehiculo.toString());  //muestra que el vehiculo esta siendo atendido
            vehiculo.realizarMantenimientoPreventivo();  //ejecuta el  metodo de la interfaz implementado en la clas vehiculo
            vehiculo.lavado(); //ejecuta el lavado
            System.out.println("Servicio técnico finalizado");

            return vehiculo;  ///devuelve el vehiculo que fue procesado 
        }

        public boolean estaVacia() {  //Método auxiliar para consultar el estado de la cola sin modificarla.
            return colaEspera.isEmpty();
        }

        public IServicioVehiculoUsado verProximo() {  //Método para ver quién es el siguiente sin sacarlo de la cola
            return colaEspera.peek();
        }
    
}
