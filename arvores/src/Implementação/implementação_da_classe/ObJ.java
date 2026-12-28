package Implementação.implementação_da_classe;

import java.util.Objects;

public class ObJ extends ObjArvore<ObJ> {

    Integer meuValor;

    public ObJ(Integer meuValor){
        this.meuValor = meuValor;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ObJ obJ = (ObJ) o;
        return Objects.equals(meuValor, obJ.meuValor);
    }

    @Override
    public int hashcode() {
        return Objects.hashCode(meuValor);
    }

    @Override
    public int compareTo(ObJ outro) {
        int i = 0;

        if (this.meuValor > outro.meuValor) {
            i=1;
        }else if(this.meuValor < outro.meuValor){
            i = -1;
        }
        return  i;
    }

    @Override
    public String toString() {
     return meuValor.toString();
    }
}
