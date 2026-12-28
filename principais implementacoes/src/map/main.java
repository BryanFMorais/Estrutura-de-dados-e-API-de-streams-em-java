package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class main {

    static void main(String[] args) {

        Map<String, String> aluno = new HashMap<>();

        aluno.put("nome", "joao");
        aluno.put("Idade", "17");
        aluno.put("media", "8.5");
        aluno.put("turma", "3A");

        System.out.println(aluno);

        System.out.println(aluno.keySet());
        System.out.println(aluno.values());


        List<Map<String, String>> listaAlunos = new ArrayList<>();

        listaAlunos.add(aluno);

        Map<String, String> aluno2 = new HashMap<>();

        aluno2.put("nome", "maria");
        aluno2.put("Idade", "18");
        aluno2.put("media", "9.5");
        aluno2.put("turma", "3B");

        listaAlunos.add(aluno2);

        System.out.println(listaAlunos);


        System.out.println(aluno.containsKey("nome2"));














    }
}
