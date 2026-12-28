    //REMOVE
    public void remover(T conteudo){
    try {
    BinNo<T> atual = this.raiz;
    BinNo<T> pai = null;
    BinNo<T> filho = null;
    BinNo<T> temp = null;
            while(atual != null && !atual.getConteudo().equals(conteudo)){
                pai = atual;
                if (conteudo.compareTo(atual.getConteudo())< 0 ){
                    atual = atual.getNoEsq();
                }else {atual = atual.getNoDir();}
            }
            if(atual == null){System.out.println("conteudo nao encontrado. bloco try");}
            if(pai == null){
                if(atual.getNoDir()==null){
                    this.raiz = raiz.getNoEsq();
                }else if (atual.getNoEsq()==null){
                    this.raiz = raiz.getNoDir();
                }else{
                    for(temp = atual,filho = atual.getNoEsq();
                        filho.getNoDir()!=null;
                        temp = filho, filho = filho.getNoEsq()
                    )
                    if(filho != atual.getNoEsq()){
                        temp.setNoDir(filho.getNoEsq());
                        filho.setNoEsq(raiz.getNoEsq());
                    }
                }
                filho.setNoDir(raiz.getNoDir());
                raiz = filho;
            }
            else if(atual.getNoDir()== null){
            } else if (atual.getNoEsq()== null) {
            }else{
            }
        }catch (NullPointerException erro){
            System.out.println("conteudo nao encontrado. bloco catch");
        }
    }