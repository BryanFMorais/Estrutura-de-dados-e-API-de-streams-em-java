import br.com.dio.desafio.dominio.*;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {

        //curso
        Curso curso1 = new Curso();

        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();

        curso2.setTitulo("Curso Js");
        curso2.setDescricao("Descrição curso jS");
        curso2.setCargaHoraria(16);

        Conteudo conteudo = new Curso();
        Conteudo conteudo1 = new Mentoria();

        //System.out.println(curso1);
       //System.out.println(curso2);

        //mentoria
        Mentoria mentoria1 =new Mentoria();

        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescricao("Descriçao mentoria java");
        mentoria1.setData(LocalDate.now());

        //System.out.println(mentoria1);


        BootCamp bootCamp = new BootCamp();
        bootCamp.setNome("bootcamp java dev");
        bootCamp.setDescricao("descrição bootcamp java developer");
        bootCamp.getConteudos().add(curso1);
        bootCamp.getConteudos().add(curso2);
        bootCamp.getConteudos().add(mentoria1);

        Dev devBrau = new Dev();
        devBrau.setNome("Brau");
        devBrau.inscreverBootCamp(bootCamp);
        System.out.println("conteudos inscritos" + devBrau.getConteudosInscritos());
        System.out.println("-");
        devBrau.progredir();
        devBrau.progredir();
        System.out.println("conteudos inscritos" + devBrau.getConteudosInscritos());
        System.out.println("conteudos concluidos" + devBrau.getConteudosConcluidos());
        System.out.println("xp"+devBrau.calcularTotalXp());

        System.out.println("________________");
        Dev devJHoao = new Dev();
        devJHoao.setNome("joao");
        devJHoao.inscreverBootCamp(bootCamp);
        System.out.println("conteudos inscritos" + devJHoao.getConteudosInscritos());
        System.out.println("-");
        devJHoao.progredir();
        System.out.println("conteudos inscritos" + devJHoao.getConteudosInscritos());
        System.out.println("conteudos concluidos" + devJHoao.getConteudosConcluidos());
        System.out.println("xp"+devJHoao.calcularTotalXp());





    }
}
