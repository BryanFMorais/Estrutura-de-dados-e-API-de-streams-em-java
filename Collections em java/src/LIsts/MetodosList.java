package LIsts;

import java.util.*;

class MetodosList {


    static void main(String[] args) {
        List<Double> notas = new ArrayList<>();

        //metodo add
        notas.add(0.0);
        notas.add(1.0);
        notas.add(2.0);
        notas.add(3.0);
        notas.add(4.0);
        notas.add(5.0);
        notas.add(6.0);
        notas.add(7.0);

        //To String
        System.out.println(notas.toString());

        //mostrar a posição na lista
        System.out.println(notas.indexOf(5d));

        //adicionar em uma posição
        notas.add(3,3.1);
        System.out.println(notas);

        //trocar algo na lista por outro
        notas.set(notas.indexOf(5d),5.1);
        System.out.println(notas);

        //verificar se existe um elemento na lista
        System.out.println(notas.contains(5.0));

        //exibir a lista
        for (Double nota : notas) System.out.println(nota);

        //para imprimir um especifico
        System.out.println(notas.get(2));
        System.out.println(notas.toString());

        //exibir a menor/maior nota
        System.out.println(Collections.min(notas));
        System.out.println(Collections.max(notas));

        //exibir a soma dos valores
        Iterator<Double> iterator = notas.iterator();
        Double soma = 0d;
        while (iterator.hasNext()){
            Double next = iterator.next();
            soma += next;
        }
        System.out.println(soma);


        //media de notas
        System.out.println(notas.size());
        System.out.println(soma/ notas.size());

        //remoção de numero
        notas.remove(0.0);
        System.out.println(notas);

        //remoção de posição
        notas.remove(0);
        System.out.println(notas);

        //remova as notas menores que 7
        Iterator<Double>iterator2 =notas.iterator();
        while(iterator2.hasNext()){
            Double next = iterator2.next();
            if(next < 5)
            {iterator2.remove();}
        }
        System.out.println(notas);


        //apagar toda a lista
        notas.clear();
        System.out.println(notas);

        //verificar se a lista esta vazia

        System.out.println(notas.isEmpty());










    }







}
