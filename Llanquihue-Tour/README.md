# LlanquihueTourApp — Polimorfismo y sobrescritura de métodos

## Autor del proyecto

- **Nombre:** Catalina Soto Repol
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Institución:** Duoc UC

## Cómo acceder y ejecutar el proyecto

**Para revisar el código:**

1. Ingresar al repositorio de GitHub.
2. Abrir las carpetas y archivos para revisar el código fuente directamente desde la plataforma.

**Para ejecutar el proyecto en IntelliJ IDEA:**

1. Clonar el repositorio desde IntelliJ IDEA o descargar el proyecto desde GitHub.
2. Si se descarga el proyecto, descomprimirlo en una carpeta del computador.
3. Abrir IntelliJ IDEA y seleccionar **File → Open**.
4. Buscar y seleccionar la carpeta del proyecto que contiene el archivo `pom.xml`.
5. Esperar a que IntelliJ IDEA reconozca el proyecto Maven y cargue sus dependencias.
6. Verificar que el proyecto tenga configurado un JDK compatible.
7. Navegar hasta `src/main/java/cl/duoc/llanquihuetour/ui/Main.java`.
8. Abrir `Main.java` y presionar el botón **Run** (triángulo verde) para ejecutar el programa.
9. Los resultados se mostrarán en la consola de IntelliJ IDEA.

**Ubicación de la clase principal:**

`src/main/java/cl/duoc/llanquihuetour/ui/Main.java`

## Estructura del proyecto

```text
LlanquihueTourApp/
├── src/
│   └── main/
│       └── java/
│           └── cl/duoc/llanquihuetour/
│               ├── model/
│               │   ├── ServicioTuristico.java
│               │   ├── RutaGastronomica.java
│               │   ├── PaseoLacustre.java
│               │   └── ExcursionCultural.java
│               ├── data/
│               │   └── GestorServicios.java
│               └── ui/
│                   └── Main.java
├── pom.xml
└── README.md
```

## Paquetes del proyecto

- **model:** contiene la jerarquía de clases que representa los distintos servicios turísticos y sus características.
- **data:** contiene la clase `GestorServicios`, encargada de crear y almacenar los seis objetos de prueba.
- **ui:** contiene la clase principal `Main`, desde donde se ejecuta el programa y se muestran los resultados.

## Funcionalidades

- Crear servicios turísticos de distintos tipos.
- Representar rutas gastronómicas, paseos lacustres y excursiones culturales.
- Crear seis objetos de prueba, dos de cada subclase.
- Almacenar los servicios en una lista de tipo `List<ServicioTuristico>`.
- Mostrar la información general de cada servicio turístico.
- Mostrar los atributos específicos de cada tipo de tour.
- Utilizar el método `mostrarInformacion()` para presentar los datos de cada servicio.
- Recorrer la lista mediante un ciclo `for-each`.
- Mostrar los resultados en consola.

## Clases implementadas

- **ServicioTuristico:** superclase que contiene los atributos comunes `nombre`, `precio` y `duracionHoras`, además del método `getTipoTour()` y `mostrarInformacion()`.
- **RutaGastronomica:** subclase que incorpora el atributo `numeroParadas` y sobrescribe los métodos correspondientes.
- **PaseoLacustre:** subclase que incorpora el atributo `tipoEmbarcacion` y sobrescribe los métodos correspondientes.
- **ExcursionCultural:** subclase que incorpora el atributo `lugarHistorico` y sobrescribe los métodos correspondientes.
- **GestorServicios:** crea y almacena los seis objetos de prueba en una lista.
- **Main:** ejecuta el programa, recorre la lista de servicios turísticos y llama al método `mostrarInformacion()`.

## Conceptos aplicados

- Programación orientada a objetos.
- Herencia simple.
- Sobrescritura de métodos mediante `@Override`.
- Polimorfismo.
- Uso de `super()` para llamar al constructor de la clase padre.
- Uso de `super.toString()` para reutilizar información heredada.
- Listas mediante `List<ServicioTuristico>`.
- Recorrido de colecciones mediante `for-each`.
- Reutilización y organización del código mediante paquetes.

## Objetivo académico

El objetivo de esta semana es aplicar el polimorfismo en Java mediante una colección de tipo `List<ServicioTuristico>`, que permita almacenar objetos de distintas subclases. Además, utilizar la sobrescritura de métodos para mostrar la información correspondiente a cada tipo de servicio turístico mediante una misma llamada al método `mostrarInformacion()`.