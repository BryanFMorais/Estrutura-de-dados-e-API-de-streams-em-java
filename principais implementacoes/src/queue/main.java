package queue;

import java.util.Stack;

public class main {

    static void main(String[] args) {

        Stack<carro> stackCarros = new Stack<>();

        stackCarros.push(new carro("ford"));
        stackCarros.push(new carro("mazda"));
        stackCarros.push(new carro("toyota"));

        System.out.println(stackCarros);
        System.out.println(stackCarros.pop());
        System.out.println(stackCarros);

        System.out.println(stackCarros.peek());
        System.out.println(stackCarros);

        System.out.println(stackCarros.empty());









    }
}
