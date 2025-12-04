package diseño;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import negocio.Automovil;
import negocio.Camioneta;
import negocio.Color;
import negocio.IServicioVehiculoUsado;
import negocio.Motocicleta;
import negocio.TipoCarroceria;
import negocio.TipoMotocicleta;
import negocio.Vehiculo;
import negocio.Vendedor;
public class MenuConcesionaria {
    
    private GestorVehiculos<Vehiculo> cantTotal = new GestorVehiculos<>(); //instancia del gestor, crea la lista en memoria
    private ColaTaller colaTaller = new ColaTaller(); //instancia de la cola, crea estructura fifo para el taller
    private Scanner sc = new Scanner(System.in);  //inicializa el scanner
    private List<Vendedor> listaVendedores;
    private Vendedor vendedorActivo;

    public MenuConcesionaria() {
        this.cantTotal = new GestorVehiculos<>();
        this.colaTaller = new ColaTaller();
        this.sc = new Scanner(System.in);
        this.listaVendedores = GestorArchivos.cargarVendedores();
    }

    public void iniciar() {
        this.listaVendedores = GestorArchivos.cargarVendedores();

        if (this.listaVendedores.isEmpty()) {
            cargarVendedoresPorDefecto(); 
        }

        seleccionarVendedor();

         cargarDatosArchivo(); //Persistencia, intenta recuperar el estado al iniciar.
        if (cantTotal.getListaVehiculos().isEmpty()) {  //si no ha archivo, carga los datos de prueba inicales
            cargarDatosIniciales();
        }
        int opcion;
         do {  //bucle para mantener abierto el menu
            mostrarMenu();
            opcion = leerEntero("Ingrese una opción.");
            try {
               switch (opcion) {
                    case 1:
                        cantTotal.mostrarVehiculos ();
                        break;
                    case 2:
                        agregarVehiculo();
                        break;
                    case 3:
                        gestionarTaller();
                        break;
                    case 4:
                        guardarDatosArchivo();
                        break;
                    case 6:
                        venderVehiculo();
                        break;
                    case 0:
                        guardarDatosArchivo();
                        System.out.println("Cerrando app");
                        break;
                    default:
                        System.out.println("Opción no valida, ingrese una opcíon correcta");
                }
            } catch (Exception e) { //captura de error generica, para protgerse de algun error inesperado
                System.err.println("Ocurrio un error " + e.getMessage()); //muestra el error por pantalla
            }
        } while (opcion != 0);
    }

        private int leerEntero (String num) { //metodo auxiliar para leer enteros
        Integer valor = null;  //uso de wrapper, 
        while (valor ==  null) {
            try {  //manejo de error, evita que el problema falle si se escriben letras
                System.out.println(num);
                valor = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) { //excepcion que ocurre cuando el tipo de dato ingresado no coincide con el esperado
                System.out.println("Ingrese un número valido");
                sc.nextLine();
            }
        }
        return valor;
    }

    private void mostrarMenu() { //metodo para mostrar el menu
        System.out.println("CONCESIONARIA UTN");
        System.out.println("1. Mostrar vehiculos disponibles");
        System.out.println("2. Agregar nuevo vehículo");
        System.out.println("3. Gestionar taller");
        System.out.println("4. Guardar datos a archivo");
        System.out.println("6. Vender vehículo");
        System.out.println("0. Salir");
    }

    public void agregarVehiculo() {  //metodo para añadir vehiculo a la lista
        System.out.println("Agrgar vehículo");
        System.out.println("Seleccione el tipo de vehículo ");
        int tipo;
            do { 
            tipo = leerEntero("1: Automovil, 2: Camioneta, 3: Motocicleta.");
                if (tipo < 1 ||  tipo > 3){
                System.out.println("El número ingresqado no es valido");
            }
            } while (tipo < 1 || tipo > 3);
        System.out.println("Marca: ");
        String marca = sc.nextLine();
        System.out.println("Modelo:");  //lectura para ingresar los nuevos vehiculos
        String modelo = sc.nextLine();
        int año;
         do {
        // leerEntero para asegurar que sea número
        año = leerEntero("Año (1990 - 2025): "); 
        
        // Validación de Rango Lógico
        if (año < 1990 || año > 2025) {
            System.out.println("El año ingresado no es válido, debe estar entre 1990 y 2025.");
        }
            } while (año < 1990 || año > 2026); // Repite mientras esté fuera de rango
        Color colorFinal = null;
        boolean colorEncontrado = false;

        do {
            System.out.println("Colores");
            for (Color c : Color.values()) {
                System.out.print(c.name() + " , "); //iteramos sobre el color y mostramos al usuario los disponibles
            }
            System.out.println(); 

            System.out.print("Ingrese el Color: ");
            String entradaUsuario = sc.nextLine().toUpperCase().trim(); //convertimos a mayusculas la entrada del usuario
                                                                        // .trim elimina espacios sobrantes al final 
            
            for (Color c : Color.values()) {
                if (c.name().equals(entradaUsuario)) {  //si la entrada de usuario coinicide con algun color enum
                    colorFinal = c;
                    colorEncontrado = true;
                    break; // cortar el for si ya lo encontro
                }
            }

            
            if (!colorEncontrado) { //si el color no esta en el enum muestra lo siguiente
                System.out.println(" Error: El color '" + entradaUsuario + "' no es válido. Intente de nuevo.");
            }

        } while (!colorEncontrado); //repite el bucle hasta que sea correcto el color

        int opcionEstado;
        do {
        // Usamos leerEntero para asegurar que sea un número
        opcionEstado = leerEntero("Estado (0: Nuevo | 1: Usado): ");
        
        // Si no es 0 ni 1, mostramos error
        if (opcionEstado != 0 && opcionEstado != 1) {
            System.out.println("Opción inválida. Por favor ingrese 0 o 1.");
        }
        
        // Repetimos mientras NO sea 0 y NO sea 1
         } while (opcionEstado != 0 && opcionEstado != 1);

        // Convertimos la elección válida a booleano
        boolean esUsado = (opcionEstado == 1);
        Vehiculo nuevoVehiculo = null; //declara variable de la clase abstracta

        if (tipo == 1) {
            System.out.println("Tipo de carroceria (SEDAN, SUV, COUPE, PICKUP, HATCHBACK)");
            String tipoAutomovilStr = sc.nextLine().toUpperCase();// convierte a mayusculas para evitar errores

            try {
                TipoCarroceria carroceria = TipoCarroceria.valueOf(tipoAutomovilStr);  //Convierte el String ingresado al valor del Enum. Lanza excepción si no existe.
                nuevoVehiculo = new Automovil(marca, modelo, año, colorFinal, carroceria.name(), esUsado);//instancia de clase hija de vehiculo
            } catch (IllegalArgumentException e) {
                System.err.println("Carroceria no valida, usando SEDAN por defecto");
                nuevoVehiculo = new Automovil(marca, modelo, año, colorFinal, TipoCarroceria.SEDAN.name(), esUsado);

            }
        }  else if (tipo == 2) {
            System.out.println("Tipo de carroceria (SEDAN, SUV, COUPE, PICKUP, HATCHBACK)");
            String tipoCamionetaStr = sc.nextLine().toUpperCase();// convierte a mayusculas para evitar errores

            try {
                TipoCarroceria carroceria = TipoCarroceria.valueOf(tipoCamionetaStr);//Convierte el String ingresado al valor del Enum. Lanza excepción si no existe.
                nuevoVehiculo = new Camioneta(marca, modelo, año, colorFinal, carroceria.name(), esUsado); //instancia de clase hija de vehiculo
            } catch (IllegalArgumentException e) {
                System.err.println("Carroceria no valida, usando PCKUP por defecto");
                nuevoVehiculo = new Camioneta(marca, modelo, año, colorFinal, TipoCarroceria.PICKUP.name(), esUsado);

            }

        }       else if (tipo == 3) {
            System.out.println("Tipo de motocicleta (TOURING, SCOOTER, ENDURO, CUSTOM, CHOPPER)");
            String tipoMotocicletaStr = sc.nextLine().toUpperCase();// convierte a mayusculas para evitar errores

            try {
                TipoMotocicleta carroceria = TipoMotocicleta.valueOf(tipoMotocicletaStr);//Convierte el String ingresado al valor del Enum. Lanza excepción si no existe.
                nuevoVehiculo = new Motocicleta(marca, modelo, año, colorFinal, carroceria.name(), esUsado);//instancia de clase hija de vehiculo
            } catch (IllegalArgumentException e) {
                System.err.println("Carroceria no valida, usando UNDERBONE por defecto");
                nuevoVehiculo = new Motocicleta(marca, modelo, año, colorFinal, TipoMotocicleta.UNDERBONE.name(), esUsado);

            }

        }

        if (nuevoVehiculo != null) { 
            cantTotal.agregarVehiculo(nuevoVehiculo); //agrega a lista utilizando el metodo de GestorVehiculos
            
        //si es usado va al taller
        if (esUsado) {
            colaTaller.añadirVehiculo((IServicioVehiculoUsado) nuevoVehiculo); //realiza un casting a interfaz y lo mete en la cola del taller
        }
     }
    }

    
    public void gestionarTaller() {
        System.out.println("Gestion del taller");
        if (colaTaller.estaVacia()) { //verifica que el taller no este vacio
            System.out.println("No hay autos en espera, todos los autos estan listos");
            return; // si esta vacio, finaliza el metodo
        }
        IServicioVehiculoUsado proximo = colaTaller.verProximo();  //mira el primero de la cola sin sacarlo (Con peek())
        System.out.println("Proximo vehículo:" + proximo.toString()); //muestra por pantalla el sig vehículo

        int opcionTaller;
        do {
        opcionTaller = leerEntero("¿Quiere procesar el siguiente vehículo? 1:SI, 0: NO"); //eleccion de si procesar el vehículo o no
            switch (opcionTaller) {
                case 1:
                    try {
                        colaTaller.procesarProximo(); //si la opcion es 1, realiza los mantenimientos al vehículo
                    }catch (ListaVaciaException e) { //captura la excepcion de programador si la lista esta vacia
                        System.err.println("Error: " + e.getMessage());
                    }       break;
                case 0:
                    return;
                default:
                    System.out.println("ingrese un numero valido");
                    break;
            }
        }while (opcionTaller != 1 && opcionTaller != 0);
    }

    private void guardarDatosArchivo() {  //metodo para guardar el estado de la lista
        GestorArchivos.guardarCantidades(cantTotal.getListaVehiculos());  //llama al metodo que lo guarda
          System.out.println("Exportnado lista a .doc");
    
            // Obtenemos la lista actual de vehículos del Gestor
            List<Vehiculo> listaParaExportar = cantTotal.getListaVehiculos();
    
        if (listaParaExportar.isEmpty()) {
        System.out.println("La lista esta vacia, no hay nada que exportar.");
        }   else {

        //llamada al metodo de GestorArchivos pasandole la lista
        GestorArchivos.exportarLista(listaParaExportar);
        }
    }

    public void cargarDatosArchivo() { //Metodo encargado de recuperar el estado
        List<Vehiculo> listaCargada = GestorArchivos.cargarCantidades();  //metodo que lee binario .dat

        for (Vehiculo v : listaCargada) {
            cantTotal.agregarVehiculo(v);

            if (v instanceof IServicioVehiculoUsado) { //pregunta si el objeto implementa la interfaz
                IServicioVehiculoUsado usado = (IServicioVehiculoUsado) v;
                // Si es usado Y aún no tiene el mantenimiento hecho, lo re-encola
                if (usado.esUsado() && !usado.MantenimientoRealizado()) { 
                    colaTaller.añadirVehiculo(usado);
                }
            }
        }
    }

    private void cargarDatosIniciales() {
        System.out.println("Cargando datos de prueba iniciales");
        
        // Vehiculos Nuevos
        cantTotal.agregarVehiculoSinMsj(new Automovil("Toyota", "Corolla", 2025, Color.BLANCO, TipoCarroceria.HATCHBACK.name(), false));
        cantTotal.agregarVehiculoSinMsj(new Motocicleta("Honda", "CRF 300", 2024, Color.ROJO, TipoMotocicleta.ENDURO.name(), false));

        // Vehiculo Usado 1 (Entra a la cola)
        Camioneta usado1 = new Camioneta("Ford", "Ranger", 2019, Color.GRIS, TipoCarroceria.PICKUP.name(), true);
        cantTotal.agregarVehiculoSinMsj(usado1);
        colaTaller.añadirVehiculo(usado1);
        
        // Vehiculo Usado 2 (Entra a la cola)
        Motocicleta usado2 = new Motocicleta("Honda", "Wave", 2010, Color.NEGRO, TipoMotocicleta.UNDERBONE.name(), true);
        cantTotal.agregarVehiculoSinMsj(usado2);
        colaTaller.añadirVehiculo(usado2);
    }

    public void venderVehiculo() {
        System.out.println("Venta de vehículo");
        
        //  Verificar si hay vehículos en la lista
        if (cantTotal.getListaVehiculos().isEmpty()) {
            System.out.println("No hay vehículos para vender.");    
            return;
        }

        // 5 Mostrar la lista con índices para que el usuario elija
        System.out.println("Seleccione el número del vehículo a vender:");
        List<Vehiculo> lista = cantTotal.getListaVehiculos(); //obtiene la lista de vehiculos y la asigna a la LIST lista
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(i + ". " + lista.get(i).toString()); //itera sobre la lista y muestra los vehiculos a vender con su indice
        }

        // Lee la elección del usuario
        int seleccion = leerEntero("Ingrese el número  del vehículo: ");

        //  Obtener el vehículo seleccionado
        Vehiculo vehiculoAVender = cantTotal.obtenerVehiculo(seleccion); //metodo obtenerVehiculo de de GestorVehiculos para obtener el vehiculo elegido por el usuario

        if (vehiculoAVender == null) { //si el numero ingresado es incorrecto, anula la venta
            System.out.println("Opción inválida. Venta cancelada.");
            return;
        }

        
        if (vehiculoAVender instanceof IServicioVehiculoUsado) { //verifica si aplica las reglas de taller
            IServicioVehiculoUsado usado = (IServicioVehiculoUsado) vehiculoAVender; //casting para acceder a los metodos de la interfaz
            
            // Si es USADO y NO tiene el mantenimiento hecho
            if (usado.esUsado() && !usado.MantenimientoRealizado()) {
                System.out.println("Este vehículo es USADO y aún no ha pasado por el Taller.");
                System.out.println("Estado actual: Pendiente de revisión.");
                System.out.println("Acción requerida: pasar por el taller antes de vender.");
                return; // Cancela la venta
            }
        }

        // Confirmación y Venta efectiva
        System.out.println("Va a vender: " + vehiculoAVender.toString());
        int confirmar;
        do {
        confirmar = leerEntero("¿Confirmar venta? 1: SI | 0: NO: ");

            switch (confirmar) {
                case 1:
                    cantTotal.eliminarVehiculo(vehiculoAVender);
                    System.out.println("¡Venta exitosa! venta realizada  para: " + vehiculoAVender.getMarca() + " " + vehiculoAVender.getModelo());
                    //Guardar cambios automáticamente
                    guardarDatosArchivo();
                    vendedorActivo.registrarVenta(vehiculoAVender);
                    GestorArchivos.guardarVendedores(listaVendedores);
                    GestorArchivos.exportarVentasTexto(vendedorActivo);
                    System.out.println("Venta registrada para el vendedor: " + vendedorActivo.getNombre());
                    break;
                case 0:
                    System.out.println("Venta cancelada por el usuario.");
                    break;
                default:
                    System.out.println("Ingrese una opción valida.");
                    break;
            }
        }while (confirmar != 0 && confirmar != 1);
    }

    private void cargarVendedoresPorDefecto() {
        System.out.println("No hay vendedores registrados. Creando  por defecto...");
        
        Vendedor v1 = new Vendedor("Javier Gomez", "LEG-2603");
        Vendedor v2 = new Vendedor("Nicolas Torres", "LEG-1007");
        Vendedor v3 = new Vendedor("Joaquin Rostan", "LEG-2809");
        
        listaVendedores.add(v1);
        listaVendedores.add(v2);
        listaVendedores.add(v3);
        
        // Guardamos inmediatamente para que ya existan en el archivo .dat
        GestorArchivos.guardarVendedores(listaVendedores);
    }

    private void seleccionarVendedor() {
        System.out.println("Iniciando");
        System.out.println("Seleccione su usuario:");
        
        for (int i = 0; i < listaVendedores.size(); i++) {
            System.out.println((i + 1) + ". " + listaVendedores.get(i).getNombre() + " (" + listaVendedores.get(i).getLegajo() + ")");
        }
        
        int opcion = 0;
        do {
            opcion = leerEntero("Opción: ");
            if (opcion < 1 || opcion > listaVendedores.size()) {
                System.out.println("Opción inválida.");
            }
        } while (opcion < 1 || opcion > listaVendedores.size());
        
        // Asignamos el vendedor activo (restamos 1 porque el índice empieza en 0)
        this.vendedorActivo = listaVendedores.get(opcion - 1);
        System.out.println("Bienvenido/a, " + vendedorActivo.getNombre() + "!");
    }

}
