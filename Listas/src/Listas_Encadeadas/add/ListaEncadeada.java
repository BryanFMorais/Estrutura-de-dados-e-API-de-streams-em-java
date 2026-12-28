package Listas_Encadeadas.add;

public class ListaEncadeada<T> {

    Listas_Encadeadas.add.No<T> referencaiEntrada;

    public ListaEncadeada(){
        this.referencaiEntrada=null;
    }



    //----------------------------ADD------------------------------------------------//
    public void add(T conteudo){
        No<T> novoNo = new No<>(conteudo);
        if(this.isEmpty()){
            referencaiEntrada = novoNo;
            return;
        }

        No<T> noAuxiliar = referencaiEntrada;
        for(int i = 0; i < this.size()-1;i++){
            noAuxiliar = noAuxiliar.getProximoNo();
        }
        noAuxiliar.setProximoNo(novoNo);

    }



//----------------------------is empty e size------------------------------------------------//
    public int size(){
        int tamanhoLista = 0;
        Listas_Encadeadas.add.No<T> referenciaAux= referencaiEntrada;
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
