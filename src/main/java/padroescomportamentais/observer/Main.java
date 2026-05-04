package padroescomportamentais.observer;

public class Main {
    public static void main(String[] args) {
        Usuario influencer = new Usuario("MegaInfluencer");
        
        Seguidor seguidor1 = new Seguidor("Joao");
        Seguidor seguidor2 = new Seguidor("Maria");
        Seguidor seguidor3 = new Seguidor("Carlos");

        System.out.println("--- Seguidores começando a seguir ---");
        seguidor1.seguir(influencer);
        seguidor2.seguir(influencer);
        seguidor3.seguir(influencer);

        System.out.println("--- Influencer postando algo ---");
        influencer.postar("Bom dia, galera! #vlog");

        System.out.println(seguidor1.getUltimaNotificacao());
        System.out.println(seguidor2.getUltimaNotificacao());
        System.out.println(seguidor3.getUltimaNotificacao());
    }
}
