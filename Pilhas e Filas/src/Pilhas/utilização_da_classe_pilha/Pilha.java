package Pilhas.utilização_da_classe_pilha;

public class Pilha {

    private No refNoEntradaPilha;

    public Pilha() {
        this.refNoEntradaPilha = null;
    }

    public void push(No novoNo){
        No refAuxiliar = refNoEntradaPilha;
        refNoEntradaPilha = novoNo;
        refNoEntradaPilha.setRefNo(refAuxiliar);
    }

    public No pop(){
        if(!this.isEmpty()){
            No noPoped = refNoEntradaPilha;
            refNoEntradaPilha = refNoEntradaPilha.getRefNo();
            return noPoped;
        }
        return null;
    }

    public No top(){
        return refNoEntradaPilha;

    }

    public boolean isEmpty(){
        if(refNoEntradaPilha == null){
            return true;
        }
        return false;
    }

    @Override
    public String toString(){

        String stringRetorno = "________________________\n";
        stringRetorno += "       pilha\n";
        stringRetorno += "       pilha\n";
        stringRetorno = "________________________\n";


        No noAuxiliar = refNoEntradaPilha;

        while (true){
            if(noAuxiliar != null){
                stringRetorno += "[No{dado="+noAuxiliar.getDado() +"}]\n";
                noAuxiliar= noAuxiliar.getRefNo();

            }else{
                break;
            }
        }

        stringRetorno +="===============\n";

        return stringRetorno;


    }


}
