package padroescomportamentais.observer;

import java.util.Observable;
import java.util.Observer;

public class Seguidor implements Observer {

    private String nome;
    private String ultimaNotificacao;

    public Seguidor(String nome) {
        this.nome = nome;
    }

    public String getUltimaNotificacao() {
        return this.ultimaNotificacao;
    }

    public void seguir(Usuario usuario) {
        usuario.addObserver(this);
    }

    @Override
    public void update(Observable usuario, Object arg) {
        this.ultimaNotificacao = this.nome + ", nova postagem de " + usuario.toString();
    }
}
