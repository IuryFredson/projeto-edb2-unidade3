package estrutura;

public class ArvoreAVL<T extends Comparable<T>> {

    private class No {
        T dado;
        No esquerda, direita;
        int altura;

        No(T dado) {
            this.dado = dado;
            this.altura = 1;
        }
    }

    private No raiz;

    public void inserir(T dado) {
        raiz = inserir(raiz, dado);
    }

    private No inserir(No no, T dado) {
        if (no == null) return new No(dado);

        int cmp = dado.compareTo(no.dado);
        if (cmp < 0) no.esquerda = inserir(no.esquerda, dado);
        else if (cmp > 0) no.direita = inserir(no.direita, dado);
        else return no;

        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
        return balancear(no);
    }

    public T buscar(T chave) {
        return buscar(raiz, chave);
    }

    private T buscar(No no, T chave) {
        if (no == null) return null;
        int cmp = chave.compareTo(no.dado);
        if (cmp < 0) return buscar(no.esquerda, chave);
        else if (cmp > 0) return buscar(no.direita, chave);
        else return no.dado;
    }

    public void remover(T chave) {
        raiz = remover(raiz, chave);
    }

    private No remover(No no, T chave) {
        if (no == null) return null;

        int cmp = chave.compareTo(no.dado);
        if (cmp < 0) {
            no.esquerda = remover(no.esquerda, chave);
        } else if (cmp > 0) {
            no.direita = remover(no.direita, chave);
        } else {
            if (no.esquerda == null || no.direita == null) {
                no = (no.esquerda != null) ? no.esquerda : no.direita;
            } else {
                No temp = menorNo(no.direita);
                no.dado = temp.dado;
                no.direita = remover(no.direita, temp.dado);
            }
        }

        if (no == null) return null;
        no.altura = 1 + Math.max(altura(no.esquerda), altura(no.direita));
        return balancear(no);
    }

    public void imprimir() {
        if (raiz == null) System.out.println("(Árvore vazia)");
        else imprimir(raiz, "", true);
    }

    private void imprimir(No no, String prefixo, boolean isFim) {
        if (no != null) {
            System.out.println(prefixo + (isFim ? "└── " : "├── ") + no.dado);
            imprimir(no.esquerda, prefixo + (isFim ? "    " : "│   "), false);
            imprimir(no.direita, prefixo + (isFim ? "    " : "│   "), true);
        }
    }

    private int altura(No no) { return no == null ? 0 : no.altura; }

    private int getBalanceamento(No no) { return no == null ? 0 : altura(no.esquerda) - altura(no.direita); }

    private No balancear(No no) {
        int bal = getBalanceamento(no);
        if (bal > 1 && getBalanceamento(no.esquerda) >= 0) return rotacionarDireita(no);
        if (bal > 1 && getBalanceamento(no.esquerda) < 0) {
            no.esquerda = rotacionarEsquerda(no.esquerda);
            return rotacionarDireita(no);
        }
        if (bal < -1 && getBalanceamento(no.direita) <= 0) return rotacionarEsquerda(no);
        if (bal < -1 && getBalanceamento(no.direita) > 0) {
            no.direita = rotacionarDireita(no.direita);
            return rotacionarEsquerda(no);
        }
        return no;
    }

    private No rotacionarDireita(No y) {
        No x = y.esquerda;
        No T2 = x.direita;
        x.direita = y;
        y.esquerda = T2;
        y.altura = Math.max(altura(y.esquerda), altura(y.direita)) + 1;
        x.altura = Math.max(altura(x.esquerda), altura(x.direita)) + 1;
        return x;
    }

    private No rotacionarEsquerda(No x) {
        No y = x.direita;
        No T2 = y.esquerda;
        y.esquerda = x;
        x.direita = T2;
        x.altura = Math.max(altura(x.esquerda), altura(x.direita)) + 1;
        y.altura = Math.max(altura(y.esquerda), altura(y.direita)) + 1;
        return y;
    }

    private No menorNo(No no) {
        No atual = no;
        while (atual.esquerda != null) atual = atual.esquerda;
        return atual;
    }
}