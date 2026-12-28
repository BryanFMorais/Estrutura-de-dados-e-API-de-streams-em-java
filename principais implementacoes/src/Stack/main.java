package Stack;

import java.util.*;

public class main {

    static void main(String[] args) {

        Queue<carro> queueCarro = new LinkedList<>();

        queueCarro.add(new carro("ford"));
        queueCarro.add(new carro("mazda"));
        queueCarro.add(new carro("toyota"));

        System.out.println(queueCarro.add(new carro("mitsubish")));
        System.out.println(queueCarro);


        System.out.println(queueCarro.offer(new carro("renault")));
        System.out.println(queueCarro);

        System.out.println(queueCarro.peek());
        System.out.println(queueCarro);

        System.out.println(queueCarro.poll());
        System.out.println(queueCarro);

        System.out.println(queueCarro.isEmpty());
        System.out.println(queueCarro.size());











    }
}
