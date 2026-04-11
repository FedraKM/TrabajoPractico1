# 🧩 Patrones de Diseño 

>**Materia:** Programación Avanzada
>> **IDE:** Apache NetBeans
>> > **Lenguaje:** Java
>> > > **Alumna:** *Fedra Macario*

---

## 📋 Contenido

| # | Patrón | Tipo | Ejemplo implementado |
|---|--------|------|----------------------|
| 1 | [Prototype](#1-patrón-de-creación--prototype) | Creación | Cartas de un juego coleccionable |
| 2 | [Facade](#2-patrón-de-estructura--facade) | Estructura | Consola de cine en casa |
| 3 | [State](#3-patrón-de-comportamiento--state) | Comportamiento | Máquina expendedora |

---

## 1. Patrón de Creación — Prototype

### ¿Qué es?

El patrón **Prototype** es un patrón de diseño de creación cuyo objetivo es permitir la creación de nuevos objetos **copiando o clonando un objeto ya existente**, en lugar de instanciarlos desde cero utilizando el operador `new` y pasando todos los parámetros nuevamente.

La idea principal es que el objeto original actúa como un **prototipo** (una plantilla base), y a partir de él se generan copias que pueden ser modificadas de forma independiente sin afectar al original ni a las demás copias.

El nombre del patrón viene del concepto de "prototipo" en diseño industrial: antes de fabricar miles de piezas, se fabrica un prototipo, se verifica, y luego se replica. En software ocurre lo mismo: se construye un objeto base y se replica cuando se necesita uno similar.

---

### Contexto y problema que resuelve

Un ejemplo es cuando se está desarrollando un videojuego de cartas coleccionables (como Pokémon o Magic: The Gathering). El juego tiene cientos de cartas, pero muchas comparten la misma base: mismo tipo, misma rareza, mismas estadísticas base. Sin el patrón Prototype, el código para crear cada carta se vería así:

```java
Carta carta1 = new Carta("Dragon de Fuego", "Fuego", 80, 40);
Carta carta2 = new Carta("Dragon de Fuego", "Fuego", 80, 40); // igual que carta1
Carta carta3 = new Carta("Dragon de Fuego", "Fuego", 85, 40); // solo cambia el ataque
Carta carta4 = new Carta("Dragon de Fuego", "Fuego", 80, 45); // solo cambia la defensa
```

Este enfoque tiene varios problemas:
- Se repite mucha información que no cambia entre objetos similares.
- Si la construcción del objeto fuera más compleja (con acceso a base de datos, cálculos iniciales, etc.), el costo de crear cada objeto sería muy alto.
- Es difícil de mantener: si cambia un atributo base, hay que actualizarlo en todos los lugares.

Con Prototype, se crea **un solo objeto base** y se clonan copias que solo modifican lo que necesitan.

---

### ¿Cómo se implementa en Java?

Java tiene soporte nativo para este patrón a través de la interfaz `Cloneable` y el método `clone()` de la clase `Object`.

**Paso 1:** La clase que se desea clonar debe implementar la interfaz `Cloneable`.

**Paso 2:** Se sobreescribe el método `clone()` para que sea público y retorne el tipo correcto.

**Paso 3:** Dentro de `clone()`, se llama a `super.clone()` que realiza la copia del objeto.

**Paso 4:** Desde el cliente, en lugar de usar `new`, se usa `objeto.clone()`.

```java
public class Carta implements Cloneable {

    private String nombre;
    private String tipo;
    private int poderAtaque;
    private int poderDefensa;

    @Override
    public Carta clone() {
        try {
            return (Carta) super.clone(); // copia todos los atributos
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
```

Uso desde el cliente:

```java
Carta cartaBase  = new Carta("Dragon de Fuego", "Fuego", 80, 40);

Carta cartaClon1 = cartaBase.clone();   // copia exacta
cartaClon1.setNombre("Dragon de Hielo");
cartaClon1.setTipo("Hielo");

Carta cartaClon2 = cartaBase.clone();   // otra copia independiente
cartaClon2.setPoderAtaque(100);         // solo se modifica el ataque
```

La carta original (`cartaBase`) **no se modifica** en ningún momento.

---

### ¿Qué ventajas tiene?

- **Evita la repetición de código:** no hace falta repetir todos los parámetros del constructor para crear objetos similares. Solo se indica lo que cambia respecto al prototipo.
- **Independencia entre copias:** cada objeto clonado es completamente independiente del original. Modificar una copia no afecta al prototipo ni a las demás copias.
- **Flexibilidad en tiempo de ejecución:** se puede clonar cualquier objeto dinámicamente, sin necesidad de conocer su clase concreta en tiempo de compilación.
- **Mejor rendimiento:** si la creación de un objeto es costosa (requiere acceso a disco, red o base de datos para inicializarse), clonar es significativamente más rápido que volver a construirlo desde cero.
- **Facilita la configuración:** se pueden tener distintos prototipos preconfigurados y clonar el más adecuado según la situación.

### ¿Qué desventajas tiene?

- **Copia superficial vs. copia profunda:** el método `super.clone()` hace una copia superficial, lo que significa que los atributos que son referencias a otros objetos (listas, clases propias) no se clonan, sino que la copia y el original comparten la misma referencia. En esos casos hay que implementar una copia profunda manualmente.
- **Complejidad oculta:** puede no ser evidente para quien lee el código que un objeto fue clonado y no construido normalmente.

### ¿Cuándo usarlo?

- Cuando se necesitan muchos objetos con atributos similares y solo pequeñas diferencias entre ellos.
- Cuando la construcción de un objeto es costosa en términos de tiempo o recursos.
- En editores gráficos donde el usuario puede duplicar elementos visuales.
- En videojuegos para generar enemigos, ítems o cartas a partir de plantillas base.
- En sistemas de configuración donde se quiere partir de una configuración base y ramificarla.

---

## 2. Patrón de Estructura — Facade

### ¿Qué es?

El patrón **Facade** (del francés *fachada*) es un patrón de diseño estructural que proporciona una **interfaz simplificada y unificada** para un conjunto de interfaces más complejas dentro de un subsistema o librería.

La Facade no agrega funcionalidad nueva ni reemplaza a los subsistemas internos. Su único trabajo es **simplificar** el acceso a ellos, actuando como una "puerta de entrada" que coordina el trabajo de varios componentes internos de manera transparente para el cliente.

Una buena analogía del mundo real es encender un auto moderno: el conductor solo gira la llave o presiona un botón, pero por detrás se coordinan el sistema de inyección de combustible, el encendido, la bomba de aceite, el alternador y decenas de sensores. El conductor interactúa con una interfaz simple (la Facade) que oculta toda esa complejidad.

---

### Contexto y problema que resuelve

Se modela un sistema de **cine en casa**. Para ver una película, el usuario tiene que coordinar cuatro sistemas distintos:

1. Bajar las persianas.
2. Reducir la intensidad de las luces al mínimo.
3. Encender el proyector.
4. Activar el sistema de sonido surround.

Sin la Facade, el código del cliente tendría que conocer y coordinar cada subsistema manualmente:

```java
Persianas persianas  = new Persianas();
SistemaLuces luces   = new SistemaLuces();
Proyector proyector  = new Proyector();
SistemaSonido sonido = new SistemaSonido();

persianas.bajar();
luces.bajarIntensidad();
proyector.encender();
sonido.activarSurroundSound();
```

Esto tiene varios problemas:
- El cliente necesita conocer en detalle cada subsistema y el **orden correcto** en que deben activarse.
- Si se agrega un nuevo componente, hay que modificar el código del cliente.
- Si el orden de las operaciones cambia, hay que buscar y actualizar todos los lugares donde se usa.
- El código se vuelve difícil de leer y de mantener.

Con la Facade, toda esa complejidad queda encapsulada en un único método:

```java
CinemaFacade cine = new CinemaFacade();
cine.verPelicula("Interstellar"); // un solo método coordina todo
```

---

### ¿Cómo se implementa en Java?

**Paso 1:** Identificar los subsistemas involucrados y crear una clase para cada uno con su propia lógica.

**Paso 2:** Crear la clase `Facade` con referencias a todos los subsistemas.

**Paso 3:** Definir métodos de alto nivel en la Facade que coordinen las llamadas a los subsistemas en el orden correcto.

**Paso 4:** El cliente solo instancia y usa la Facade; no interactúa con los subsistemas directamente.

```java
public class CinemaFacade {

    private Proyector    proyector = new Proyector();
    private SistemaLuces luces     = new SistemaLuces();
    private Persianas    persianas = new Persianas();
    private SistemaSonido sonido   = new SistemaSonido();

    public void verPelicula(String titulo) {
        System.out.println("Preparando el cine para: " + titulo);
        persianas.bajar();
        luces.bajarIntensidad();
        proyector.encender();
        sonido.activarSurroundSound();
    }

    public void apagarCine() {
        sonido.apagar();
        proyector.apagar();
        persianas.subir();
        luces.encenderNormal();
    }
}
```

---

### ¿Qué ventajas tiene?

- **Simplicidad para el cliente:** el cliente no necesita conocer los subsistemas internos ni el orden en que deben coordinarse. Solo conoce y usa la Facade.
- **Bajo acoplamiento:** si un subsistema cambia internamente (por ejemplo, el proyector pasa a tener un método `iniciar()` en lugar de `encender()`), solo hay que actualizar la Facade. El cliente no se ve afectado en absoluto.
- **Mejor organización:** agrupa y centraliza la lógica de coordinación entre subsistemas en un único lugar del código.
- **Facilita el testing:** se puede simular (mockear) la Facade completa para testear el cliente sin activar los subsistemas reales.
- **Legibilidad:** el código cliente pasa de múltiples líneas técnicas a una sola línea expresiva y clara.

### ¿Qué desventajas tiene?

- **Puede convertirse en un "objeto dios":** si no se diseña con cuidado, la Facade puede crecer demasiado y volverse una clase que hace demasiadas cosas, violando el principio de responsabilidad única.
- **Puede ocultar demasiada funcionalidad:** si el cliente necesita control fino sobre los subsistemas internos, la Facade puede resultar limitante. Sin embargo, los subsistemas siguen siendo accesibles directamente cuando se necesitan.

### ¿Cuándo usarlo?

- Cuando un sistema tiene muchos componentes interconectados y se quiere exponer una interfaz simple para las operaciones más comunes.
- Cuando se quiere desacoplar al cliente de los detalles de implementación interna de un sistema complejo.
- Cuando se integran librerías externas o APIs complejas y se quiere envolverlas en una interfaz propia más simple y controlada.
- En arquitecturas por capas: por ejemplo, una Facade de "servicios" que coordina la lógica de negocio, el acceso a datos y las validaciones sin exponer esa complejidad a la capa de presentación.

---

## 3. Patrón de Comportamiento — State

### ¿Qué es?

El patrón **State** es un patrón de diseño de comportamiento que permite que un objeto **modifique su comportamiento de forma dinámica cuando su estado interno cambia**. Desde afuera, el objeto parece cambiar de clase según el estado en que se encuentre, aunque en realidad es siempre el mismo objeto.

La idea central es eliminar las cadenas de `if/else` o bloques `switch` que verifican el estado actual antes de ejecutar cada acción. En su lugar, cada estado posible del objeto se encapsula en su **propia clase**, y el comportamiento queda distribuido entre esas clases de forma ordenada, clara y extensible.

Una analogía cotidiana es un **semáforo**: no hace distintas cosas dependiendo de una variable `color` inspeccionada con `if/else`. Cada color *es* un estado con su propio comportamiento definido (Verde → los autos avanzan, Amarillo → los autos se preparan, Rojo → los autos se detienen), y el semáforo simplemente delega al estado actual.

---

### Contexto y problema que resuelve

Se modela una **máquina expendedora** con tres estados posibles:

- `SinMoneda`: la máquina espera que se inserte dinero. Si se intenta dispensar, muestra un aviso.
- `ConMoneda`: se insertó una moneda. Se puede dispensar o pedir la devolución.
- `Dispensando`: el producto está siendo entregado. No se puede interrumpir.

Sin el patrón State, la clase tendría que manejar cada acción con múltiples condicionales anidados:

```java
public void dispensar() {
    if (estadoActual.equals("SinMoneda")) {
        System.out.println("Primero inserta una moneda.");
    } else if (estadoActual.equals("ConMoneda")) {
        if (stock > 0) {
            System.out.println("Dispensando...");
            estadoActual = "SinMoneda";
        } else {
            System.out.println("Sin stock.");
        }
    } else if (estadoActual.equals("Dispensando")) {
        System.out.println("Ya estamos dispensando, espera.");
    }
}
```

Y esta misma estructura se repetiría para `insertarMoneda()` y `devolverMoneda()`. El resultado es una clase con condicionales dispersos en todos sus métodos, difícil de leer, de testear y especialmente de extender: si se agrega un nuevo estado como `EnMantenimiento`, hay que revisar y modificar cada método de la clase.

Con el patrón State, cada estado encapsula su propia lógica de forma aislada:

```java
// En estado SinMoneda, intentar dispensar solo muestra un aviso
public class SinMoneda implements Estado {
    public void dispensar() {
        System.out.println("Primero inserta una moneda.");
    }
}

// En estado ConMoneda, dispensar ejecuta la entrega y cambia el estado
public class ConMoneda implements Estado {
    public void dispensar() {
        System.out.println("Dispensando " + maquina.getProducto() + "...");
        maquina.setEstado(maquina.getDispensando());
        maquina.dispensar();
    }
}
```

---

### ¿Cómo se implementa en Java?

**Paso 1:** Definir una interfaz `Estado` con todos los métodos que representan las acciones posibles del sistema.

**Paso 2:** Crear una clase concreta por cada estado posible, implementando esa interfaz. Cada clase define cómo responde ese estado particular a cada acción.

**Paso 3:** La clase "contexto" (`MaquinaExpendedora`) mantiene una referencia al estado actual y **delega** cada acción a ese objeto estado. También ofrece un método para cambiar el estado.

**Paso 4:** Las transiciones de un estado a otro son iniciadas desde las propias clases de estado, que acceden al contexto para cambiarlo.

```java
// Interfaz común para todos los estados
public interface Estado {
    void insertarMoneda();
    void devolverMoneda();
    void dispensar();
}

// El contexto delega completamente al estado actual
public class MaquinaExpendedora {

    private Estado estadoActual;

    public void insertarMoneda() { estadoActual.insertarMoneda(); }
    public void devolverMoneda() { estadoActual.devolverMoneda(); }
    public void dispensar()      { estadoActual.dispensar(); }

    public void setEstado(Estado nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }
}
```

---

### Diagrama de estados

```
                    ┌──────────────────┐
         ┌─────────▶│   SinMoneda      │◀──────────────────────┐
         │          └────────┬─────────┘                       │
         │                   │ insertarMoneda()                 │
   devolverMoneda()           ▼                       dispensar() [stock=0]
         │          ┌──────────────────┐                       │
         └──────────│   ConMoneda      │───────────────────────►│
                    └────────┬─────────┘
                             │ dispensar() [stock > 0]
                             ▼
                    ┌──────────────────┐
                    │   Dispensando    │
                    └────────┬─────────┘
                             │ (entrega el producto)
                             │
                    regresa a SinMoneda
```
---

### ¿Qué ventajas tiene?

- **Elimina condicionales complejos:** en lugar de tener `if/else` o `switch` dispersos en varios métodos del contexto, cada clase de estado encapsula su propia lógica. El código del contexto queda limpio y sin ramificaciones.
- **Principio de responsabilidad única (SRP):** cada clase de estado tiene una única responsabilidad: definir el comportamiento del sistema cuando se encuentra en ese estado particular.
- **Principio abierto/cerrado (OCP):** agregar un nuevo estado (como `EnMantenimiento`) solo requiere crear una nueva clase que implemente la interfaz `Estado`. No se modifica ninguna clase existente.
- **Transiciones explícitas y documentadas:** el flujo entre estados está claramente definido dentro de cada clase de estado, no mezclado en una lógica central difícil de seguir.
- **Facilita el testing:** cada estado puede testearse de forma completamente aislada, sin depender del contexto completo ni de los demás estados.

### ¿Qué desventajas tiene?

- **Mayor cantidad de clases:** para sistemas con pocos estados simples, el patrón puede resultar una solución más compleja de lo necesario. Si solo hay dos o tres estados con poca lógica, un `if/else` puede ser más claro y directo.
- **Acoplamiento entre estados y contexto:** las clases de estado necesitan una referencia al contexto para poder hacer transiciones, lo que genera un cierto nivel de acoplamiento entre ellas.

### ¿Cuándo usarlo?

- Cuando un objeto tiene múltiples estados posibles y su comportamiento cambia de forma significativa de un estado a otro.
- Cuando el código presenta muchos bloques `if/else` o `switch` que verifican el estado de un objeto antes de ejecutar una acción.
- Cuando las transiciones entre estados son complejas y es importante que queden documentadas y centralizadas de forma explícita.
- En sistemas de flujos de trabajo: pedidos con estados (pendiente → pagado → enviado → entregado).
- En videojuegos para modelar el comportamiento de personajes (caminando, corriendo, saltando, atacando, muerto).
- En protocolos de red o máquinas de estado finitas en general.


