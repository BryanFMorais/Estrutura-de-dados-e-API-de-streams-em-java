package Set;

import java.util.*;

public class main {

    static void main(String[] args) {

        Set<carro> hashSetCarro = new HashSet<>();

        hashSetCarro.add(new carro("ford"));
        hashSetCarro.add(new carro("mazda"));
        hashSetCarro.add(new carro("dodge"));
        hashSetCarro.add(new carro("ram"));
        hashSetCarro.add(new carro("toyota"));
        hashSetCarro.add(new carro("nissan"));

        //System.out.println(hashSetCarro);

        Set<carro> treeSetCarros = new TreeSet<>();

        treeSetCarros.add(new carro("ford"));
        treeSetCarros.add(new carro("mazda"));
        treeSetCarros.add(new carro("dodge"));
        treeSetCarros.add(new carro("ram"));
        treeSetCarros.add(new carro("toyota"));
        treeSetCarros.add(new carro("nissan"));

        System.out.println(treeSetCarros);











    }
}
