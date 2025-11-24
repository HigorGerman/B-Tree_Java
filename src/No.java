public class No {
    private int[] vInfo;
    private int[] vPos;
    private No[] vLig;
    private int tl;

    private boolean folha;
    private No prox;


    public No(int n) {
        this.vInfo = new int[n];
        this.vPos = new int[n];
        this.vLig = new No[n + 1];
        this.tl = 0;
        this.folha = true;
        this.prox = null;
    }

    public No(int info, int posArq, int n) {
        this(n);
        this.vInfo[0] = info;
        this.vPos[0] = posArq;
        this.tl = 1;
        this.folha = true;
    }

    public int procurarPosicao(int info) {
        int pos = 0;
        while (pos < this.tl && info > this.vInfo[pos]) {
            pos++;
        }
        return pos;
    }

    public void remanejar(int pos) {
        this.vLig[this.tl + 1] = this.vLig[this.tl];

        for (int i = this.tl; i > pos; i--) {
            this.vInfo[i] = this.vInfo[i - 1];
            this.vPos[i] = this.vPos[i - 1];
            this.vLig[i] = this.vLig[i - 1];
        }
    }

    // --- Getters e Setters ---
    public int getvInfo(int p) { return this.vInfo[p]; }
    public void setvInfo(int p, int info) { this.vInfo[p] = info; }

    public int getvPos(int p) { return this.vPos[p]; }
    public void setvPos(int p, int posArq) { this.vPos[p] = posArq; }

    public No getvLig(int p) { return this.vLig[p]; }
    public void setvLig(int p, No lig) { this.vLig[p] = lig; }

    public int getTl() { return this.tl; }
    public void setTl(int tl) { this.tl = tl; }

    public boolean isFolha() { return folha; }
    public void setFolha(boolean folha) { this.folha = folha; }

    public No getProx() { return prox; }
    public void setProx(No prox) { this.prox = prox; }
}