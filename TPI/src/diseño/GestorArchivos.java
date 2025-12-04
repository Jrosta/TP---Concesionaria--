package diseño;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import negocio.Vehiculo;

public class GestorArchivos {  //clase para la gestion de archivos 
        private static final String FILE = "Cantidades_Concesionaria.dat";
        private static final String FILE_VENDEDORES = "vendedores.dat";

   public static void guardarCantidades(List<Vehiculo> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(lista);
            System.out.println("Cantidades guardadas con exito");
        } catch (IOException e) {
        System.err.println("Error al guardar las cantidades");
    }
    }

    // Método opcional para ver los datos en texto (No reemplaza la persistencia binaria)
    public static void exportarLista(List<Vehiculo> lista) {  //metodo estatico que recibe una coleccion para guardar
    String nombreArchivo = "Lista_vehiculos.txt";  //define el nombre para el archivo de texto

    try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {  //Try-with-resources: Abre un flujo de escritura de texto. Se cierra solo al terminar.
        writer.println("Cantidad total de vehículos: " + lista.size());  //Escribe un encabezado en el archivo txt.
        
        for (Vehiculo v : lista) {  //Itera sobre la colección de vehículos.
            // Aquí se usa el toString() que arreglamos en Automovil y Motocicleta
            writer.println(v.toString());  //Escribe la representación en texto del vehículo
        }
        
        System.out.println("Lista de vehiculos guardada en " + nombreArchivo);
        
    } catch (IOException e) {  //Captura errores de escritura
        System.err.println("Error al guardar la lista " + e.getMessage());
    }
    }
    public static List<Vehiculo> cargarCantidades() {
        File archivo = new File(FILE);
        if (!archivo.exists() || archivo.length() == 0) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            List<Vehiculo> listaCargada = (List<Vehiculo>) ois.readObject();
            System.out.println("Cantidades cargadas exitosamente");
            return listaCargada;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar las cantidades " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void guardarVendedores(List<negocio.Vendedor> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_VENDEDORES))) {
            oos.writeObject(lista);
            System.out.println("Base de datos de vendedores actualizada.");
        } catch (IOException e) {
            System.err.println("Error al guardar vendedores: " + e.getMessage());
        }
    }

    public static List<negocio.Vendedor> cargarVendedores() {
        File archivo = new File(FILE_VENDEDORES);
        if (!archivo.exists()) {
            return new ArrayList<>(); // Retorna lista vacía si no hay archivo
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (List<negocio.Vendedor>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public static void exportarVentasTexto(negocio.Vendedor vendedor) {
        String nombreArchivo = "Reporte_Ventas_" + vendedor.getNombre() + ".txt";
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            writer.println("REPORTE DE VENTAS - Vendedor: " + vendedor.getNombre());
            writer.println("Total recaudado (cantidad): " + vendedor.getVentasRealizadas().size());
            for (negocio.Vehiculo v : vendedor.getVentasRealizadas()) {
                writer.println("VENDIDO: " + v.toString());
            }
            System.out.println("Reporte de ventas exportado a " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al exportar reporte: " + e.getMessage());
        }
    }


}
