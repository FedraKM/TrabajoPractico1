package state;
/**
 *
 * @author Fedra Macario
 */
public class SinMoneda implements Estado {
    private MaquinaExpendedora maquina;

    public SinMoneda(MaquinaExpendedora maquina) {
        this.maquina = maquina;
    }

    @Override
    public void insertarMoneda() {
        System.out.println("Moneda insertada. Ahora puedes dispensar.");
        maquina.setEstado(maquina.getConMoneda());
    }

    @Override
    public void devolverMoneda() {
        System.out.println("No hay moneda para devolver.");
    }

    @Override
    public void dispensar() {
        System.out.println("Primero inserta una moneda.");
    }
}
