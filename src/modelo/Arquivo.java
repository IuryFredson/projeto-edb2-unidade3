package modelo;

public class Arquivo implements Comparable<Arquivo> {
    private String nomeArquivo;
    private String extensao;
    private int tamanhoBytes;

    public Arquivo(String nome, String ext, int tam) {
        this.nomeArquivo = nome;
        this.extensao = ext;
        this.tamanhoBytes = tam;
    }

    public void setExtensao(String ext) { this.extensao = ext; }
    public void setTamanhoBytes(int tam) { this.tamanhoBytes = tam; }

    @Override
    public int compareTo(Arquivo o) { return this.nomeArquivo.compareToIgnoreCase(o.nomeArquivo); }

    @Override
    public String toString() {
        return "[Arquivo: " + nomeArquivo + "." + extensao + " (" + tamanhoBytes + " bytes)]";
    }
}