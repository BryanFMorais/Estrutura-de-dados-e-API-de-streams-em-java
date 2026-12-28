package Filas.Utilização_da_classe_fila;

public class Fila {

    private No refeEntradaFila;

    public Fila() {
        this.refeEntradaFila = null;
    }

    public void enqueue(No novoNo){
        novoNo.setRefNo(refeEntradaFila);
        refeEntradaFila = novoNo;
    }

    public No first(){

        if(!this.isEmpty()){
            No primeiroNo = refeEntradaFila;
            while (true){
                if(primeiroNo.getRefNo() != null){
                    primeiroNo = primeiroNo.getRefNo();
                }
                else {
                    break;}
            }
            return primeiroNo;
        }
        return null;

    }

    public No dequeue(){
        if(!this.isEmpty()){
            No primeiroNo = refeEntradaFila;
            No noAuxiliar = refeEntradaFila;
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
            return primeiroNo;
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
        No noAuxiliar = refeEntradaFila;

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
