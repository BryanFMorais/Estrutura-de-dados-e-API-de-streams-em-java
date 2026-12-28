package Filas.refatoração_para_embutir_o_no;

public class Fila<T> {

    private No<T> refeEntradaFila;

    public Fila() {
        this.refeEntradaFila = null;
    }

    public void enqueue(T object){
        No<T> novoNo = new No<T>(object);
        novoNo.setRefNo(refeEntradaFila);
        refeEntradaFila = novoNo;
    }

    public T first(){

        if(!this.isEmpty()){
            No<T> primeiroNo = refeEntradaFila;
            while (true){
                if(primeiroNo.getRefNo() != null){
                    primeiroNo = primeiroNo.getRefNo();
                }
                else {
                    break;}
            }
            return (T) primeiroNo.getObject();
        }
        return null;

    }

    public T dequeue(){
        if(!this.isEmpty()){
            No<T> primeiroNo = refeEntradaFila;
            No<T> noAuxiliar = refeEntradaFila;
            while (true){
                if(primeiroNo.getRefNo() != null){
                    noAuxiliar = primeiroNo;
                    primeiroNo = primeiroNo.getRefNo();
                }
                else {
                    noAuxiliar.setRefNo(null);
                    break;
                }
            }
            return (T) primeiroNo.getObject();
        }
        return null;
    }



    public boolean isEmpty(){
        if (refeEntradaFila == null){
            return true;
        }
        else{
        return false;}
    }

    @Override
    public String toString() {
        String stringRetorno = "";
        No<T> noAuxiliar = refeEntradaFila;

        if(refeEntradaFila != null){
            while(true){
                stringRetorno += "[no{Objeto=" + noAuxiliar.getObject() + "}] ---------->";
                if(noAuxiliar.getRefNo() != null){
                    noAuxiliar = noAuxiliar.getRefNo();
                }
                else{
                    stringRetorno += "null";
                    break;
                }
            }
        }
        else {
            stringRetorno = "null";
        }

        return stringRetorno;

    }


}
