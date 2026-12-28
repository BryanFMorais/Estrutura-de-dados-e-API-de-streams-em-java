package List;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class main {

    static void main(String[] args) {


        List<carro> listaCarros = new ArrayList<>();

        listaCarros.add(new carro("ford"));
        listaCarros.add(new carro("mazda"));
        listaCarros.add(new carro("toyota"));
        listaCarros.add(new carro("dodge"));

        System.out.println(listaCarros.contains(new carro("ford")));

        System.out.println(listaCarros.get(2));

        System.out.println(listaCarros.indexOf(new carro("fiat")));

        System.out.println(listaCarros.remove(2));

        System.out.println(listaCarros);



    }
}
