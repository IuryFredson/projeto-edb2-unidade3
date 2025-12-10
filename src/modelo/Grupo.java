package modelo;

public class Grupo implements Comparable<Grupo> {
    private String nomeGrupo;
    private int nivelPermissao;
    private String descricao;

    public Grupo(String nome, int nivel, String descricao) {
        this.nomeGrupo = nome;
        this.nivelPermissao = nivel;
        this.descricao = descricao;
    }

    public void setNivelPermissao(int nivel) { this.nivelPermissao = nivel; }
    public void setDescricao(String desc) { this.descricao = desc; }

    @Override
    public int compareTo(Grupo o) { return this.nomeGrupo.compareToIgnoreCase(o.nomeGrupo); }

    @Override
    public String toString() {
        return "[Grupo: " + nomeGrupo + " | Nvl: " + nivelPermissao + " | Desc: " + descricao + "]";
    }
}