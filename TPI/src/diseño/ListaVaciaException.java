package diseño;
public class ListaVaciaException extends Exception {
    //Herencia de Exception define una nueva clase que hereda de la clase
    // base Exception de Java al heredar de Exception (y no de RuntimeException), se convierte en una Excepción Verificada (Checked Exception)
    public ListaVaciaException () { //Constructor por defecto. Permite crear el error sin pasar argumentos.
        super("La cola esta vacía, no hay vehiculos para procesar");
        //Llamada a la clase padre, invoca al constructor de la clase Exception pasándole un mensaje fijo.
        //este mensaje se obtiene con .getMessage()
    }

    public ListaVaciaException (String mensaje) { //Sobrecarga de Constructor permite crear el error con un mensaje personalizado distinto al por defecto.
        super(mensaje);
    }
}
