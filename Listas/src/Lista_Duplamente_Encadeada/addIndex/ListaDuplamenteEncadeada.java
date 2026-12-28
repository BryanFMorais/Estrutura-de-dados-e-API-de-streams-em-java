package Lista_Duplamente_Encadeada.addIndex;

public class ListaDuplamenteEncadeada<T> {

    private NoDuplo<T> primeiroNo;
    private NoDuplo<T> ultimoNo;

    private int tamanhoLista;
    //----------------------------size------------------------------------------------//
    public ListaDuplamenteEncadeada(){
        this.primeiroNo = null;
        this.ultimoNo = null;
        this.tamanhoLista = 0;
    }
    //----------------------------GEt------------------------------------------------//
    public T get(int index){
        return this.getNo(index).getConteudo();
    }
    //---

    //----------------------------ADD------------------------------------------------//
    public void add(T elemento){
        NoDuplo<T> novoNo = new NoDuplo<>(elemento);
        novoNo.setNoProximo(null);
        novoNo.setNoPrevio(ultimoNo);
        if(primeiroNo == null){
            primeiroNo = novoNo;
        }
        if (ultimoNo != null){
            ultimoNo.setNoProximo(novoNo);
        }
        ultimoNo = novoNo;
        tamanhoLista++;
    }
    //---

    //----------------------------addIndex------------------------------------------------//
public void add(int index, T elemento){
        NoDuplo<T> noAuxiliar = getNo(index);
        NoDuplo<T> novoNo = new NoDuplo<>(elemento);
        novoNo.setNoProximo(noAuxiliar);

        if(novoNo.getNoProximo() != null){
            novoNo.setNoPrevio(noAuxiliar.getNoPrevio());
            novoNo.getNoProximo().setNoPrevio(novoNo);

        }else{
            novoNo.setNoPrevio(ultimoNo);
            ultimoNo = novoNo;
        }

        if(index == 0){
            primeiroNo = novoNo;
        }else{
            novoNo.getNoPrevio().setNoProximo(novoNo);
        }

        tamanhoLista++;
    }
    //---

    //----------------------------GetNo------------------------------------------------//
    private NoDuplo<T> getNo(int index){
    NoDuplo<T> noAuxiliar = primeiroNo;

    for(int i = 0;(i < index) &&  (noAuxiliar != null); i++){
        noAuxiliar = noAuxiliar.getNoProximo();
    }
    return noAuxiliar;
    }
    //-----


    public int size(){
        return this.tamanhoLista;
    }



}
