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
public class GestorPadelBinario {
    public  void guardarPartidos(String rutaArchivo, List<PartidoPadel> partidos){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))){
            oos.writeObject(partidos);
            System.out.println("Partidos guradados exitosamente en binario (.dat) .");
        } catch(Exception e){
            System.err.println("Error al guardar en binario: "+ e.getMessage());
        }
    }
    
    public List<PartidoPadel> cargarPartidos (String rutaArchivo){
        List<PartidoPadel> partidos = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        
        if (!archivo.exists()){
            System.out.println("El archivo binario no existe. Se iniciará una lista vacía.");
            return partidos;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))){
            partidos = (List<PartidoPadel>) ois.readObject();
            System.out.println("Partidos cargados exitosamente desde binario.");
            
        }catch (Exception e){
            System.err.println("Error al cargar binario: " + e.getMessage());
        }
        return partidos;
    }
}

