package modelo;

public class Usuario implements Comparable<Usuario> {
    private String login;
    private String nome;
    private String senha;

    public Usuario(String login, String nome, String senha) {
        this.login = login;
        this.nome = nome;
        this.senha = senha;
    }

    public String getLogin() { return login; }

    public void setNome(String nome) { this.nome = nome; }
    public void setSenha(String senha) { this.senha = senha; }

    @Override
    public int compareTo(Usuario o) { return this.login.compareToIgnoreCase(o.login); }

    @Override
    public String toString() {
        return "[Usuario: " + login + " | Nome: " + nome + "]";
    }
}