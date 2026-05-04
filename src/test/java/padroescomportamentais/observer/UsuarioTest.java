package padroescomportamentais.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void deveNotificarUmSeguidor() {
        Usuario usuario = new Usuario("Gohan");
        Seguidor seguidor = new Seguidor("Seguidor 1");
        seguidor.seguir(usuario);
        usuario.postar("Minha primeira foto!");
        assertEquals("Seguidor 1, nova postagem de Usuario{nome='Gohan'}", seguidor.getUltimaNotificacao());
    }

    @Test
    void deveNotificarSeguidores() {
        Usuario usuario = new Usuario("Gohan");
        Seguidor seguidor1 = new Seguidor("Seguidor 1");
        Seguidor seguidor2 = new Seguidor("Seguidor 2");
        seguidor1.seguir(usuario);
        seguidor2.seguir(usuario);
        usuario.postar("Foto nova!");
        assertEquals("Seguidor 1, nova postagem de Usuario{nome='Gohan'}", seguidor1.getUltimaNotificacao());
        assertEquals("Seguidor 2, nova postagem de Usuario{nome='Gohan'}", seguidor2.getUltimaNotificacao());
    }

    @Test
    void naoDeveNotificarSeguidor() {
        Usuario usuario = new Usuario("Gohan");
        Seguidor seguidor = new Seguidor("Seguidor 1");
        usuario.postar("Foto nova!");
        assertEquals(null, seguidor.getUltimaNotificacao());
    }

    @Test
    void deveNotificarSeguidorUsuarioA() {
        Usuario usuarioA = new Usuario("Usuario A");
        Usuario usuarioB = new Usuario("Usuario B");
        Seguidor seguidor = new Seguidor("Seguidor 1");
        seguidor.seguir(usuarioA);
        usuarioA.postar("Post A");
        assertEquals("Seguidor 1, nova postagem de Usuario{nome='Usuario A'}", seguidor.getUltimaNotificacao());
        usuarioB.postar("Post B");
        assertEquals("Seguidor 1, nova postagem de Usuario{nome='Usuario A'}", seguidor.getUltimaNotificacao());
    }
}
