package prototype;
/**
 *
 * @author Fedra Macario
 */
public class MainPrototype {
    public static void main(String[] args) {

        // Carta base
        Carta cartaBase = new Carta("Dragon de Fuego", "Fuego", 80, 40);

        System.out.println("=== CARTA ORIGINAL ===");
        cartaBase.mostrarInfo();

        // Clona la carta base y modifica solo lo necesario
        Carta cartaClonada1 = cartaBase.clone();
        cartaClonada1.setNombre("Dragon de Hielo");
        cartaClonada1.setTipo("Hielo");
        cartaClonada1.setPoderAtaque(60);
        cartaClonada1.setPoderDefensa(70);

        Carta cartaClonada2 = cartaBase.clone();
        cartaClonada2.setNombre("Dragon Dorado");
        cartaClonada2.setPoderAtaque(100);

        //Mostrar clones
        System.out.println("\n=== CARTAS CLONADAS ===");
        cartaClonada1.mostrarInfo();
        cartaClonada2.mostrarInfo();

        System.out.println("\n=== CARTA ORIGINAL (sin cambios) ===");
        cartaBase.mostrarInfo();
    }
}
