package LIsts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class OrdenacaoDeElemento {

    static void main(String[] args) {

        List<Gato> meusGatos = new ArrayList<>(){{
        add(new Gato("preto","jon",18));
        add(new Gato("tigrado","simba",6));
        add(new Gato("amarelo","jon",12));
        }};

        //em ordem de inserção (sempre vai ser na ordem de inserção a não ser que seja trocado)
        System.out.println(meusGatos);
        //
        System.out.println("------------------");
        //
        //ordem aleatoria (ele muda a ordem de inserção)
        Collections.shuffle(meusGatos);
        System.out.println(meusGatos);
        //
        System.out.println("------------------");
        //
        //ordem natural (utiliza o comparable)
        Collections.sort(meusGatos);
        System.out.println(meusGatos);
        //
        System.out.println("------------------");
        //
        //ordem natural colocando outra ordem
        //Collections.sort(meusGatos, new ComparatorIdade());
        //Collections.sort(new ComparatorIdade());
        System.out.println(meusGatos);
        //
        System.out.println("------------------");
        //
        //ordem de cor
        meusGatos.sort(new ComparatorCor());
        System.out.println(meusGatos);
        //
        System.out.println("------------------");
        //
        //orde dos 3 (idade cor e nome)
        meusGatos.sort(new ComparatorNomeCorIdade());
        System.out.println(meusGatos);






    }
}
//criação da classe gato com seus parametros usando o comparable
class Gato implements Comparable<Gato>{
    private String nome;
    private Integer idade;
    private String cor;

//constructor
    public Gato(String cor, String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
        this.cor = cor;
    }
//getters
    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public Integer getIdade() {
        return idade;
    }
//to string
    //o to string serve para a o codigo n retornar o endereço de memoria mas sim o que esta escrito nele
    @Override
    public String toString() {
        return "Gato{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", cor='" + cor + '\'' +
                '}';
    }

    //compareTo
    // Compara este gato com outro pela idade.
    // Negativo: este vem antes. Positivo: vem depois. Zero: empate.
    @Override
    public int compareTo(Gato gato) {
        return  getNome().compareToIgnoreCase(gato.getNome());
    }
}
//ciação da classe utilizando o comparator (Integer)
class ComparatorIdade implements Comparator<Gato>{

    @Override
    public int compare(Gato g1, Gato g2) {
        return Integer.compare(g1.getIdade(),g2.getIdade());
    }
}
//criação da classe utilziando o comparator (String)
class ComparatorCor implements Comparator <Gato>{

    @Override
    public int compare(Gato g1, Gato g2) {
        return g1.getCor().compareToIgnoreCase(g2.getCor());
    }
}
//criação das classe utilizando todos os args
class ComparatorNomeCorIdade implements Comparator<Gato>{

    @Override
    public int compare(Gato g1, Gato g2) {
        int nome = g1.getNome().compareToIgnoreCase(g2.getNome());
        if(nome != 0) return nome;

        int cor = g1.getCor().compareToIgnoreCase(g2.getCor());
        if (cor != 0) return cor;

        return  Integer.compare(g1.getIdade(), g2.getIdade());
    }

}

