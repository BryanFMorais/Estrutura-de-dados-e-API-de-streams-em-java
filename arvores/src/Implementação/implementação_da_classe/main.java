package Implementação.implementação_da_classe;

public class main {
    static void main(String[] args) {

        ArvoreBinaria<ObJ> minhaArvore = new ArvoreBinaria<>();
        minhaArvore.inserir(new ObJ(13));
        minhaArvore.inserir(new ObJ(10));
        minhaArvore.inserir(new ObJ(25));
        minhaArvore.inserir(new ObJ(2));
        minhaArvore.inserir(new ObJ(12));
        minhaArvore.inserir(new ObJ(20));
        minhaArvore.inserir(new ObJ(31));
        minhaArvore.inserir(new ObJ(29));


        minhaArvore.exibirInOrdem();
        minhaArvore.exibirPreOrdem();
        minhaArvore.exibirPosOrdem();
    }
}
