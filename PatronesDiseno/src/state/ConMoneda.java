package state;
/**
 *
 * @author Fedra Macario
 */
public class ConMoneda implements Estado {
    private MaquinaExpendedora maquina;

    public ConMoneda(MaquinaExpendedora maquina) {
        this.maquina = maquina;
    }

    @Override
    public void insertarMoneda() {
        System.out.println("Ya hay una moneda insertada.");
    }

    @Override
    public void devolverMoneda() {
        System.out.println("Moneda devuelta.");
        maquina.setEstado(maquina.getSinMoneda());
    }

    @Override
    public void dispensar() {
        if (maquina.getStock() > 0) {
            System.out.println("Dispensando " + maquina.getProducto() + "...");
            maquina.setEstado(maquina.getDispensando());
            maquina.dispensar(); // ejecuta la entrega en estado Dispensando
        } else {
            System.out.println("Sin stock. Se devuelve la moneda.");
            maquina.setEstado(maquina.getSinMoneda());
        }
    }
}
