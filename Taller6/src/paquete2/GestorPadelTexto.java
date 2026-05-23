/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete2;

import java.io.*; 
import java.util.ArrayList;
import java.util.List;
import paquete1.PartidoPadel;
/**
 *
 * @author User
 */
public class GestorPadelTexto {
    private static final String DELIMITADOR ="|";
    
    public void guardarPartidosTexto(String rutaArchivo, List<PartidoPadel> partidos){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))){
            for (PartidoPadel p : partidos) {
                String linea = p.getPareja1() + DELIMITADOR + p.getPareja2()+DELIMITADOR + p.getMarcador();
                bw.write(linea);
                bw.newLine();
                
            }
            System.out.println("Datos exportados exitosamente en formato de texto plano.");
        } catch ( Exception e){
            System.err.println("Error al guardar en archivo de texto: "+ e.getMessage());
        }
                
    }
    
    public List<PartidoPadel> cargarPartidosTexto(String rutaArchivo){
        List<PartidoPadel> partidos = new ArrayList <>();
        File archivo = new File (rutaArchivo);
        
        if (!archivo.exists()) {
            System.out.println("El archivo de texto no existe. Se iniciará una lista vacía.");
            return partidos;
        }
        
        try(BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))){
            String linea;
            while  ((linea = br.readLine()) != null){
                String[] datos = linea.split(DELIMITADOR);
                if (datos.length ==3) {
                    PartidoPadel p = new PartidoPadel(datos[0], datos[1], datos[2]); 
                    partidos.add(p);
                }
            }
            System.out.println("Datos importados exitosamente desde formato de texto plano.");
            
        }catch (Exception e){
            System.err.println("Error al cargar desde archivo de texto: " + e.getMessage());
        }
        return partidos;
    }
}
