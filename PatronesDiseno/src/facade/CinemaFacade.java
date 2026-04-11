package facade;
/**
 *
 * @author Fedra Macario
 */
public class CinemaFacade {
    private Proyector proyector;
    private SistemaLuces luces;
    private Persianas persianas;
    private SistemaSonido sonido;

    //Cuando se crea la facade, crea automáticamente todos los sistemas
    public CinemaFacade() {
        this.proyector = new Proyector();
        this.luces     = new SistemaLuces();
        this.persianas = new Persianas();
        this.sonido    = new SistemaSonido();
    }

    // Un solo metodo que coordina todos los subsistemas
    public void verPelicula(String titulo) {
        System.out.println(">>> Preparando el cine para: " + titulo);
        persianas.bajar();
        luces.bajarIntensidad();
        proyector.encender();
        sonido.activarSurroundSound();
        System.out.println(">>> ¡Disfruta la pelicula!\n");
    }

    public void apagarCine() {
        System.out.println(">>> Apagando el sistema de cine...");
        sonido.apagar();
        proyector.apagar();
        persianas.subir();
        luces.encenderNormal();
        System.out.println(">>> Cine apagado. ¡Hasta la proxima!");
    }
}
