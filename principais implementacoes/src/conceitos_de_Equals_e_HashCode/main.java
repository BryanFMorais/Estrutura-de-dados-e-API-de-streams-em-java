package conceitos_de_Equals_e_HashCode;

import java.util.ArrayList;
import java.util.List;

public class main {

    static void main(String[] args) {
        List<carro> listaCarros = new ArrayList<>();

        listaCarros.add(new carro("ford"));
        listaCarros.add(new carro("toyota"));
        listaCarros.add(new carro("lexus"));
        listaCarros.add(new carro("mazda"));
        listaCarros.add(new carro("land rover"));
        listaCarros.add(new carro("volkswagen"));

        System.out.println(listaCarros.contains(new carro("ford")));
        System.out.println(new carro("ford1").hashCode());


        carro carro1 = new carro("ford");
        carro carro2 = new carro("mazda");

        System.out.println(carro1.equals(carro2));






    }
}
