package modelo;

public class Diretorio implements Comparable<Diretorio> {
    private String caminho;
    private String dono;
    private boolean oculto;

    public Diretorio(String caminho, String dono) {
        this.caminho = caminho;
        this.dono = dono;
        this.oculto = false;
    }

    public void setDono(String dono) { this.dono = dono; }
    public void setOculto(boolean oculto) { this.oculto = oculto; }

    @Override
    public int compareTo(Diretorio o) { return this.caminho.compareToIgnoreCase(o.caminho); }

    @Override
    public String toString() {
        return "[Dir: " + caminho + " | Dono: " + dono + " | Oculto: " + oculto + "]";
    }
}