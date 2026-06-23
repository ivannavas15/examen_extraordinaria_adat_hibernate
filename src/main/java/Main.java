import Util.HibernateUtil;
import entities.Libro;
import org.hibernate.Session;
import services.ImporterService;
import services.LibroService;

import java.util.List;

public class Main {
    
    private static Session session = null;

    public static void main(String[] args) {

        ImporterService importer = new ImporterService();
        LibroService libroService = new LibroService();

        try{
            session = HibernateUtil.getSession();

            System.out.println("Leyendo archivo...");
            List<Libro> librosCsv = importer.readFromCSV("libros.csv");

            if(!librosCsv.isEmpty()){
                System.out.println("Guardando en la base de datos...");
                libroService.insertAll(librosCsv, session);
            }

            System.out.println("\n--- Listado de libros por genero ---");
            List<Libro> listadoGenero = LibroService.findByGenero("Ficción", session);
            listadoGenero.forEach(l -> System.out.println(l.getTitulo()));

            System.out.println("\n --- Listado de libros por rango de años ---");
            List<Libro> listadoRango = LibroService.findByYearRange(2010, 2015, session);
            listadoRango.forEach(l -> System.out.println(l.getTitulo()));

            System.out.println("\n --- Listado de libros por disponibilidad ---");
            List<Libro> listadoDisp = LibroService.findAvailable(session);
            listadoDisp.forEach(l -> System.out.println(l.getTitulo()));
        } catch (Exception e){
            System.err.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.closeSession(session);
        }
    }
}
