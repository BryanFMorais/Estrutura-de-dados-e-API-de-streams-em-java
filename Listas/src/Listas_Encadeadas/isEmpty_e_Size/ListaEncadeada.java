package Listas_Encadeadas.isEmpty_e_Size;

public class ListaEncadeada<T> {

    No<T> referencaiEntrada;

    public ListaEncadeada(){
        this.referencaiEntrada=null;
    }

    public int size(){
        int tamanhoLista = 0;
        No<T>referenciaAux= referencaiEntrada;
        while(true){
            if (referenciaAux != null){
                tamanhoLista++;
                    if(referenciaAux.getProximoNo()!=null){
                     referenciaAux = referencaiEntrada.getProximoNo();
                    }else {
                        break;
                    }
            }else{
                break;
            }

        }
        return tamanhoLista;
    }



    public boolean isEmpty(){
        return referencaiEntrada == null ? true : false;
    }


}
