package negocio;
//Interfaz de Programador para definir el ciclo de servicio para vehiculos usados.

public interface IServicioVehiculoUsado {  //Definición de la Interfaz. Declara un tipo abstracto. No contiene código funcional, solo firmas de métodos.
    
    // Define si el vehiculo es usado (para gestion de la cola)
    boolean esUsado(); 
    
    // Define si ya se realizo el mantenimiento 
    boolean MantenimientoRealizado(); 
    
    
     //Define el proceso de revision mecanica para vehiculos usados.
     // @return true si el mantenimiento preventivo fue realizado, false en caso contrario.
     
    boolean realizarMantenimientoPreventivo();
    
    
     //Define la etapa final de lavado y detallado para la exhibicion.
     
    boolean lavado();
}