package Lista_Duplamente_Encadeada.add;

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
