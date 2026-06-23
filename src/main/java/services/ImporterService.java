package services;

import entities.Libro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ImporterService {
    public List<Libro> readFromCSV(String filename){
        List<Libro> listaLibros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))){
            String linea = br.readLine();
            while((linea = br.readLine()) != null){
                String[] datos = linea.split(";");
                if(datos.length == 6){
                    Libro l = new Libro();
                    l.setTitulo(datos[0].trim());
                    l.setAutor(datos[1].trim());
                    l.setIsbn(datos[2].trim());
                    l.setAnioPublicacion(Integer.parseInt(datos[3].trim()));
                    l.setGenero(datos[4].trim());
                    l.setDisponible(Boolean.parseBoolean(datos[5].trim()));

                    listaLibros.add(l);
                }
            }

            System.out.println("LOG: se han leido " + listaLibros.size() + " libros del CSV");
        } catch (IOException e){
            System.err.println("ERROR: no se ha podido leer el archivo CSV: " + e.getMessage());
        }catch (NumberFormatException e) {
            System.err.println("ERROR: formato numérico incorrecto en el archivo CSV: " + e.getMessage());
        }

        return listaLibros;
    }
}
