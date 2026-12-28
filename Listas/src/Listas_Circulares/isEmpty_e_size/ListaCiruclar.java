package Listas_Circulares.isEmpty_e_size;

public class ListaCiruclar<T> {

    private No<T> cabeca;
    private No<T> caauda;
    private int tamanhoLista;
//-----------------------------size/is Empty-----------------------------------------------//
    public boolean isEmpty(){
        return this.tamanhoLista == 0 ? true : false;
    }

    public int size(){
        return this.tamanhoLista;
    }
    //--



}
