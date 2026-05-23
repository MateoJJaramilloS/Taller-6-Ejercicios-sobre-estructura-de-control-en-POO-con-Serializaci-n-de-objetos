/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller6;

import java.util.ArrayList;
import java.util.List;
import paquete1.PartidoPadel;
import paquete2.GestorPadelBinario;
import paquete2.GestorPadelTexto;

/**
 *
 * @author User
 */
public class Taller6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String archivoBinario = "partidos_torneo.dat";
        String archivoTexto = "reporte_partidos.txt";


        List<PartidoPadel> partidosOriginales = new ArrayList<>();
        partidosOriginales.add(new PartidoPadel("Juan/Pedro", "Carlos/Luis", "6-4 / 6-2"));
        partidosOriginales.add(new PartidoPadel("Ana/Maria", "Sofia/Elena", "7-5 / 3-6 / 6-4"));
        System.out.println("--- GUARDANDO INFORMACIÓN -----");
        
        GestorPadelBinario gestorBinario = new GestorPadelBinario();
        gestorBinario.guardarPartidos(archivoBinario, partidosOriginales);

        GestorPadelTexto gestorTexto = new GestorPadelTexto();
        gestorTexto.guardarPartidosTexto(archivoTexto, partidosOriginales);

        System.out.println("\n--- CARGANDO Y VERIFICANDO DATOS ---");

        System.out.println("\n--- Leyendo desde archivo Binario ---");
        List<PartidoPadel> partidosRecuperadosBinario = gestorBinario.cargarPartidos(archivoBinario);
        for (PartidoPadel p : partidosRecuperadosBinario) {
            System.out.println(p);
        }

        System.out.println("\n--- Leyendo desde archivo de Texto Plano ---");
        List<PartidoPadel> partidosRecuperadosTexto = gestorTexto.cargarPartidosTexto(archivoTexto);
        for (PartidoPadel p : partidosRecuperadosTexto) {
            System.out.println(p);
        }
    }
}


