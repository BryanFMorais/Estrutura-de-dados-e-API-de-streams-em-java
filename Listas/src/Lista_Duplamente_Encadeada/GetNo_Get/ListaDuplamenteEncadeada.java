package Lista_Duplamente_Encadeada.GetNo_Get;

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
        return tamanhoLista;
    }



}
