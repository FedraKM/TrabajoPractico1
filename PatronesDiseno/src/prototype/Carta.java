package prototype;
/**
 *
 * @author Fedra Macario
 */
//Se clona la clase 'Carta'
public class Carta implements Cloneable{
    //Cada objeto carta tiene los siguientes atributos
    private String nombre;
    private String tipo;
    private int poderAtaque;
    private int poderDefensa;
    
    /**Cuando se crea una carta se asignan los valores a los atributos. 
     * ej: Carta carta = new Carta("Dragon", "Fuego", 80, 40);
    **/
    public Carta(String nombre, String tipo, int poderAtaque, int poderDefensa) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.poderAtaque = poderAtaque;
        this.poderDefensa = poderDefensa;
    }
    
    // Clona el objeto carta
    @Override
    public Carta clone() { //Este método devuelve un objeto de tipo Carta
        try {
            //(Carta)→lo convierte tipo Carta, super.clone()→hace una copia del objeto
            return (Carta) super.clone(); 
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("No se pudo clonar la carta", e); //Si falla, tira un error
        }
    }
    
    public void mostrarInfo() {
        System.out.println("------------------------------");
        System.out.println("Carta    : " + nombre);
        System.out.println("Tipo     : " + tipo);
        System.out.println("Ataque   : " + poderAtaque);
        System.out.println("Defensa  : " + poderDefensa);
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPoderAtaque() {
        return poderAtaque;
    }

    public int getPoderDefensa() {
        return poderDefensa;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPoderAtaque(int poderAtaque) {
        this.poderAtaque = poderAtaque;
    }

    public void setPoderDefensa(int defensa) {
        this.poderDefensa = defensa;
    }
}
