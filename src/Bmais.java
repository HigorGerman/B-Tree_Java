public class Bmais {
    private No raiz;
    private int n; // A ordem da árvore

    public  Bmais(int n) {
        this.raiz = null;
        this.n = n;
    }

    // --- Item A: Exibir apenas as folhas ---
    public void exibirFolhas() {
        if (this.raiz == null) {
            System.out.println("Arvore vazia");
        } else {
            No atual = this.raiz;
            while (!atual.isFolha()) {
                atual = atual.getvLig(0);
            }

            System.out.println("Exibindo Folhas (Lista Encadeada):");

            while (atual != null) {
                System.out.print("[");
                for (int i = 0; i < atual.getTl(); i++) {
                    System.out.print(atual.getvInfo(i) + (i < atual.getTl()-1 ? "," : ""));
                }
                System.out.print("] -> ");
                atual = atual.getProx();
            }
            System.out.println("null");
        }
    }

    // --- Item B: In-Ordem Recursivo ---
    public void in_ordem() {
        System.out.println("Exibindo In-Ordem (Estrutura Recursiva):");
        if (this.raiz != null) {
            in_ordem(this.raiz);
        } else {
            System.out.println("Arvore vazia");
        }
        System.out.println();
    }

    private void in_ordem(No no) {
        if (no != null) {
            if (no.isFolha()) {
                for (int i = 0; i < no.getTl(); i++) {
                    System.out.print(no.getvInfo(i) + " ");
                }
            } else {
                for (int i = 0; i < no.getTl(); i++) {
                    in_ordem(no.getvLig(i));
                }
                in_ordem(no.getvLig(no.getTl()));
            }
        }
    }

    // --- Métodos Auxiliares de Busca ---

    private No navegarAteFolha(int info) {
        No atual = this.raiz;
        if (atual != null) {
            while (!atual.isFolha()) {
                int pos = atual.procurarPosicao(info);
                atual = atual.getvLig(pos);
            }
        }
        return atual;
    }

    private No localizarPai(No folha, int info) {
        No no = this.raiz;
        No pai = null;


        while (no != folha) {
            pai = no;
            int pos = no.procurarPosicao(info);
            no = no.getvLig(pos);
        }
        return pai;
    }

    // --- Lógica de Inserção e Split ---

    private void split(No no, No pai) {
        No irmao = new No(this.n);
        irmao.setFolha(no.isFolha());

        int meio = no.getTl() / 2;
        int elementoMeio = no.getvInfo(meio);

        if (no.isFolha()) {
            int posIrmao = 0;
            for (int i = meio; i < no.getTl(); i++) {
                irmao.setvInfo(posIrmao, no.getvInfo(i));
                irmao.setvPos(posIrmao, no.getvPos(i));
                irmao.setTl(irmao.getTl() + 1);
                posIrmao++;
            }
            no.setTl(meio);

            irmao.setProx(no.getProx());
            no.setProx(irmao);

        } else {
            int posIrmao = 0;
            for (int i = meio + 1; i < no.getTl(); i++) {
                irmao.setvInfo(posIrmao, no.getvInfo(i));
                irmao.setvLig(posIrmao, no.getvLig(i));
                irmao.setTl(irmao.getTl() + 1);
                posIrmao++;
            }
            irmao.setvLig(irmao.getTl(), no.getvLig(no.getTl()));
            no.setTl(meio);
        }

        if (no == this.raiz) {
            No novaRaiz = new No(this.n);
            novaRaiz.setFolha(false);
            novaRaiz.setvInfo(0, elementoMeio);
            novaRaiz.setvLig(0, no);
            novaRaiz.setvLig(1, irmao);
            novaRaiz.setTl(1);
            this.raiz = novaRaiz;
        } else {
            int pos = pai.procurarPosicao(elementoMeio);
            pai.remanejar(pos);
            pai.setvInfo(pos, elementoMeio);
            pai.setvLig(pos + 1, irmao);
            pai.setTl(pai.getTl() + 1);

            if (pai.getTl() >= this.n) {
                No avo = localizarPai(pai, pai.getvInfo(0));
                split(pai, avo);
            }
        }
    }

    public void inserir(int info, int posArq) {
        if (this.raiz == null) {
            this.raiz = new No(info, posArq, this.n);
        } else {
            No folha = navegarAteFolha(info);
            int pos = folha.procurarPosicao(info);
            folha.remanejar(pos);
            folha.setvInfo(pos, info);
            folha.setvPos(pos, posArq);
            folha.setTl(folha.getTl() + 1);

            if (folha.getTl() >= this.n) {
                No pai = localizarPai(folha, info);
                split(folha, pai);
            }
        }
    }
}