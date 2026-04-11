package state;

/**
 *
 * @author Fedra Macario
 */
public class MaquinaExpendedora {
    // Son objetos que representan cada estado posible
    private Estado sinMoneda;
    private Estado conMoneda;
    private Estado dispensando;

    // Estado actual
    private Estado estadoActual;

    private String producto;
    private int stock;

    //Guarda producto y stock, crea todos los estados y arranca en SinMoneda
    public MaquinaExpendedora(String producto, int stock) {
        this.producto    = producto;
        this.stock       = stock;

        sinMoneda   = new SinMoneda(this);
        conMoneda   = new ConMoneda(this);
        dispensando = new Dispensando(this);

        // Estado inicial
        estadoActual = sinMoneda;

        System.out.println("Maquina lista. Producto: " + producto + " | Stock: " + stock);
    }

    // Delega la accion al estado actual
    public void insertarMoneda() { 
        estadoActual.insertarMoneda(); 
    }
    
    public void devolverMoneda() { 
        estadoActual.devolverMoneda(); 
    }

    public void dispensar() { 
        estadoActual.dispensar(); 
    }

    // Getters de estados (para que los estados puedan hacer transiciones)
    public Estado getSinMoneda()   { return sinMoneda; }
    public Estado getConMoneda()   { return conMoneda; }
    public Estado getDispensando() { return dispensando; }

    // Permite cambiar de estado
    public void setEstado(Estado nuevoEstado) { this.estadoActual = nuevoEstado; }

    public String getProducto() { return producto; }

    public int getStock() { return stock; }

    public void reducirStock() {
        if (stock > 0) stock--;
    }

    public void mostrarEstado() {
        System.out.println("[Estado actual: " + estadoActual.getClass().getSimpleName()
                + " | Stock: " + stock + "]");
    }
}
