package Listas_Encadeadas.remove;

import java.util.concurrent.LinkedBlockingDeque;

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
    //----------------------------Remove------------------------------------------------//

    public T remove(int index){
        No<T> noPivor = this.getNo(index);
        if(index == 0){
            referencaiEntrada = noPivor.getProximoNo();
            return noPivor.getConteudo();
        }

        No<T> noAnterior = getNo(index - 1);
        noAnterior.setProximoNo(noPivor.getProximoNo());
        return noPivor.getConteudo();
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

    //----------------------------ToString------------------------------------------------//


    @Override
    public String toString() {
        String strRetorno = "";
        No<T> noAuxiliar = referencaiEntrada;
        for(int i = 0; i<this.size();i++){
            strRetorno += "No{conteudo"+noAuxiliar.getConteudo()+"}]---->";
            noAuxiliar = noAuxiliar.getProximoNo();
        }
        strRetorno += "null";
        return strRetorno;
    }



}
