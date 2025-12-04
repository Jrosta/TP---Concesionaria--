package negocio;

public class Automovil extends Vehiculo implements IServicioVehiculoUsado {  //declracion de clase, relacion de herencia e implementación de interfases
    private boolean esUsado;
    private boolean MantenimientoRealizado;      //declaración de atributos
    private String TipoCarroceria;
    
    public Automovil() {     //constructor vacio
    }

    public Automovil(String marca, String modelo, int año, Color color, String tipoCarroceria, boolean esUsado) {  //constructor con paramteros, inicializa 
        super(modelo, marca, año, esUsado, color);  //Llamada al constructor de la clase padre (Herencia)          //los atributos del objeto con los valores proporcionados
        //asignar los valores de los parametros a los atributos
        this.esUsado = esUsado;
        this.TipoCarroceria = tipoCarroceria;
    }

    //metodos accesores: getters
    public boolean getesUsado() {
        return esUsado;
    }

    public String getTipoCarroceria() {
        return TipoCarroceria; 
    }

    //metodos accesores: setters
    public void setesUsado(boolean esUsado) {
        this.esUsado = esUsado;
    }

    public void setTipoCarroceria(String TipoCarroceria) {
        this.TipoCarroceria = TipoCarroceria;
    }


    @Override
    public boolean realizarMantenimientoPreventivo() {  //implementacion de metodo de interfaz IservicioVehiculousado //implementacion de interfases
        //realiza el mantenimiento si el coche es usado
        if (this.esUsado) {
            this.MantenimientoRealizado = true;
            System.out.println("Mantenimiento realizado con exito");
            return true;
        } else {
                System.out.println("El vehiculo es nuevo, el mantenimiento no es necesario");
                return false;
        }
    }

    @Override
    public boolean lavado() {  //implementacion de metodo de interfaz IservicioVehiculousado
        //Muestra un mensaje basado en si el vehículo es usado o nuevo, y siempre devuelve true.
        if (this.esUsado) {
            System.out.println("Lavado completado");
        } else {
            System.out.println("El vehiculo es nuevo, el lavado no es necesario");
        }
        return true;
    }

    @Override
    public boolean esUsado() {  //implementacion de metodo de interfaz IservicioVehiculousado
        return esUsado;
    }

    @Override
    public boolean MantenimientoRealizado() {
        return MantenimientoRealizado;
    }

    @Override
    public String toString() { //Sobreescritura de toString(): Método heredado de Object para proporcionar una representación legible del objeto
        String estado = this.esUsado ? "USADO" : "NUEVO 0KM";    
        return super.toString() + " Carroceria: " + this.TipoCarroceria + " Estado: " + estado;
    }
}
