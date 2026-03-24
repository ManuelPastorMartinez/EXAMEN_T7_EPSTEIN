package epstein;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Estadistica implements Informes{
    Map<Famoso,Integer> estadistica;

    public Estadistica(Collection<Famoso> listaFamosos){
        estadistica=new HashMap<>();
    }

    @Override
    public void verPoliticos() {
        System.out.println("Identificando a la clase política...");

        for (Map.Entry<Famoso,Integer> mapa : estadistica.entrySet()){
            if (mapa.getKey().getProfesion().equals("Político")){
                System.out.println(mapa.getKey().getNombre()+" representando a "+mapa.getKey().getPais());
            }
        }
    }

    @Override
    public void informeJuzgado() {

    }

    @Override
    public void verRanking() {

    }
}
