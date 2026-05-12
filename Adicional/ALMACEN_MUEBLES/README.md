# ALMACEN_MUEBLES

mvn archetype:generate -DgroupId=com.eci.arsw -DartifactId=Parcial-1-ARSW -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false


## SEMANA 1

Diseña un sistema para un almacén de muebles que permite crear diferentes tipos de muebles (como sillas, mesas, sofás, etc) en varios estilos (moderno, clásico, rústico). El sistema debe utilizar el patrón de diseño Fábrica abstracta para abstraer la creación de los muebles y garantizar que los productos creados sean coherentes con el estilo seleccionado.

Si el usuario selecciona la fábrica de estilo moderno el sistema debe crear una silla moderna, una mesa moderna y un sofá moderno, y mostrar sus descripciones ( por ejemplo, Silla moderna: diseño minimalista con metal y cuero).

Tienen que hacer pruebas de unidad de su servicio, cobertura mayor al 80% con jacoco.

## Solución

Se implementó un sistema utilizando el patrón de diseño Fábrica Abstracta para representar la creación de diferentes tipos de muebles (silla, mesa y sofá) en tres estilos distintos: moderno, clásico y rústico.

![image](https://github.com/user-attachments/assets/972076fd-a7a7-4296-ae74-cf188e863f52)

### 1. Definición de interfaces:

Se crearon interfaces para cada tipo de mueble (Chair, Table y Sofa). Estas tienen un método en común llamado getDescription(), que permite obtener una descripción textual del mueble.

### 2. Clases por estilo:

Para cada estilo de mueble (moderno, clásico y rústico), se implementaron clases que extienden las interfaces anteriores. Por ejemplo, ModernChair, ClassicTable o RusticSofa, cada una devolviendo una descripción específica según el estilo correspondiente.

### 3. Interfaz de fábrica abstracta:
Se definió la interfaz FurnitureFactory, que especifica los métodos:

![image](https://github.com/user-attachments/assets/9bb3c9c5-3efa-4f8e-99e6-b35586175103)

Esta interfaz actúa como contrato para las fábricas concretas.

### 4. Fábricas concretas:

Se implementaron tres fábricas concretas que extienden la interfaz FurnitureFactory:

- ModernFurnitureFactory
  
![image](https://github.com/user-attachments/assets/53f6b48a-89e9-4b2e-acdc-f7da3d3b6753)

- ClassicFurnitureFactory

![image](https://github.com/user-attachments/assets/86591e0f-0cd0-4caf-938a-91a489f2b7b8)

- RusticFurnitureFactory

![image](https://github.com/user-attachments/assets/77bf4468-65ff-4b1a-9138-4e637d563c25)


Cada una de estas fábricas crea instancias de los muebles que corresponden al estilo deseado.

### 5. Aplicación principal:

En la clase FurnitureApplication, se permite al usuario seleccionar un estilo desde consola. Según la opción ingresada (1, 2, 3), se instancia la fábrica correspondiente. Luego, se crean y se muestran en consola los tres muebles del estilo seleccionado, utilizando sus descripciones.

![image](https://github.com/user-attachments/assets/175fe27a-0713-42fc-a06b-dc89ad4168d1)

![image](https://github.com/user-attachments/assets/30cea6d7-76d6-4133-abd7-c2460e0f1895)

### 6. Pruebas y cobertura:

Se desarrollaron pruebas unitarias para las fábricas rústica y clásica utilizando JUnit 5. Estas pruebas verifican que los objetos creados por cada fábrica contienen las descripciones correctas.
También, se configuró el uso del plugin JaCoCo en Maven para obtener un reporte visual de cobertura de pruebas mayor al 80%.

![image](https://github.com/user-attachments/assets/87233b17-8583-41da-812d-bb239553a21d)








## SEMANA 2: 

Se amplía la fábrica de muebles incorporando un nuevo estilo decorativo: el estilo industrial. Este nuevo estilo también debe contar con su propia versión de silla, mesa y sofá, cada uno con descripciones particulares que lo distingan del resto. La lógica del patrón de fábrica abstracta debe adaptarse para integrar esta nueva familia de productos sin afectar la coherencia ni el funcionamiento del sistema actual.

Durante esta fase, el sistema debe evolucionar para permitir no solo la creación de familias completas de muebles por estilo, sino también la generación personalizada de muebles individuales, como por ejemplo: una silla industrial, una mesa clásica, o un sofá moderno, sin necesidad de generar un set completo.
Además, se incorpora la gestión de pedidos por usuario. Cada pedido podrá incluir uno o más muebles seleccionados, con sus respectivos tipos y estilos. Un pedido deberá contener:
- La lista de muebles a construir.
- El estilo asociado a cada mueble.
- La fecha en que se realizó el pedido.
- El costo total del pedido, calculado según: Precio fijo por familia completa de muebles, o Suma de los precios individuales en caso de compra personalizada.

El sistema deberá ser capaz de consultar los pedidos realizados, filtrando por:
- ID del usuario que lo solicitó.
- Fecha en que se realizó el pedido.
- Tipo de mueble contenido en el pedido.

Adicionalmente, se deberá realizar la diagramación y diseño arquitectónico de la API REST que permitirá gestionar esta tienda de muebles. Para ello, se solicita que los estudiantes:
- Diseñen un diagrama de clases que refleje la implementación del patrón de fábrica abstracta con los cuatro estilos: moderno, clásico, rústico e industrial.
- Elaboren un diagrama de arquitectura general que contemple los componentes principales del sistema, como controladores, servicios, fábricas, base de datos, y demás elementos que     consideren necesarios.
- Estructuren el backend de forma organizada, aplicando una arquitectura por capas o siguiendo principios de arquitectura limpia o modular.
- Definan los endpoints de la API que serán necesarios para cubrir las funcionalidades descritas, detallando los métodos, rutas, estructuras de los request y response, así como los casos de uso principales.
- Diseñen el modelo de datos, especificando qué entidad representa qué parte del dominio, y definan claramente si utilizarán una base de datos relacional o no relacional, justificando su elección con base en la naturaleza del sistema.

## Solución

### 1. Diagrama de clases:

   En el diagrama representamos la implementación del patron Abstract Factory con los estilos: moderno, clásico, rústico e industrial.
   
   ![image](https://github.com/user-attachments/assets/75533986-6e56-49b5-a2aa-117858e368c2)
   ![image](https://github.com/user-attachments/assets/568f386f-3371-4668-8d8a-5af51bae2b0b)

### 2. Arquitectura general del sistema:

   ![image](https://github.com/user-attachments/assets/2f1d0c1d-c495-41bf-b8bb-4756f986446a)


### 3. Endpoints de la API REST

   La siguiente es una tabla donde se definen los Endpoints necesarios para cumplir con los requerimientos solicitados.

   ![image](https://github.com/user-attachments/assets/6f1c2132-486d-480b-87b0-2997e1264389)


   - El metodo Es el verbo HTTP que indica qué tipo de operación realiza el endpoint. Los más comunes son: GET (consultar), POST (crear), PUT (actualizar) y DELETE (eliminar).
   - La Ruta es la URL relativa del recurso al que se accede. Indica qué parte del sistema se consulta o modifica (ej: /orders para los pedidos).
   - La descripcion explica de manera clara qué hace ese endpoint.
   - el Request Body Aplica solo a métodos como POST o PUT. Describe la estructura de datos que el cliente debe enviar en el cuerpo de la solicitud para crear o modificar información.
   - Response describe qué devuelve el servidor al cliente como respuesta a la solicitud. Puede ser un código HTTP (201 Created, 200 OK) y/o una estructura JSON con los datos solicitados o creados.


### 4. Modelo de datos
   Entidades
   - User
     - id: int
     - name: String
       
  - FurnitureItem
    - id: int
    - type: enum ("chair", "table", "sofa")
    - style: enum ("modern", "classic", "rustic", "industrial")
    - price: double
      
  - Order
    - id: int
    - userId: FK -> User
    - date: LocalDate
    - items: List<FornitureItem>
    - totalCost: double
    - isSet: boolean (true si es un set completo)
      
### 5. Base de datos

   Dado que los datos son estructurados y altamente relacionales (usuarios, pedidos, tipos de muebles con estilos y precios fijos), lo más adecuado es una base de datos relacional (como PostgreSQL o MySQL).


   



