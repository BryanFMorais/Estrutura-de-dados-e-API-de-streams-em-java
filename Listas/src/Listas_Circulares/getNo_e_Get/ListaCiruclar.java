package Listas_Circulares.getNo_e_Get;

public class ListaCiruclar<T> {

    private No<T> cabeca;
    private No<T> cauda;
    private int tamanhoLista;
    //-----------------------------Get-----------------------------------------------//
    public T get(int index){
        return this.getNo(index).getConteudo();
    }


    //-----------------------------GetNo-----------------------------------------------//
    private  No<T> getNo(int index){
        if(this.isEmpty())
            throw new IndexOutOfBoundsException("a lista esta vazia");
        if (index == 0){
            return this.cauda;
        }
        No<T> noAuxiliar = this.cauda;
        for(int i = 0;(i < index)&&(noAuxiliar!= null);i++){
            noAuxiliar = noAuxiliar.getNoProximo();
        }
        return noAuxiliar;
    }


//-----------------------------size/is Empty-----------------------------------------------//
    public boolean isEmpty(){
        return this.tamanhoLista == 0 ? true : false;
    }

    public int size(){
        return this.tamanhoLista;
    }
    //--



}
