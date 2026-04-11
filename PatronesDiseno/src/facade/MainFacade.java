package facade;
/**
 *
 * @author Fedra Macario
 */
public class MainFacade {
    public static void main(String[] args) {

        CinemaFacade cine = new CinemaFacade();

        // El cliente solo interactua con la Facade
        // No necesita saber nada de Proyector, Luces, etc.
        cine.verPelicula("Interstellar");

        
        cine.apagarCine();
    }
}
