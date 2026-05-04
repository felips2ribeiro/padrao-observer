package padroescomportamentais.observer;

import java.util.Observable;

public class Usuario extends Observable {

    private String nome;
    private String ultimaPostagem;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void postar(String conteudo) {
        this.ultimaPostagem = conteudo;
        setChanged();
        notifyObservers();
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
