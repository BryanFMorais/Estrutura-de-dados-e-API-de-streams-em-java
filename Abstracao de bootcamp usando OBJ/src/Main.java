import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {

        //curso
        Curso curso1 = new Curso();

        curso1.setTitulo("Curso Java");
        curso1.setDescrica("Descrição curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();

        curso2.setTitulo("Curso Js");
        curso2.setDescrica("Descrição curso jS");
        curso2.setCargaHoraria(16);

        System.out.println(curso1);
        System.out.println(curso2);

        //mentoria
        Mentoria mentoria1 =new Mentoria();

        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescricao("Descriçao mentoria java");
        mentoria1.setData(LocalDate.now());

        System.out.println(mentoria1);





    }
}
