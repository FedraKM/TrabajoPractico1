package state;
/**
 *
 * @author Fedra Macario
 */
public class MainState {
    public static void main(String[] args) {

        MaquinaExpendedora maquina = new MaquinaExpendedora("Coca-Cola", 2);
        System.out.println();

        // Intento dispensar sin moneda
        System.out.println("-- Intento dispensar sin moneda --");
        maquina.dispensar();
        maquina.mostrarEstado();
        System.out.println();

        // Flujo normal: insertar y dispensar
        System.out.println("-- Flujo normal --");
        maquina.insertarMoneda();
        maquina.dispensar();
        maquina.mostrarEstado();
        System.out.println();

        // Insertar y devolver moneda
        System.out.println("-- Insertar y arrepentirse --");
        maquina.insertarMoneda();
        maquina.devolverMoneda();
        maquina.mostrarEstado();
        System.out.println();

        // Segunda compra (ultimo stock)
        System.out.println("-- Segunda compra (ultimo stock) --");
        maquina.insertarMoneda();
        maquina.dispensar();
        maquina.mostrarEstado();
        System.out.println();

        // Sin stock
        System.out.println("-- Intento comprar sin stock --");
        maquina.insertarMoneda();
        maquina.dispensar();
        maquina.mostrarEstado();
    }
}
