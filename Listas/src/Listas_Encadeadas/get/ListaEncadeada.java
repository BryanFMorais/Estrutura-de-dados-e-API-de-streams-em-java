package Listas_Encadeadas.get;

public class ListaEncadeada<T> {

    No<T> referencaiEntrada;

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
    //----------------------------Get------------------------------------------------//

    public T get(int index){
        return getNo(index).getConteudo();
    }

    //----------------------------GetNo------------------------------------------------//

    private No<T> getNo(int index){

       validaIndice(index);

        No<T> noAuxiliar = referencaiEntrada;
        No<T> noRetorno = null;

        for(int i = 0; i < this.size()-1;i++){
            noRetorno = noAuxiliar;
            noAuxiliar = noAuxiliar.getProximoNo();

        }
        return noRetorno;
    }



//----------------------------is empty e size------------------------------------------------//
    public int size(){
        int tamanhoLista = 0;
        No<T> referenciaAux= referencaiEntrada;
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

    private void validaIndice(int index){
        if(index >= size()){
            int ultimoIndice = size() -1;
            throw new IndexOutOfBoundsException("não existe conteudo no indice"+index+"desta lista. esta lista so via ate o indice"+ultimoIndice+".");
        }
    }



    public boolean isEmpty(){
        return referencaiEntrada == null ? true : false;
    }


}
