package epstein;

import java.util.*;

public class EpsteinApp {
    static Scanner teclado =new Scanner(System.in);
    private static Collection<Famoso> listaEpstein = new ArrayList<>();

    public static void main(String[] args) {
        procesarDatos();
        nuevoFamoso();
        buscarFamoso();
        generarEstadisticas();
    }

    public static void procesarDatos(){
        EntradaDatos.generarDatos();
        for (Famoso famoso : EntradaDatos.datos){
            listaEpstein.add(famoso);
        }
        for (Famoso famoso : listaEpstein){
            System.out.println("--Grabando Famoso"+(famoso));
        }

    }

    public static void nuevoFamoso(){
        System.out.println("**** APP MANTENIMIENTO DE LA LISTA EPSTEIN ****");
        System.out.println("Insertando famoso...");
        System.out.println("Nombre:");
        String nombre = teclado.next();
        System.out.println("País:");
        String pais = teclado.next();
        System.out.println("Profesión: ");
        String profesion = teclado.next();
        System.out.println("Edad: ");
        int edad = teclado.nextInt();
        Famoso famoso = new Famoso(nombre,pais,profesion,edad);
        listaEpstein.add(famoso);
        System.out.println("Famoso insertado.");
    }

    public static void buscarFamoso(){
        System.out.println("Buscando famoso...");
        System.out.println("Nombre:");
        String nombre = teclado.next();
        System.out.println("País: ");
        String pais = teclado.next();
        System.out.println("Profesión: ");
        String profesion = teclado.next();
        System.out.println("Edad: ");
        int edad = teclado.nextInt();
        boolean comprobar = false;
        Famoso famoso = new Famoso(nombre,pais,profesion,edad);

        for (Famoso famoso1 : listaEpstein){
            if (famoso.equals(famoso1)) {
                comprobar = true;
                break;
            }
        }
        if (comprobar){
            System.out.println("El famoso HA ACUDIDO a la lista...");
        }else {
            System.out.println("El famoso no está en la lista Epstein. No ha acudido a la isla...");
        }
    }

    public static void eliminarMenores(){
        while (!listaEpstein.isEmpty()){
            for (Famoso famoso : listaEpstein){
                if (famoso.getEdad()<18){
                    listaEpstein.remove(famoso);
                }
            }
        }

    }

    public static Estadistica generarEstadisticas(){
        System.out.println("Generando estadísticas...");
        System.out.println("Estadísticas generadas");
        Estadistica estadistica = new Estadistica(listaEpstein);

        for (Famoso famoso : listaEpstein){
            if (estadistica.estadistica.containsKey(famoso)){
                estadistica.estadistica.put(famoso,estadistica.estadistica.get(famoso)+1);
            }
            else {
                estadistica.estadistica.put(famoso,1);
            }
        }

        for (Map.Entry<Famoso,Integer> mapa : estadistica.estadistica.entrySet()){
            System.out.println("--"+mapa.getKey().getNombre()+": "+mapa.getValue()+" visita/s.");
        }

        estadistica.verPoliticos();
        return estadistica;
    }


}
