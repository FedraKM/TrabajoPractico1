package state;
/**
 *
 * @author Fedra Macario
 */
public class Dispensando implements Estado {
    private MaquinaExpendedora maquina;

    public Dispensando(MaquinaExpendedora maquina) {
        this.maquina = maquina;
    }

    @Override
    public void insertarMoneda() {
        System.out.println("Espera, estamos dispensando tu producto.");
    }

    @Override
    public void devolverMoneda() {
        System.out.println("No se puede devolver mientras se dispensa.");
    }

    @Override
    public void dispensar() {
        maquina.reducirStock();
        System.out.println("¡" + maquina.getProducto() + " entregado! Stock restante: " + maquina.getStock());
        maquina.setEstado(maquina.getSinMoneda());
    }
}
