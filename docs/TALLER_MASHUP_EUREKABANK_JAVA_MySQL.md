![Imagen 56](img/image1.jpg)

Tema
TALLER DE MASHUPs con APACHE NETBEANS, MySQL EN AWS, ORM, POO y PATRÓN ARQUITECTÓNICO MVC APLICACIÓN EUREKABANK

Tutor
Ing. Eduardo Mauricio Campaña Ortega
MIS.MDU.CCNA.CCIA.
PhD. (c) Ingeniería de Software
PhD. (c) Seguridad Información

Fecha
25/11/26

Tema
TALLER DE MASHUPs con APACHE NETBEANS, MySQL EN AWS, ORM, POO y PATRÓN ARQUITECTÓNICO MVC APLICACIÓN EUREKABANK

Tutor
Ing. Eduardo Mauricio Campaña Ortega
MIS.MDU.CCNA.CCIA.
PhD. (c) Ingeniería de Software
PhD. (c) Seguridad Información

Fecha
25/11/26

ÍNDICE DE CONTENIDO
MASHUP WEB EUREKABANK con JAVA y MySQL EN LA NUBE    7
INTRODUCCIÓN    7
OBJETIVOS    7
OBJETIVO GENERAL    7
OBJETIVOS ESPECÍFICOS    7
DEFINICIÓN    8
CARACTERÍSTICAS    8
VENTAJAS Y DESVENTAJAS AL DESARROLLAR UN MASHUP WEB    9
VENTAJAS DE DESARROLLAR UN MASHUP WEB:    9
DESVENTAJAS DE DESARROLLAR UN MASHUP WEB:    10
MODELO DE UN MASHUP WEB BÁSICO    10
EJEMPLO DE UN MASHUP WEB BÁSICO "BUSCADOR DE AGENCIAS BANCARIAS DE EUREKABANK"    10
DESCRIPCIÓN    10
COMPONENTES DEL MASHUP    10
FUNCIONAMIENTO    11
PARTE PRÁCTICA    12
¿QUÉ ES UN MASHUP WEB EUREKABANK?    12
TECNOLOGÍAS Y HERRAMIENTAS QUE SE UTILIZARÁN    12
ARQUITECTURA TECNOLÓGICA PROPUESTA    13
DEFINICIÓN DE LOS REQUERIMIENTOS DEL SISTEMA EUREKABANK    14
DISEÑO DE LA ARQUITECTURA MVC    16
DISEÑO DE LA PROGRAMACIÓN ORIENTADA A OBJETOS (POO)    17
DISEÑO DE LA BASE DE DATOS MYSQL    18
INSERTAR DATOS DE PRUEBA    21
CREAR LA BASE DE DATOS MYSQL EN LA NUBE    21
CREAR EL PROYECTO WEB EN APACHE NETBEANS    23
EXPLICACIÓN DE LOS PAQUETES}    25
CONFIGURAR MAVEN Y LAS DEPENDENCIAS    25
CONFIGURAR HIBERNATE ORM Y JPA    28
IMPLEMENTAR LAS CLASES DEL MODELO (MODEL)    31
Clase Movimiento.java    35
Clase Usuario.java    35
IMPLEMENTAR LA CAPA REPOSITORY (ACCESO A DATOS)    44
¿QUÉ DEMUESTRA ESTE CÓDIGO?    44
IMPLEMENTAR LA CAPA SERVICE (LÓGICA DE NEGOCIO)    44
IMPLEMENTAR EL MASHUP: CONSUMIR UNA API REST EXTERNA    52
FUNCIONAMIENTO DE LA INTEGRACIÓN    52
IMPLEMENTAR LOS CONTROLADORES (CONTROLLER)    57
¿QUÉ HACE EL CONTROLADOR?    60
Crear MovimientoServlet.java    60
Crear ConversionServlet.java    60
IMPLEMENTAR EL FLUJO COMPLETO DEL MASHUP    79
CONFIGURAR Y EJECUTAR LA APLICACIÓN EN PAYARA SERVER    80
PRUEBAS FUNCIONALES DE EUREKABANK    81
PRUEBA DE CONEXIÓN CON MYSQL    81
PRUEBAS DE OPERACIONES BANCARIAS    81
PRUEBAS DEL SERVICIO REST    81
PRUEBAS DE INTEGRACIÓN DEL MASHUP    82
EJEMPLO DE PRUEBA INTEGRAL    82
APLICACIÓN DE LOS CONCEPTOS ARQUITECTÓNICOS Y TECNOLÓGICOS    83
MEJORAS RECOMENDADAS PARA COMPLETAR EL PROYECTO    83
MEJORAS ARQUITECTÓNICAS    83
MEJORAS EN LA INTEGRACIÓN MASHUP    84
MEJORAS DE SEGURIDAD    84
CORRECCIONES NECESARIAS PARA EJECUTAR EL PROYECTO COMPLETO    84
RESULTADO FINAL DEL PROYECTO    85
ACTIVIDADES DE APRENDIZAJE PARA LOS ESTUDIANTES    86
PREGUNTAS PARA ANALIZAR CON LOS ESTUDIANTES    87
RÚBRICA DE EVALUACIÓN DEL TALLER    87
AMPLIACIÓN DEL PROYECTO EUREKABANK: IMPLEMENTACIÓN DE PAGOS MEDIANTE CÓDIGOS QR A ESTABLECIMIENTOS COMERCIALES    88
DESCRIPCIÓN DEL NUEVO MÓDULO: PAGOS QR EUREKABANK    88
OBJETIVOS DEL MÓDULO DE PAGOS QR    89
AMPLIAR LOS REQUERIMIENTOS FUNCIONALES DEL PROYECTO    90
AMPLIAR LA ARQUITECTURA MVC DE EUREKABANK    91
NUEVA ESTRUCTURA DE PAQUETES    91
RESPONSABILIDAD DE CADA COMPONENTEE    92
AMPLIAR EL DISEÑO DE LA BASE DE DATOS MYSQL    92
CREAR LA TABLA CODIGOS_QR    93
CREAR LA TABLA PAGOS    94
¿PARA QUÉ SIRVE CADA TABLA?    94
REGISTRAR UN ESTABLECIMIENTO DE PRUEBA    94
INCORPORAR LAS DEPENDENCIAS PARA GENERAR CÓDIGOS QR    94
IMPLEMENTAR LAS CLASES DEL MODELO (POO + ORM)    98
Clase Establecimiento.java    98
Clase CodigoQR.java    98
Clase Pago.java    98
Registrar las entidades en persistence.xml    98
IMPLEMENTAR LA GENERACIÓN DE CÓDIGOS QR    109
Crear Clase QRGenerator.java    109
Crear QRService.java    109
Crear QRServlet.java    109
IMPLEMENTAR EL PROCESAMIENTO DE PAGOS QR    116
Proceso de pago bancario    116
IMPLEMENTAR LA INTERFAZ PARA ESCANEAR CÓDIGOS QR    124
10.1. Crear la página pago-qr.jsp    124
¿CÓMO FUNCIONA?    128
IDENTIFICAR EL ESTABLECIMIENTO COMERCIAL    128
¿QUÉ REALIZA ESTE CONTROLADOR?    128
IMPLEMENTAR LA CONFIRMACIÓN DEL PAGO    128
12.1. Crear confirmar-pago.jsp    128
IMPLEMENTAR EL CONTROLADOR DE CONFIRMACIÓN    135
IMPLEMENTAR EL COMPROBANTE ELECTRÓNICO    135
INFORMACIÓN DEL COMPROBANTE    135
CREAR ComprobanteServlet.java    139
DISEÑO DE LA VISTA COMPROBANTE.JSP    139
IMPLEMENTAR EL HISTORIAL DE PAGOS QR    139
CREAR PagoRepository.java    139
Crear clase HistorialPagosServlet.java    142
Crear vista historial-pagos.jsp    142
INTEGRAR LOS PAGOS QR EN EL DASHBOARD DE EUREKABANK    142
NUEVO DASHBOARD FUNCIONAL    147
VERIFICAR LAS CORRESPONDENCIAS ORM DE LAS NUEVAS ENTIDADES    147
PRUEBAS FUNCIONALES DEL NUEVO MÓDULO QR    149
PRUEBAS DE SEGURIDAD DEL MÓDULO DE PAGOS QR    151
ORDEN RECOMENDADO PARA IMPLEMENTAR EL PROYECTO COMPLETO EN NETBEANS    151
ARQUITECTURA FINAL DEL PROYECTO EUREKABANK MASHUP    152
Resultado: módulos que tendrá la aplicación    153
CONSIDERACIÓN SOBRE PAGOS REALES EN ECUADOR    153
NUEVA RÚBRICA DE EVALUACIÓN DEL PROYECTO    153
PARTE PRÁCTICA TRES    154
MASHUP WEB PARA LOCALIZAR AGENCIAS Y SELECCIONAR LA MEJOR RUTA HACIA EUREKABANK    154
TECNOLOGÍAS UTILIZADAS    154
ARQUITECTURA GENERAL DEL MASHUP    155
DISEÑO DE LA BASE DE DATOS MYSQL    155
ORGANIZACIÓN DEL PROYECTO EN APACHE NETBEANS    157
CREAR EL CONTROLADOR AgenciaServlet.java    169
CREAR LA INTERFAZ Agencias.jsp    169
CREAR EL ARCHIVO mapa.css    176
IMPLEMENTAR LA GEOLOCALIZACIÓN Y EL CÁLCULO DE RUTAS EN MAPA.JS    176
13. MEJORAR LA SELECCIÓN DE LA MEJOR RUTA    193
RESULTADO ESPERADO DEL MASHUP    201
15. MEJORAS PARA OBTENER INSTRUCCIONES DE NAVEGACIÓN    201
16. CASOS DE PRUEBA DEL SISTEMA    202
18. ¿CÓMO FUNCIONA REALMENTE EL MASHUP?    203
19. ACTIVIDAD PRÁCTICA PARA LOS ESTUDIANTES    204
CONCLUSIONES    206
RECOMENDACIONES ACADÉMICAS    206
BIBLIOGRAFÍA Y DOCUMENTACIÓN TÉCNICA    206

ÍNDICE DE IMÁGENES
*Figura 1. Esquema de una aplicación web híbrida    8*

ÍNDICE DE TABLAS
No se encuentran elementos de tabla de ilustraciones.

# MASHUP WEB EUREKABANK con JAVA y MySQL EN LA NUBE
## INTRODUCCIÓN
Los desarrolladores de aplicaciones web en la actualidad, pueden simplificar su trabajo utilizando contenidos provenientes de componentes de software, conocidos como API’s, los mismo que son desarrollados por terceros y son accesibles mediante internet de una manera libre o con algún aporte económico. La API’s tienen como propósito, empaquetar funcionalidades y tareas independientes, que pueden ser integradas a otras aplicaciones sin tener que crearlas y probarlas. El presente trabajo pretende demostrar la utilidad funcional de las API’s integrándolas en una aplicación, relacionada con apuestas dentro de la disciplina del futbol, que muestra la integración e interoperabilidad de varias interfaces de programación de aplicaciones.

En este taller se desarrollará paso a paso una aplicación web básica para una institución financiera ficticia denominada EurekaBank, utilizando tecnologías Java y servicios web externos.
El propósito es que los estudiantes comprendan cómo construir una aplicación web que no solamente gestione información almacenada en una base de datos propia, sino que también pueda consumir e integrar información proporcionada por servicios externos mediante API REST. Un mashup es una aplicación o servicio web que combina datos, funcionalidades o contenido de múltiples fuentes externas —normalmente mediante servicios web y APIs— para crear una nueva aplicación unificada. Los servicios web (como REST o SOAP) actúan como los bloques o conectores que permiten obtener e intercambiar esa información. Esta integración de diferentes fuentes de información y funcionalidades en una sola aplicación constituye el concepto fundamental de un Mashup Web. La aplicación permitirá consultar información bancaria, visualizar movimientos financieros, registrar depósitos y retiros, y consultar tasas de conversión de monedas proporcionadas por un servicio externo.

## OBJETIVOS
### OBJETIVO GENERAL
Desarrollar una aplicación web Mashup para EurekaBank utilizando Apache NetBeans, Java, MySQL en la nube, el patrón arquitectónico Modelo-Vista-Controlador (MVC), el paradigma de Programación Orientada a Objetos (POO) y el mapeo objeto-relacional (ORM), integrando servicios web REST externos para enriquecer la funcionalidad de la aplicación.

### OBJETIVOS ESPECÍFICOS
1. Diseñar e implementar una aplicación web utilizando Java y Apache NetBeans.
2. Aplicar el patrón arquitectónico MVC para separar la presentación, la lógica de negocio y el acceso a datos.
3. Implementar los principios fundamentales de POO: encapsulamiento, abstracción, herencia y polimorfismo.
4. Diseñar una base de datos MySQL alojada en un servidor en la nube.
5. Utilizar Hibernate ORM y Jakarta Persistence (JPA) para gestionar la persistencia de objetos Java.
6. Consumir servicios web REST externos mediante solicitudes HTTP.
7. Integrar información bancaria propia con información financiera externa.
8. Implementar operaciones bancarias básicas con controles de validación y seguridad.
## DEFINICIÓN
Un mashup web es una aplicación o sitio web que combina datos, funcionalidades o servicios de múltiples fuentes para crear un nuevo servicio o experiencia. Los mashups generalmente integran APIs (Interfaces de Programación de Aplicaciones) de diferentes servicios para mostrar información de manera unificada o para realizar nuevas funciones que no están disponibles en los servicios individuales.

![Imagen 1](img/image2.png)

*Figura 1. Esquema de una aplicación web híbrida*
*Fuente: Basado en (Florian Daniel, 2009)*

Por ejemplo, un mashup web podría tomar datos de un servicio de mapas (como Google Maps), combinarlos con información de listados de propiedades inmobiliarias de otro sitio web, y presentar un mapa interactivo que muestre propiedades en venta o alquiler en una ciudad determinada.

Los mashups son comunes en el desarrollo web porque permiten a los desarrolladores aprovechar y combinar tecnologías existentes para crear aplicaciones más completas y útiles sin tener que desarrollar todas las funcionalidades desde cero.

## CARACTERÍSTICAS
Un mashup web debe tener las siguientes características clave:
1. Integración de múltiples fuentes: Combina datos, servicios o funcionalidades de varias fuentes a través de APIs o feeds de datos. Esto es fundamental para la creación del mashup, ya que es lo que le permite ofrecer una experiencia única o unificada.
2. Interactividad: Los mashups web suelen ser interactivos, permitiendo a los usuarios interactuar con los datos combinados, como filtrar, buscar o personalizar la vista según sus preferencias.
3. Usabilidad: Debe ser fácil de usar, con una interfaz de usuario clara y accesible. La integración de diferentes servicios debe ser fluida, sin que el usuario necesite conocimientos técnicos para navegar o utilizar la aplicación.
4. Reutilización de datos y servicios: Aprovecha datos y servicios existentes en la web, lo que permite crear aplicaciones complejas sin necesidad de desarrollar nuevas funcionalidades desde cero.
5. Actualización en tiempo real: Idealmente, un mashup debería ser capaz de mostrar datos en tiempo real o casi en tiempo real, actualizándose automáticamente cuando las fuentes de datos subyacentes cambian.
6. Personalización: Los usuarios deben poder personalizar la forma en que se presentan los datos o interactuar con la aplicación según sus necesidades o preferencias.
7. Escalabilidad: Debe ser capaz de manejar grandes volúmenes de datos o tráfico, especialmente si se basa en múltiples servicios externos que pueden tener limitaciones en términos de uso.
8. Seguridad y gestión de API: Como los mashups dependen de APIs externas, deben manejar correctamente las claves de API, la autenticación, y garantizar que los datos se transmitan de manera segura.
9. Documentación y soporte: Un buen mashup debe estar bien documentado, tanto para los desarrolladores que lo crean como para los usuarios finales, facilitando su comprensión y uso.
Estas características permiten que un mashup web sea funcional, eficiente y ofrezca una experiencia de usuario rica y útil.

## VENTAJAS Y DESVENTAJAS AL DESARROLLAR UN MASHUP WEB
Al considerar estas ventajas y desventajas, los desarrolladores pueden tomar decisiones informadas sobre cuándo y cómo utilizar mashups web en sus proyectos.

### VENTAJAS DE DESARROLLAR UN MASHUP WEB:
1. Rapidez en el desarrollo: Al reutilizar APIs y servicios existentes, se reduce significativamente el tiempo de desarrollo, permitiendo lanzar aplicaciones rápidamente.
2. Reducción de costos: Al no tener que desarrollar todas las funcionalidades desde cero, se pueden ahorrar costos asociados al desarrollo, mantenimiento y actualización de la aplicación.
3. Innovación y creatividad: La combinación de diferentes fuentes de datos permite crear nuevas experiencias y servicios innovadores que pueden no haber sido pensados originalmente por los proveedores de esos datos.
4. Flexibilidad: Los mashups permiten una gran flexibilidad, ya que se pueden integrar servicios de diferentes proveedores, adaptando la aplicación según las necesidades específicas.
5. Mejora de la experiencia del usuario: Al unificar datos y servicios en una sola plataforma, los usuarios pueden acceder a toda la información que necesitan en un solo lugar, mejorando la usabilidad y eficiencia.
6. Escalabilidad: Es fácil agregar nuevas fuentes de datos o funcionalidades a un mashup, lo que permite que la aplicación crezca y evolucione con el tiempo.

### DESVENTAJAS DE DESARROLLAR UN MASHUP WEB:
1. Dependencia de terceros: Los mashups dependen de las APIs y servicios de terceros, lo que significa que cualquier cambio, interrupción o descontinuación en esos servicios puede afectar negativamente la funcionalidad del mashup.
2. Problemas de rendimiento: Si los servicios externos son lentos o inestables, esto puede impactar en el rendimiento general del mashup, causando retrasos o fallas en la aplicación.
3. Limitaciones de uso: Las APIs de terceros suelen tener limitaciones en cuanto al número de llamadas permitidas o al volumen de datos que se pueden acceder, lo que puede restringir la escalabilidad del mashup.
4. Seguridad y privacidad: La integración de múltiples fuentes de datos puede presentar riesgos de seguridad, especialmente si se manejan datos sensibles. Además, puede haber desafíos relacionados con la protección de la privacidad de los usuarios.
5. Mantenimiento continuo: Dado que los mashups dependen de servicios externos que pueden cambiar o actualizarse, es necesario realizar un mantenimiento continuo para asegurar que la aplicación siga funcionando correctamente.
6. Problemas de compatibilidad: Integrar servicios de diferentes proveedores puede resultar en problemas de compatibilidad, especialmente si las APIs o formatos de datos no son estándar o están mal documentados.
7. Licencias y derechos de uso: Es necesario asegurarse de que se respeten las licencias y términos de uso de las APIs y servicios utilizados, lo que puede limitar lo que se puede hacer con los datos o servicios.

## MODELO DE UN MASHUP WEB BÁSICO
Un modelo básico de un mashup web puede consistir en la integración de dos o más servicios para crear una nueva aplicación que proporcione valor añadido al usuario. Aquí te dejo un ejemplo sencillo de cómo podría estructurarse un mashup web básico:

## EJEMPLO DE UN MASHUP WEB BÁSICO "BUSCADOR DE AGENCIAS BANCARIAS DE EUREKABANK"
### DESCRIPCIÓN
Este mashup toma datos de dos fuentes principales: una API de mapas (como Google Maps) y una API de reseñas de restaurantes (como Yelp) para mostrar a los usuarios un mapa interactivo donde pueden buscar agencias bancarias en su área, ver su ubicación en el mapa y leer reseñas de otros usuarios del banco.

### COMPONENTES DEL MASHUP
1. Front-end (Interfaz de Usuario)
- HTML/CSS/JavaScript: La interfaz de usuario se construye utilizando tecnologías web básicas. El HTML estructura la página, CSS la estiliza, y JavaScript maneja la interactividad.
- Mapa interactivo: Utilizando la API de Google Maps, el mashup muestra un mapa donde se resaltan los restaurantes disponibles.
- Panel de resultados: Una sección donde se muestran los detalles del restaurante, incluyendo nombre, dirección, y calificaciones.
2. Back-end (Servidor)
- API de Google Maps: Para mostrar la ubicación de los restaurantes y permitir la búsqueda por ubicación.
- API de Yelp: Para obtener reseñas, calificaciones, y detalles adicionales de los restaurantes.
- Servidor: Un servidor sencillo (puede ser Node.js, Python con Flask, etc.) que recibe las solicitudes del front-end, consulta las APIs y devuelve los datos procesados al usuario.
3. Flujo de Trabajo
- Solicitud de búsqueda: El usuario ingresa una ubicación o un tipo de comida en un formulario de búsqueda.
- Llamada a APIs: El servidor recibe la solicitud y realiza dos llamadas API: una a Google Maps para obtener la ubicación de los restaurantes y otra a Yelp para obtener las reseñas.
- Combinación de datos: El servidor combina los datos obtenidos de ambas APIs y los envía de vuelta al front-end.
- Visualización: El front-end recibe los datos, marca los restaurantes en el mapa y muestra la información adicional (reseñas, calificaciones) en el panel de resultados.

### FUNCIONAMIENTO
- El usuario ingresa una ubicación o un tipo de comida y hace clic en "Buscar".
- El front-end envía la solicitud al servidor.
- El servidor consulta las APIs de Google Maps y Yelp, combina los resultados y los envía de vuelta al front-end.
- El front-end muestra los restaurantes en el mapa y en la lista de resultados.

Este es un ejemplo básico que puede ser extendido y personalizado de muchas maneras, dependiendo de las necesidades específicas del proyecto.

## PARTE PRÁCTICA
### ¿QUÉ ES UN MASHUP WEB EUREKABANK?
Un Mashup Web es una aplicación que combina información, funcionalidades o servicios procedentes de diferentes fuentes para proporcionar una solución integrada.

En este ejemplo, EurekaBank combinará dos fuentes principales:
![Imagen 6](img/image3.png)
*Figura 2 Arquitectura funcional del Mashup EurekaBank.*
Ejemplo práctico:
Un cliente ingresa a EurekaBank y puede consultar:
- Su nombre y datos personales.
- Sus cuentas bancarias.
- El saldo disponible de su cuenta.
- Los últimos movimientos financieros.
- El valor equivalente de su saldo en dólares, euros u otras monedas.
- La tasa de cambio obtenida de un servicio web externo.

La información bancaria proviene de la base de datos MySQL de EurekaBank en el gestor de base de datos MySQL que se encuentra alojado en Amazon Web Services, mientras que las tasas de conversión se obtienen de un servicio REST externo. Esto permite demostrar que una aplicación Mashup puede integrar servicios propios y servicios de terceros.

### TECNOLOGÍAS Y HERRAMIENTAS QUE SE UTILIZARÁN
Para desarrollar el proyecto se propone una arquitectura Java empresarial basada en Maven, Jakarta EE e Hibernate.

*Tabla 1. Tecnologías y herramientas a utilizar en elproyecto.*

| Tecnología | Utilización en el proyecto |
| --- | --- |
| Apache NetBeans 21 o superior | Entorno de desarrollo integrado (IDE). |
| JDK 21 | Plataforma de desarrollo Java. |
| Maven 3.9 o superior | Gestión de dependencias y construcción. |
| Jakarta EE | Plataforma para desarrollar aplicaciones web. |
| Payara Server 6 | Servidor de aplicaciones. |
| HTML5 | Estructura de las páginas web. |
| CSS3 | Diseño y presentación visual. |
| JavaScript | Interactividad del lado del cliente. |
| Java | Lógica de programación y negocio. |
| MySQL | Gestión de la base de datos. |
| MySQL en la nube | Alojamiento remoto de la información. |
| Hibernate ORM | Mapeo entre objetos Java y tablas relacionales. |
| Jakarta Persistence (JPA) | API de persistencia de objetos. |
| API REST | Integración con servicios externos. |
| JSON | Intercambio de información entre servicios. |

### ARQUITECTURA TECNOLÓGICA PROPUESTA
*Tabla 2. Arquitectura tecnológica propuesta.*

| Tecnología | Descripción |
| --- | --- |
| ![Imagen 8](img/image4.png) | Apache NetBeans 21 o superior es un entorno de desarrollo integrado (IDE) gratuito y de código abierto, respaldado por Apache Software Foundation, enfocado principalmente en el desarrollo con Java y compatible con lenguajes como PHP, C/C++, JavaScript y HTML5. |
| ![Imagen 9](img/image5.png) | Java 21 + Jakarta EE combina una versión LTS (soporte a largo plazo) del lenguaje y plataforma base Java con el estándar abierto para desarrollar aplicaciones empresariales y web en Java |
| ![Imagen 11](img/image6.png) | Payara Server 6 es un servidor de aplicaciones Java de código abierto, derivado de GlassFish, diseñado para ejecutar aplicaciones empresariales. Ofrece soporte oficial para Jakarta EE 10 y Eclipse MicroProfile. |
| ![Imagen 12](img/image7.png) | JPA (Java Persistence API, hoy también conocida como Jakarta Persistence) es la especificación estándar de Java para el mapeo objeto-relacional (ORM), mientras que Hibernate es el framework más popular que implementa esa especificación para conectar clases y objetos Java con bases de datos relacionales. |
| ![Imagen 13](img/image8.png) | MySQL en AWS RDS (Amazon Relational Database Service for MySQL) es un servicio de base de datos relacional administrado en la nube que permite configurar, operar y escalar bases de datos MySQL sin gestionar manualmente el servidor ni el mantenimiento básico. |

### DEFINICIÓN DE LOS REQUERIMIENTOS DEL SISTEMA EUREKABANK
Antes de programar, es necesario establecer qué funcionalidades tendrá la aplicación.

#### DESCRIPCIÓN GENERAL DEL CASO PRÁCTICO
EurekaBank es una institución financiera que desea desarrollar una aplicación web para ofrecer a sus clientes servicios básicos de consulta y gestión bancaria.
Actualmente, la institución dispone de una base de datos MySQL en la nube que almacena información de sus clientes, cuentas bancarias y movimientos financieros.
Adicionalmente, desea incorporar información financiera procedente de servicios externos, específicamente tasas de conversión monetaria.

La institución necesita que los usuarios puedan acceder a una plataforma web desde un navegador, consultar sus cuentas, revisar sus movimientos, registrar operaciones bancarias simuladas y conocer el equivalente de sus saldos en otras monedas.
Para conseguirlo, se propone construir un Mashup Web que integre los datos propios de EurekaBank con un servicio externo de conversión monetaria.

#### ALCANCE FUNCIONAL
La aplicación tendrá los siguientes módulos:

*Tabla 3. Alcance funcional del Mashup Web EurekaBank.*

| Código | Módulo | Funcionalidad |
| --- | --- | --- |
| RF01 | Autenticación | Permitir el ingreso de clientes mediante usuario y contraseña. |
| RF02 | Gestión de clientes | Consultar los datos del cliente autenticado. |
| RF03 | Gestión de cuentas | Consultar las cuentas bancarias del cliente. |
| RF04 | Consulta de saldos | Mostrar el saldo disponible de cada cuenta. |
| RF05 | Movimientos | Consultar depósitos, retiros y transferencias. |
| RF06 | Depósitos | Registrar depósitos en una cuenta. |
| RF07 | Retiros | Registrar retiros validando el saldo disponible. |
| RF08 | Conversión monetaria | Consultar tasas de cambio mediante una API REST externa. |
| RF09 | Conversión de saldos | Calcular el equivalente de un saldo en otra moneda. |
| RF10 | Historial | Mostrar los movimientos realizados por el cliente. |

Restricción académica: El proyecto será un prototipo educativo. No se conectará a sistemas bancarios reales ni procesará dinero verdadero. La conversión monetaria será informativa y no modificará los saldos bancarios.

#### ACTORES DEL SISTEMA
Los actores de un sistema mashup web son las entidades, personas o sistemas que interactúan en la creación, provisión, integración y consumo de una aplicación web híbrida (mashup).

Para entender cómo funciona el ecosistema de un mashup, se dividen en tres roles principales:

*Tabla 4. Actores del sistema Mashup Web EurekaBank.*
| Actor | Descripción | Actividades |
| --- | --- | --- |
| Cliente | Persona que utiliza los servicios de EurekaBank. | Iniciar sesión, consultar cuentas, revisar movimientos y realizar operaciones simuladas. |
| Administrador | Responsable de la administración del sistema. | Gestionar clientes, cuentas y supervisar operaciones. |
| Servicio REST externo | Sistema externo de información financiera. | Proporcionar tasas de cambio monetario. |
| Base de datos MySQL | Fuente interna de información. | Almacenar clientes, cuentas y movimientos. |

#### 3.4. CASOS DE USO PRINCIPALES
Los casos de uso principales de un sistema mashup web consisten en integrar datos, servicios o interfaces de distintas fuentes (mediante API o servicios web) para crear una aplicación híbrida con mayor valor visual o funcional

![Imagen 14](img/image9.png)

*Figura 3 Casos de Uso del Mashup EurekaBank.*

### DISEÑO DE LA ARQUITECTURA MVC
Uno de los objetivos más importantes del taller es que los estudiantes comprendan cómo organizar una aplicación web utilizando el patrón arquitectónico Modelo-Vista-Controlador.

#### ¿QUÉ ES MVC?
MVC es un patrón arquitectónico que divide una aplicación en tres componentes fundamentales:
1. Modelo (Model): representa los datos, las entidades del negocio y las reglas de negocio.
2. Vista (View): representa la interfaz gráfica mediante la cual interactúa el usuario.
3. Controlador (Controller): recibe las solicitudes del usuario, coordina las operaciones y determina qué vista debe mostrarse.

#### APLICACIÓN DE MVC EN EUREKABANK
![Imagen 15](img/image10.png)
*Figura 4 Aplicación del patrón arquitectónico MVC en el Mashup EurekaBank.*

#### EJEMPLO DE FUNCIONAMIENTO DE MVC
Suponga que un cliente desea consultar su saldo bancario.

Paso 1. Vista
El cliente ingresa a la página web y selecciona la opción «Consultar saldo».

Paso 2. Controlador
El navegador envía una petición HTTP al servlet:

```
/cuentas?idCliente=1
```
El servlet recibe la solicitud y llama al servicio correspondiente.

Paso 3. Modelo
El servicio consulta la cuenta bancaria utilizando el repositorio JPA.

Paso 4. ORM
Hibernate transforma la consulta de objetos Java en una consulta SQL que se ejecuta sobre MySQL.

Paso 5. Respuesta
El servicio devuelve el saldo al controlador.

Paso 6. Vista
El controlador envía los datos a una página JSP que presenta la información al cliente. La principal ventaja es que cada componente tiene una responsabilidad definida.

### DISEÑO DE LA PROGRAMACIÓN ORIENTADA A OBJETOS (POO)
La aplicación debe construirse mediante clases y objetos que representen los elementos del negocio bancario.

#### IDENTIFICACIÓN DE CLASES
Se proponen las siguientes clases:

*Tabla 5. Clases del sistema Mashup Web EurekaBank.*
| Clase | Responsabilidad | Atributos principales |
| --- | --- | --- |
| Cliente | Representar al cliente bancario. | id, nombre, apellido, correo, usuario. |
| Cuenta | Representar una cuenta bancaria. | id, número, tipo, saldo, estado. |
| Movimiento | Representar una operación financiera. | id, tipo, valor, fecha, descripción. |
| Usuario | Representar las credenciales de acceso. | id, usuario, passwordHash, rol. |
| Conversion | Representar una conversión monetaria. | monedaOrigen, monedaDestino, tasa, importe. |
| TasaCambio | Representar una tasa obtenida externamente. | monedaBase, monedaDestino, tasa, fecha. |

#### RELACIONES ENTRE LAS CLASES
- Un cliente puede tener varias cuentas bancarias.
- Una cuenta bancaria pertenece a un cliente.
- Una cuenta puede registrar muchos movimientos.
- Un movimiento pertenece a una cuenta.
- Un cliente dispone de credenciales de autenticación.
- Una conversión monetaria utiliza una tasa obtenida de un servicio externo.

#### APLICACIÓN DE LOS CUATRO PILARES DE POO
En un mashup web (una aplicación que combina datos, funcionalidades o vistas de múltiples fuentes o APIs externas en una sola interfaz), los cuatro pilares de la programación orientada a objetos (POO) organizan conectores, modelos de datos y componentes visuales.

*Tabla 6. Aplicación de los cuatro pilares de POO en el Mashup Web EurekaBank.*

| Pilar | Aplicación en EurekaBank | Ejemplo |
| --- | --- | --- |
| Encapsulamiento | Proteger los atributos de las clases. | private BigDecimal saldo. |
| Abstracción | Representar conceptos bancarios sin mostrar detalles internos. | Clase Cuenta. |
| Herencia | Reutilizar características de una clase general. | Tipos de cuenta que heredan de una clase base, si el diseño lo requiere. |
| Polimorfismo | Permitir comportamientos diferentes mediante una misma interfaz. | Distintos métodos de cálculo o validación de operaciones. |

Es importante que los estudiantes no utilicen herencia artificialmente. En este proyecto, la composición y las interfaces también son mecanismos importantes de reutilización y diseño orientado a objetos.

### DISEÑO DE LA BASE DE DATOS MYSQL
El diseño de la base de datos para un mashup web debe combinar datos propios de la aplicación con información externa (APIs, feeds o mapas), reduciendo llamadas repetitivas a terceros y conservando trazabilidad.

Puede profundizar en el modelado relacional para aplicaciones web con [Cómo diseñar una base de datos para aplicaciones web](https://www.geeksforgeeks.org/dbms/how-to-design-a-database-for-web-applications/).

La base de datos se denominará:
eurekabank_db

FUNCIONES PRINCIPALES EN EL MASHUP
- Consolidación de esquemas: Cada API externa entrega datos en distintos formatos (JSON, XML) y con nombres diferentes. El modelo relacional crea tablas propias para unificar estos criterios bajo una estructura coherente.
- Vinculación mediante claves (PK/FK): Permite cruzar datos de distintos servicios. Por ejemplo, el ID de un usuario obtenido de una red social (Clave Primaria) se relaciona con sus ubicaciones guardadas desde una API de mapas (Clave Foránea).
- Persistencia y caché local: Guardar los datos estructurados en tablas relacionales evita consultar las APIs externas en cada recarga de página, mejorando la velocidad y respetando los límites de peticiones (rate limits).
- Consultas complejas: Facilita filtrar, ordenar y cruzar información de distintas fuentes usando SQL, algo difícil de lograr directamente sobre respuestas crudas de varias APIs a la vez.
#### MODELO RELACIONAL PROPUESTO
Un modelo relacional en un mashup web define la estructura de la base de datos interna que almacena, vincula y normaliza la información proveniente de múltiples fuentes externas (APIs, servicios web o feeds) para presentarla como una aplicación unificada.

Se crearán cuatro tablas principales:
1. clientes
2. usuarios
3. cuentas
4. movimientos

![Imagen 17](img/image11.png)
*Figura 5 Modelo Relacional en el Mashup EurekaBank.*

#### CREAR LA BASE DE DATOS
Para crear una base de datos en la nube para un mashup web, eliges un servicio en la nube (SQL, NoSQL u hojas de cálculo vía API), aprovisionas la instancia, configuras accesos y conectas tu aplicación para combinar tus datos propios con fuentes externas. En un mashup web, la base de datos en la nube suele guardar datos propios, preferencias de usuario o información ya procesada que cruzas con APIs o archivos externos (como CSV, XML, REST o mapas).
Abrir MySQL Workbench o el editor SQL de su proveedor de nube.
Ejecutar:

```sql
CREATE DATABASE eurekabank_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
USE eurekabank_db;
```
#### CREAR LA TABLA CLIENTES

```sql
CREATE TABLE clientes (
    id_cliente BIGINT AUTO_INCREMENT PRIMARY KEY,
    identificacion VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(80) NOT NULL,
    apellido VARCHAR(80) NOT NULL,
    correo VARCHAR(120) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```
#### CREAR LA TABLA USUARIOS

```sql
CREATE TABLE usuarios (
    id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cliente BIGINT NOT NULL UNIQUE,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL DEFAULT 'CLIENTE',
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_usuario_cliente
    FOREIGN KEY (id_cliente)
    REFERENCES clientes(id_cliente)
);
```
La contraseña nunca debe almacenarse como texto plano. Se utilizará un algoritmo de hash adecuado como Argon2id o BCrypt.

#### CREAR LA TABLA CUENTAS

```sql
CREATE TABLE cuentas (
    id_cuenta BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cliente BIGINT NOT NULL,
    numero_cuenta VARCHAR(30) NOT NULL UNIQUE,
    tipo VARCHAR(30) NOT NULL,
    saldo DECIMAL(15,2) NOT NULL DEFAULT 0.00,
    moneda CHAR(3) NOT NULL DEFAULT 'USD',
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVA',
CONSTRAINT fk_cuenta_cliente
    FOREIGN KEY (id_cliente)
    REFERENCES clientes(id_cliente)
);
```
#### CREAR LA TABLA MOVIMIENTOS

```sql
CREATE TABLE movimientos (
    id_movimiento BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cuenta BIGINT NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    valor DECIMAL(15,2) NOT NULL,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    descripcion VARCHAR(255),
    saldo_resultante DECIMAL(15,2) NOT NULL,
    CONSTRAINT fk_movimiento_cuenta
    FOREIGN KEY (id_cuenta)
    REFERENCES cuentas(id_cuenta)
);
```
### INSERTAR DATOS DE PRUEBA

```sql
INSERT INTO clientes
(identificacion, nombre, apellido, correo, telefono)
VALUES
('1712345678', 'Juan', 'Pérez',
 'juan@gmail.com', '0991234567');
INSERT INTO usuarios
(id_cliente, username, password_hash, rol)
VALUES
(1, 'jperez', '$2a$12$HASH_DE_PRUEBA', 'CLIENTE');
INSERT INTO cuentas
(id_cliente, numero_cuenta, tipo, saldo, moneda)
VALUES
(1, '22000012345', 'AHORROS', 2500.00, 'USD');
INSERT INTO movimientos
(id_cuenta, tipo, valor, descripcion, saldo_resultante)
VALUES
(1, 'DEPOSITO', 2500.00,
 'Depósito inicial de prueba', 2500.00);
```
Importante: el hash del ejemplo es ilustrativo, no una contraseña válida. Para probar el inicio de sesión se debe generar un hash real con BCrypt y almacenar el resultado.

### CREAR LA BASE DE DATOS MYSQL EN LA NUBE
Para el desarrollo se propone utilizar Amazon Web Services (AWS), mediante Amazon RDS for MySQL.

![Imagen 18](img/image12.png)
*Figura 6 Creación de la BDD en la nube del Mashup EurekaBank.*
PROCEDIMIENTO DE CREACIÓN
1. Ingresar a [Amazon Web Services](https://aws.amazon.com/?utm_source=chatgpt.com).
2. Iniciar sesión en la consola de AWS.
3. Buscar el servicio Amazon RDS.
4. Seleccionar «Create database».
5. Seleccionar MySQL como motor.
6. Elegir una versión compatible de MySL.
7. Seleccionar una plantilla apropiada para el ejercicio académico, considerando los costos.
8. Definir el identificador de la instancia:

```
eurekabank-mysql
```
9. Establecer el usuario administrador:

```
admin_eureka
```
10. Configurar una contraseña robusta.
11. Seleccionar una instancia pequeña para pruebas.
12. Configurar almacenamiento.
13. Configurar conectividad.
14. Establecer una VPC y un grupo de seguridad.
15. Crear la instancia.

#### CONFIGURACIÓN DE CONECTIVIDAD
Para permitir que Apache NetBeans o Payara accedan a MySQL:
- Identificar el endpoint de RDS.
- Identificar el puerto MySQL, normalmente 3306.
- Configurar las reglas de entrada del grupo de seguridad.
- Autorizar únicamente las direcciones IP que necesiten conectarse.
- Habilitar conexiones cifradas mediante TLS.
- Evitar exponer MySQL indiscriminadamente a Internet.
En un entorno productivo, lo recomendable es que la base de datos permanezca en una subred privada y que sea accesible solamente desde el servidor de aplicaciones.

AWS explica las diferencias y los riesgos de las instancias públicas y privadas en su documentación de conectividad.
Amazon Relational Database Service.

#### OBTENER EL ENDPOINT
AWS proporcionará un endpoint similar a:

```
eurekabank-mysql.xxxxx.us-east-1.rds.amazonaws.com
```
La dirección real dependerá de la instancia creada.

La conexión tendrá la siguiente estructura:

```yaml
Host: endpoint-de-AWS
Puerto: 3306
Base de datos: eurekabank_db
Usuario: admin_eureka
Contraseña: ********
```

Recomendación: crear un usuario específico para la aplicación con permisos limitados sobre eurekabank_db. No utilizar el usuario administrador de RDS desde el código Java.

### CREAR EL PROYECTO WEB EN APACHE NETBEANS
Esta es la etapa en la que comenzaremos a implementar la aplicación.

#### PREPARACIÓN DEL ENTORNO
Instalar y configurar:
- Apache NetBeans 21 o superior.
- JDK 21.
- Apache Maven 3.9 o superior.
- Payara Server 6 compatible con Jakarta EE 10.
- MySQL Connector/J.
Payara 6 implementa Jakarta EE 10 y dispone de soporte para Java 21 en sus versiones compatibles.

#### CREAR EL PROYECTO
Abrir Apache NetBeans.
Seleccionar:

```
File
  → New Project
  → Java with Maven
  → Web Application
  → Next
```
![Imagen 19](img/image13.png)
*Figura 7. Creación del Mashup EurekaBank en entorno Java*

Configurar:

*Tabla 7. Configuración de parámetros del Mashup Web EurekaBank.*
| Parámetro | Valor |
| --- | --- |
| Project Name | EurekaBankMashup |
| Group Id | com.eurekabank |
| Artifact Id | EurekaBankMashup |
| Version | 1.0-SNAPSHOT |
| Packaging | WAR |
| Java | 21 |
| Server | Payara Server 6 |
| Framework | Jakarta EE |

Seleccionar Jakarta EE 10 Web Profile, si aparece como opción.
#### ESTRUCTURA DEL PROYECTO
La aplicación tendrá una organización similar a la siguiente:

```
EurekaBankMashup
│
├── Source Packages
│   │
│   └── com.eurekabank
│       │
│       ├── controller
│       │   ├── LoginServlet.java
│       │   ├── CuentaServlet.java
│       │   ├── MovimientoServlet.java
│       │   └── ConversionServlet.java
│       │
│       ├── model
│       │   ├── Cliente.java
│       │   ├── Usuario.java
│       │   ├── Cuenta.java
│       │   └── Movimiento.java
│       │
│       ├── repository
│       │   ├── ClienteRepository.java
│       │   ├── CuentaRepository.java
│       │   └── MovimientoRepository.java
│       │
│       ├── service
│       │   ├── ClienteService.java
│       │   ├── CuentaService.java
│       │   ├── MovimientoService.java
│       │   └── ConversionService.java
│       │
│       ├── integration
│       │   └── FrankfurterClient.java
│       │
│       └── config
│           └── JpaUtil.java
│
├── src/main/resources
│   └── META-INF
│       └── persistence.xml
│
├── src/main/webapp
│   ├── css
│   │   └── estilos.css
│   ├── js
│   │   └── app.js
│   ├── WEB-INF
│   │   └── views
│   │       ├── login.jsp
│   │       ├── dashboard.jsp
│   │       ├── cuentas.jsp
│   │       ├── movimientos.jsp
│   │       └── conversion.jsp
│   │
│   └── index.jsp
│
└── pom.xml
```
### EXPLICACIÓN DE LOS PAQUETES}
Para estructurar un Web Mashup en Apache NetBeans usando el patrón MVC y MySQL en la nube, organice su proyecto Java Web (Maven o Ant) separando la lógica de negocio, el acceso a datos locales/nube, el consumo de APIs externas y la interfaz visual.

*Tabla 8. Paquetes del Mashup Web EurekaBank.*

| Paquete | Responsabilidad |
| --- | --- |
| controller | Recibir las solicitudes HTTP y coordinar las respuestas. |
| model | Definir las entidades y objetos del negocio. |
| repository | Realizar operaciones de persistencia mediante JPA. |
| service | Implementar las reglas de negocio. |
| integration | Consumir servicios REST externos. |
| config | Configurar y administrar la persistencia. |

Esta separación permite que el proyecto sea más fácil de mantener, probar y ampliar.
### CONFIGURAR MAVEN Y LAS DEPENDENCIAS
El archivo pom.xml permite administrar las bibliotecas necesarias.

Para este ejemplo utilizará:
- Jakarta Servlet 6.0.
- Jakarta Persistence 3.1.
- Hibernate ORM 6.6.
- MySQL Connector/J.
- Jackson para procesar JSON.
- BCrypt para almacenar contraseñas de forma segura.

Se utiliza Hibernate 6.6 como proveedor JPA y no se debe mezclar con otro proveedor JPA en el mismo proyecto.
*Ver Código 1. Configuración de Dependencias del Mashup Web EurekaBank.*

NOTA TÉCNICA IMPORTANTE:
Esta configuración utiliza Hibernate como proveedor JPA dentro de la aplicación y una unidad de persistencia RESOURCE_LOCAL, administrada por el propio proyecto. No utiliza el proveedor JPA predeterminado de Payara ni una transacción JTA administrada por el servidor.

Esta decisión simplifica el ejercicio académico. En un despliegue institucional se puede evolucionar hacia un DataSource administrado por Payara y transacciones JTA.

Después de guardar el archivo:
1. Hacer clic derecho sobre el proyecto.
2. Seleccionar Clean and Build.
3. Esperar que Maven descargue las dependencias.
4. Verificar que no existan errores de compilación.
*Código 1. Configuración de Dependencias del Mashup Web EurekaBank.*

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.eurekabank</groupId>
    <artifactId>EurekaBankMashup</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>war</packaging>
    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <hibernate.version>6.6.15.Final</hibernate.version>
    </properties>
    <dependencies>
        <!-- Jakarta Servlet -->
        <dependency>
            <groupId>jakarta.servlet</groupId>
            <artifactId>jakarta.servlet-api</artifactId>
            <version>6.0.0</version>
            <scope>provided</scope>
        </dependency>
        <!-- Jakarta Persistence -->
        <dependency>
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
            <version>3.1.0</version>
        </dependency>
        <!-- Hibernate ORM -->
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>${hibernate.version}</version>
        </dependency>
        <!-- MySQL Connector -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <version>9.2.0</version>
        </dependency>
        <!-- Procesamiento JSON -->
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>2.18.3</version>
        </dependency>
        <!-- BCrypt -->
        <dependency>
            <groupId>org.mindrot</groupId>
            <artifactId>jbcrypt</artifactId>
            <version>0.4</version>
        </dependency>
    </dependencies>
    <build>
        <finalName>EurekaBankMashup</finalName>
    </build>
</project>
```

### CONFIGURAR HIBERNATE ORM Y JPA
Ahora se implementará el mapeo objeto-relacional.

#### ¿QUÉ ES ORM?
ORM significa Object-Relational Mapping o mapeo objeto-relacional. Es una técnica que permite relacionar las clases y objetos de un lenguaje de programación con las tablas y registros de una base de datos relacional.

En EurekaBank:

*Tabla 9. ORM entre objetos de Apache NetBeans y tablas de MySQL.*
| Programación Java | Base de datos MySQL |
| --- | --- |
| Clase Cliente | Tabla clientes |
| Clase Cuenta | Tabla cuentas |
| Clase Movimiento | Tabla movimientos |
| Atributo nombre | Columna nombre |
| Objeto cuenta | Registro de una cuenta |
| Relación @OneToMany | Relación uno a muchos |

Por ejemplo, en lugar de escribir manualmente una sentencia SQL para recuperar cada cuenta, Hibernate puede transformar una consulta de objetos en SQL.

#### CREAR EL ARCHIVO PERSISTENCE.XML
En NetBeans:
1. Abrir src/main/resources.
2. Crear la carpeta META-INF.
3. Crear el archivo persistence.xml.

Contenido:
*Ver el código de Código 2. Contenido del archivo persistence.xml.*

Reemplazar:
- ENDPOINT: dirección de la instancia MySQL.
- USUARIO_DB: usuario de conexión.
- CONTRASENA_DB: contraseña correspondiente.
En un proyecto real, las credenciales no deben incluirse directamente en persistence.xml. Deben suministrarse mediante variables de entorno o un gestor de secretos. La conexión debe exigir TLS y validar el certificado del servidor.
La propiedad hibernate.hbm2ddl.auto=validate indica que Hibernate verificará que las entidades correspondan con las tablas existentes, sin crear ni modificar automáticamente el esquema.
*Código 2. Contenido del archivo persistence.xml.*

```xml
<?xml version="1.0" encoding="UTF-8"?>
<persistence xmlns="https://jakarta.ee/xml/ns/persistence"
             xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
             xsi:schemaLocation="
             https://jakarta.ee/xml/ns/persistence
             https://jakarta.ee/xml/ns/persistence/persistence_3_1.xsd"
             version="3.1">
    <persistence-unit name="EurekaBankPU"
                      transaction-type="RESOURCE_LOCAL">
        <provider>
            org.hibernate.jpa.HibernatePersistenceProvider
        </provider>
        <class>com.eurekabank.model.Cliente</class>
        <class>com.eurekabank.model.Usuario</class>
        <class>com.eurekabank.model.Cuenta</class>
        <class>com.eurekabank.model.Movimiento</class>
        <properties>
            <property name="jakarta.persistence.jdbc.driver"
                      value="com.mysql.cj.jdbc.Driver"/>
            <property name="jakarta.persistence.jdbc.url"
                      value="jdbc:mysql://ENDPOINT:3306/eurekabank_db?useSSL=true&amp;serverTimezone=UTC"/>
            <property name="jakarta.persistence.jdbc.user"
                      value="USUARIO_DB"/>
            <property name="jakarta.persistence.jdbc.password"
                      value="CONTRASENA_DB"/>
            <property name="hibernate.dialect"
                      value="org.hibernate.dialect.MySQLDialect"/>
            <property name="hibernate.hbm2ddl.auto"
                      value="validate"/>
            <property name="hibernate.show_sql"
                      value="true"/>
            <property name="hibernate.format_sql"
                      value="true"/>
        </properties>
    </persistence-unit>
</persistence>
```

#### CREAR LA CLASE DE CONEXIÓN JPA
Crear el paquete:

```
com.eurekabank.config
```

Crear la clase JpaUtil.java:

```java
package com.eurekabank.config;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
public class JpaUtil {
    private static final EntityManagerFactory FACTORY =
        Persistence.createEntityManagerFactory("EurekaBankPU");
    public static EntityManager getEntityManager() {
        return FACTORY.createEntityManager();
    }
    public static void close() {
        if (FACTORY.isOpen()) {
            FACTORY.close();
        }
    }
}
```
Explicación:
- EntityManagerFactory: crea administradores de persistencia.
- EntityManager: permite consultar, insertar, actualizar y eliminar objetos.
- createEntityManager(): crea una sesión de trabajo con la base de datos.
- close(): libera los recursos.

La fábrica se crea una sola vez por aplicación y los EntityManager se crean y cierran para cada unidad de trabajo.

### IMPLEMENTAR LAS CLASES DEL MODELO (MODEL)
En esta etapa aplicaremos POO y ORM mediante anotaciones JPA.

#### Clase Cliente.java
Crear el paquete:

```
    com.eurekabank.model
```
Crear la clase Cliente.java:
*Ver el código de Código 3. Clase Cliente.java.*
Análisis de POO y ORM:
- @Entity: identifica la clase como entidad persistente.
- @Table: indica la tabla asociada.
- @Id: identifica la clave primaria.
- @GeneratedValue: establece la generación automática del identificador.
- @Column: configura la correspondencia con las columnas.
- @OneToMany: representa la relación entre un cliente y varias cuentas.
- private: aplica encapsulamiento.
- Los métodos get y set permiten controlar el acceso a los atributos.
*Código 3. Clase Cliente.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Long idCliente;
    @Column(nullable = false, unique = true)
    private String identificacion;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private String apellido;
    @Column(nullable = false, unique = true)
    private String correo;
    private String telefono;
    @OneToMany(mappedBy = "cliente")
    private List<Cuenta> cuentas = new ArrayList<>();
    public Cliente() {
    }
    public Long getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getIdentificacion() {
        return identificacion;
    }
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public List<Cuenta> getCuentas() {
        return cuentas;
    }
    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
```

#### Clase Cuenta.java
Esta clase representa las cuentas bancarias.

Crear la clase Cuenta.java:
*Ver el código de Código 4. Clase Cuenta.java.*

Observación:
se utiliza BigDecimal en lugar de double para representar cantidades monetarias. Esto evita los problemas de precisión binaria que pueden producirse al realizar operaciones financieras con números de punto flotante.

### Clase Movimiento.java
Esta clase representa los movimientos sobre las cuentas bancarias.

Crear la clase Movimiento.java:
*Ver el código de Código 5. Clase Movimiento.java.*

Observación:
se utiliza BigDecimal en lugar de double para representar cantidades monetarias. Esto evita los problemas de precisión binaria que pueden producirse al realizar operaciones financieras con números de punto flotante.

### Clase Usuario.java
Esta clase representa los usuarios.

Crear la clase Usuario.java:
*Ver el código de Código 6. Clase Usuario.java.*

#### ¿QUÉ SE CONSIGUE CON ESTAS ENTIDADES?
Se ha creado cuatro clases Java que representan las tablas de MySQL.

![Imagen 21](img/image14.png)

*Figura 8. Aplicación de ORM en el Mashup Web EurekaBank.*
*Código 4. Clase Cuenta.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "cuentas")
public class Cuenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cuenta")
    private Long idCuenta;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;
    @Column(name = "numero_cuenta", nullable = false,
            unique = true)
    private String numeroCuenta;
    private String tipo;
    @Column(precision = 15, scale = 2)
    private BigDecimal saldo;
    @Column(length = 3)
    private String moneda;
    private String estado;
    @OneToMany(mappedBy = "cuenta")
    private List<Movimiento> movimientos = new ArrayList<>();
    public Cuenta() {
    }
    public Long getIdCuenta() {
        return idCuenta;
    }
    public void setIdCuenta(Long idCuenta) {
        this.idCuenta = idCuenta;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public BigDecimal getSaldo() {
        return saldo;
    }
    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
    public String getMoneda() {
        return moneda;
    }
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public List<Movimiento> getMovimientos() {
        return movimientos;
    }
    public void setMovimientos(List<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }
}
```

*Código 5. Clase Movimiento.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name = "movimientos")
public class Movimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimiento")
    private Long idMovimiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta", nullable = false)
    private Cuenta cuenta;
    private String tipo;
    @Column(precision = 15, scale = 2)
    private BigDecimal valor;
    private LocalDateTime fecha;
    private String descripcion;
    @Column(name = "saldo_resultante",
            precision = 15, scale = 2)
    private BigDecimal saldoResultante;
    public Movimiento() {
    }
    @PrePersist
    public void antesDeGuardar() {
        if (fecha == null) {
            fecha = LocalDateTime.now();
        }
    }
    public Long getIdMovimiento() {
        return idMovimiento;
    }
    public void setIdMovimiento(Long idMovimiento) {
        this.idMovimiento = idMovimiento;
    }
    public Cuenta getCuenta() {
        return cuenta;
    }
    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public BigDecimal getSaldoResultante() {
        return saldoResultante;
    }
    public void setSaldoResultante(BigDecimal saldoResultante) {
        this.saldoResultante = saldoResultante;
    }
}
```

*Código 6. Clase Usuario.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false,
                unique = true)
    private Cliente cliente;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;
    private String rol;
    private boolean activo;
    public Usuario() {
    }
    public Long getIdUsuario() {
        return idUsuario;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
```

### IMPLEMENTAR LA CAPA REPOSITORY (ACCESO A DATOS)
La capa Repository permite centralizar las operaciones de persistencia.
Es importante diferenciarla del modelo:
- El modelo representa los objetos del negocio.
- El repositorio consulta y persiste esos objetos.
- El servicio aplica las reglas del negocio.

#### Crear CuentaRepository.java
Crear el paquete:

```
com.eurekabank.repository
```
Crear la clase CuentaRepository.java
*Ver el código de Código 7. Clase CuentaRepository.java.*

#### Crear MovimientoRepository.java
Crear la clase MovimientoRepository.java
*Ver el código de Código 8. Clase MovimientoRepository.java.*

### ¿QUÉ DEMUESTRA ESTE CÓDIGO?
Por ejemplo:

```
em.find(Cuenta.class, id);
```
Hibernate interpreta esta instrucción como una consulta para recuperar una entidad Cuenta a partir de su identificador.

No necesita escribir directamente:

```sql
SELECT * FROM cuentas
WHERE id_cuenta = 1;
```

Hibernate se encarga de generar y ejecutar la consulta correspondiente. Esto es precisamente una de las principales ventajas del ORM.

## IMPLEMENTAR LA CAPA SERVICE (LÓGICA DE NEGOCIO)
La capa Service es fundamental porque contiene las reglas que deben cumplirse antes de ejecutar una operación bancaria.
Por ejemplo:
- No se pueden registrar depósitos negativos.
- No se pueden realizar retiros con valores negativos.
- No se pueden retirar cantidades superiores al saldo disponible.
- No se pueden operar cuentas inactivas.
- Todas las operaciones deben registrarse en el historial.

#### Crear CuentaService.java
Crear el paquete:

```
com.eurekabank.Service
```
Crear la clase CuentaService.java
*Ver el código de Código 9. Clase CuentaService.java.*

*Código 7. Clase CuentaRepository.java.*

```sql
package com.eurekabank.repository;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Cuenta;
import jakarta.persistence.EntityManager;
import java.util.List;
public class CuentaRepository {
    public Cuenta buscarPorId(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Cuenta.class, id);
        } finally {
            em.close();
        }
    }
    public List<Cuenta> listarPorCliente(Long idCliente) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cuenta c " +
                "WHERE c.cliente.idCliente = :id",
                Cuenta.class)
                .setParameter("id", idCliente)
                .getResultList();
        } finally {
            em.close();
        }
    }
}
```

*Código 8. Clase MovimientoRepository.java.*

```sql
package com.eurekabank.repository;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Movimiento;
import jakarta.persistence.EntityManager;
import java.util.List;
public class MovimientoRepository {
    public List<Movimiento> listarPorCuenta(Long idCuenta) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Movimiento m " +
                "WHERE m.cuenta.idCuenta = :id " +
                "ORDER BY m.fecha DESC",
                Movimiento.class)
                .setParameter("id", idCuenta)
                .getResultList();
        } finally {
            em.close();
        }
    }
}
```

*Código 9. Clase CuentaService.java.*

```java
package com.eurekabank.service;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Cuenta;
import com.eurekabank.model.Movimiento;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
public class CuentaService {
    public void depositar(Long idCuenta, BigDecimal valor) {
        validarValor(valor);
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta cuenta = em.find(
                Cuenta.class,
                idCuenta,
                LockModeType.PESSIMISTIC_WRITE
            );
            validarCuenta(cuenta);
            BigDecimal nuevoSaldo =
                cuenta.getSaldo().add(valor);
            cuenta.setSaldo(nuevoSaldo);
            Movimiento movimiento = new Movimiento();
            movimiento.setCuenta(cuenta);
            movimiento.setTipo("DEPOSITO");
            movimiento.setValor(valor);
            movimiento.setDescripcion("Depósito bancario");
            movimiento.setSaldoResultante(nuevoSaldo);
            em.persist(movimiento);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                "Error al realizar el depósito", e
            );
        } finally {
            em.close();
        }
    }
    public void retirar(Long idCuenta, BigDecimal valor) {
        validarValor(valor);
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta cuenta = em.find(
                Cuenta.class,
                idCuenta,
                LockModeType.PESSIMISTIC_WRITE
            );
            validarCuenta(cuenta);
            if (cuenta.getSaldo().compareTo(valor) < 0) {
                throw new IllegalArgumentException(
                    "Saldo insuficiente"
                );
            }
            BigDecimal nuevoSaldo =
                cuenta.getSaldo().subtract(valor);
            cuenta.setSaldo(nuevoSaldo);
            Movimiento movimiento = new Movimiento();
            movimiento.setCuenta(cuenta);
            movimiento.setTipo("RETIRO");
            movimiento.setValor(valor);
            movimiento.setDescripcion("Retiro bancario");
            movimiento.setSaldoResultante(nuevoSaldo);
            em.persist(movimiento);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                "Error al realizar el retiro", e
            );
        } finally {
            em.close();
        }
    }
    private void validarValor(BigDecimal valor) {
        if (valor == null ||
            valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "El valor debe ser mayor que cero"
            );
        }
    }
    private void validarCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException(
                "La cuenta no existe"
            );
        }
        if (!"ACTIVA".equals(cuenta.getEstado())) {
            throw new IllegalArgumentException(
                "La cuenta no está activa"
            );
        }
    }
}
```

#### ANALIZAR LA IMPLEMENTACIÓN
Observe la siguiente instrucción:

```
cuenta.getSaldo().add(valor);
```
Esta operación suma el valor del depósito al saldo actual.

Para los retiros:

```
    cuenta.getSaldo().subtract(valor);
```
Se resta el valor solicitado.

Una característica importante es:

```
em.getTransaction().begin();
```
Inicia una transacción.

```
em.getTransaction().commit();
```
Confirma los cambios.

```
em.getTransaction().rollback();
```
Revierte los cambios si se produce un error.

También se utiliza:

```
LockModeType.PESSIMISTIC_WRITE
```
Esto solicita un bloqueo de escritura sobre el registro de la cuenta durante la operación, evitando que dos transacciones concurrentes modifiquen simultáneamente el saldo leído.

Para un sistema bancario real todavía serían necesarios controles adicionales, como idempotencia, auditoría, límites transaccionales, controles de autorización y mecanismos de conciliación.

#### EJEMPLO DE EJECUCIÓN
Suponga que la cuenta tiene un saldo inicial de:
![Imagen 30](img/image15.png)
*Figura 9. Ejemplo de ejecución del Mashup Web EurekaBank.*

El sistema debe almacenar tres elementos fundamentales:
1. El saldo actualizado de la cuenta.
2. El registro del depósito.
3. El registro del retiro.
Las tres modificaciones deben ejecutarse dentro de sus respectivas transacciones.
### IMPLEMENTAR EL MASHUP: CONSUMIR UNA API REST EXTERNA
Esta es la parte que convierte nuestro proyecto bancario tradicional en un Mashup Web. Se va a integrar el servicio externo Frankfurter API, que proporciona información sobre tasas de cambio de monedas.

Esta API permite consultar tasas de referencia sin necesidad de una clave API, sus datos no son cotizaciones bursátiles en tiempo real; corresponden a referencias publicadas por sus fuentes oficiales.

Documentación: [Frankfurter API](https://frankfurter.dev/es/?utm_source=chatgpt.com).
[Frankfurter | API gratuita de tipos de cambio](https://frankfurter.dev/es/?utm_source=chatgpt.com)

### FUNCIONAMIENTO DE LA INTEGRACIÓN
EurekaBank utilizará la siguiente dirección para consultar la tasa entre USD y EUR:

```
https://api.frankfurter.dev/v2/rate/usd/eur
```

La API devolverá una respuesta JSON similar a:

```yaml
{
  "date": "2026-11-24",
  "base": "USD",
  "quote": "EUR",
  "rate": 0.86
}
```
Los valores son ilustrativos; la aplicación debe utilizar la tasa que realmente devuelva el servicio.

#### Crear FrankfurterClient.java
En NetBeans:
1. Abrir el paquete integration.
2. Crear la clase FrankfurterClient.java.
*Ver el código de Código 10. Clase FrankfurterClient.java.*

#### EXPLICACIÓN DEL CÓDIGO
*Tabla 10. Explicación del código.*

| Instrucción | Función |
| --- | --- |
| HttpClient | Permite realizar solicitudes HTTP. |
| HttpRequest | Construye la petición al servicio externo. |
| HttpResponse | Recibe la respuesta del servidor. |
| URI | Identifica la dirección del servicio. |
| ObjectMapper | Procesa el contenido JSON. |
| decimalValue() | Recupera la tasa como BigDecimal. |
| statusCode() | Comprueba el resultado de la petición HTTP. |

#### IMPLEMENTAR EL SERVICIO DE CONVERSIÓN
Crear ConversionService.java:
*Ver el código de Código 11. Clase FrankfurterClient.java.*

*Código 10. Clase FrankfurterClient.java.*

```java
package com.eurekabank.integration;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
public class FrankfurterClient {
    private final HttpClient client;
    private final ObjectMapper mapper;
    public FrankfurterClient() {
        this.client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
        this.mapper = new ObjectMapper();
    }
    public BigDecimal obtenerTasa(
        String origen,
        String destino
    ) {
        String url =
            "https://api.frankfurter.dev/v2/rate/"
            + origen + "/" + destino;
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();
            HttpResponse<String> response =
                client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
                );
            if (response.statusCode() != 200) {
                throw new RuntimeException(
                    "Error en el servicio externo: "
                    + response.statusCode()
                );
            }
            JsonNode json =
                mapper.readTree(response.body());
            return json.get("rate").decimalValue();
        } catch (Exception e) {
            throw new RuntimeException(
                "No se pudo consultar la tasa de cambio", e
            );
        }
    }
}
```

*Código 11. Clase ConversionService.java.*

```java
package com.eurekabank.service;
import com.eurekabank.integration.FrankfurterClient;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class ConversionService {
    private final FrankfurterClient api =
        new FrankfurterClient();
    public BigDecimal convertir(
        BigDecimal importe,
        String origen,
        String destino
    ) {
        if (importe == null ||
            importe.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Importe inválido"
            );
        }
        if (origen == null || destino == null ||
            !origen.matches("[A-Z]{3}") ||
            !destino.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException(
                "Código de moneda inválido"
            );
        }
        if (origen.equals(destino)) {
            return importe.setScale(
                2, RoundingMode.HALF_UP
            );
        }
        BigDecimal tasa =
            api.obtenerTasa(origen, destino);
        return importe.multiply(tasa)
            .setScale(2, RoundingMode.HALF_UP);
    }
}
```

#### EJEMPLO DE CONVERSIÓN
Suponga:
- Importe: 2.500 USD.
- Moneda de origen: USD.
- Moneda de destino: EUR.
- Tasa de cambio ilustrativa: 0,86.

La operación será:

![Imagen 55](img/image16.png)
*Figura 10. Ejemplo de conversión en el Mashup Web EurekaBank.*
¿Por qué esto es un Mashup?
Porque la aplicación utiliza simultáneamente:
- La información de saldos de MySQL.
- Las tasas de conversión de Frankfurter.
- La lógica de conversión desarrollada en Java.
- Una interfaz web propia de EurekaBank.
El usuario percibe toda esta información como parte de una única aplicación.

### IMPLEMENTAR LOS CONTROLADORES (CONTROLLER)
Los controladores reciben las solicitudes HTTP realizadas desde el navegador y coordinan la ejecución de los servicios.

Para ello utilizará Servlets de Jakarta.

Crear el paquete:

```
com.eurekabank.controller
```

Crear el Servlet CuentaServlet.java
*Ver el código de Código 12. Servlet CuentaServlet.java.*
*Código 12. Servlet CuentaServlet.java.*

```sql
package com.eurekabank.controller;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Cuenta;
import jakarta.persistence.EntityManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
@WebServlet("/cuentas")
public class CuentaServlet extends HttpServlet {
    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        Long clienteId = (Long)
            session.getAttribute("clienteId");
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Cuenta> cuentas = em.createQuery(
                "SELECT c FROM Cuenta c " +
                "WHERE c.cliente.idCliente = :id",
                Cuenta.class
            )
            .setParameter("id", clienteId)
            .getResultList();
            request.setAttribute("cuentas", cuentas);
            request.getRequestDispatcher(
                "/WEB-INF/views/cuentas.jsp"
            ).forward(request, response);
        } finally {
            em.close();
        }
    }
}
```

### ¿QUÉ HACE EL CONTROLADOR?
1. Recibe una solicitud del navegador.
2. Verifica que exista una sesión autenticada.
3. Obtiene el identificador del cliente desde la sesión.
4. Consulta exclusivamente las cuentas pertenecientes a ese cliente.
5. Envía los resultados a la vista cuentas.jsp.
Una característica de seguridad importante es que el identificador del cliente no se recibe libremente desde el navegador. Se obtiene de la sesión autenticada.

### Crear MovimientoServlet.java
Este controlador se encargará de procesar depósitos y retiros.

Crear el Servlet MovimientoServlet.java
*Ver el código de Código 13. Servlet MovimientoServlet.java.*
Este controlador es un ejemplo didáctico. Para una aplicación completa, las respuestas de error deben gestionarse mediante mensajes controlados, registro de auditoría y protección CSRF en las operaciones POST.
### Crear ConversionServlet.java
Este controlador conectará la interfaz web con el servicio externo.
Crear el Servlet ConversionServlet.java
*Ver el código de Código 14. Servlet ConversionServlet.java.*

#### IMPLEMENTAR LA VISTA (VIEW)
La vista representa la interfaz que utilizará el cliente de EurekaBank.
Utilizaremos:
- JSP.
- HTML5.
- CSS3.
- JavaScript.

Las páginas JSP estarán ubicadas en:

```
src/main/webapp/WEB-INF/views/
```

La ubicación dentro de WEB-INF evita que el usuario acceda directamente a ellas mediante una URL. Debe ingresar a través de los controladores.

#### CREAR LA PÁGINA DE INICIO DE SESIÓN
Archivo:
login.jsp
*Ver el código de Código 15. Formulario login.jsp*

*Código 13. Servlet MovimientoServlet.java.*

```sql
package com.eurekabank.controller;
import com.eurekabank.service.CuentaService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
@WebServlet("/movimientos")
public class MovimientoServlet extends HttpServlet {
    private final CuentaService servicio =
        new CuentaService();
    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        try {
            Long idCuenta = Long.valueOf(
                request.getParameter("idCuenta")
            );
            Long clienteId = (Long)
                session.getAttribute("clienteId");
            String tipo = request.getParameter("tipo");
            BigDecimal valor = new BigDecimal(
                request.getParameter("valor")
            );
            // Verificar que la cuenta pertenece
            // al cliente autenticado.
            if (!perteneceAlCliente(idCuenta, clienteId)) {
                response.sendError(
                    HttpServletResponse.SC_FORBIDDEN
                );
                return;
            }
            if ("DEPOSITO".equals(tipo)) {
                servicio.depositar(idCuenta, valor);
            } else if ("RETIRO".equals(tipo)) {
                servicio.retirar(idCuenta, valor);
            } else {
                throw new IllegalArgumentException(
                    "Tipo de movimiento inválido"
                );
            }
            response.sendRedirect(
                request.getContextPath() +
                "/cuentas?resultado=exito"
            );
        } catch (NumberFormatException |
                 IllegalArgumentException e) {
            response.sendRedirect(
                request.getContextPath() +
                "/cuentas?resultado=error"
            );
        } catch (Exception e) {
            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }
    private boolean perteneceAlCliente(
        Long idCuenta,
        Long idCliente
    ) {
        var em = com.eurekabank.config.JpaUtil
            .getEntityManager();
        try {
            Long cantidad = em.createQuery(
                "SELECT COUNT(c) FROM Cuenta c " +
                "WHERE c.idCuenta = :cuenta " +
                "AND c.cliente.idCliente = :cliente",
                Long.class
            )
            .setParameter("cuenta", idCuenta)
            .setParameter("cliente", idCliente)
            .getSingleResult();
            return cantidad > 0;
        } finally {
            em.close();
        }
    }
}
```

*Código 14. Servlet ConversionServlet.java.*

```java
package com.eurekabank.controller;
import com.eurekabank.service.ConversionService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
@WebServlet("/conversion")
public class ConversionServlet extends HttpServlet {
    private final ConversionService servicio =
        new ConversionService();
    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        try {
            BigDecimal importe = new BigDecimal(
                request.getParameter("importe")
            );
            String origen =
                request.getParameter("origen");
            String destino =
                request.getParameter("destino");
            BigDecimal resultado = servicio.convertir(
                importe, origen, destino
            );
            request.setAttribute("resultado", resultado);
            request.setAttribute("importe", importe);
            request.setAttribute("origen", origen);
            request.setAttribute("destino", destino);
            request.getRequestDispatcher(
                "/WEB-INF/views/conversion.jsp"
            ).forward(request, response);
        } catch (Exception e) {
            response.sendRedirect(
                request.getContextPath() +
                "/conversion?error=1"
            );
        }
    }
}
```

*Código 15. Formulario login.jsp*

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Acceso EurekaBank</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="login-container">
    <h1>EurekaBank</h1>
    <h2>Acceso al sistema</h2>
    <form method="POST"
          action="${pageContext.request.contextPath}/login">
        <label>Usuario:</label>
        <input type="text"
               name="username"
               required>
        <label>Contraseña:</label>
        <input type="password"
               name="password"
               required>
      
    <button type="submit">
            Iniciar sesión
        </button>
    </form>
</div>
</body>
</html>
```

#### CREAR EL CONTROLADOR DE AUTENTICACIÓN
El inicio de sesión debe verificar las credenciales contra la tabla usuarios, comprobar el hash BCrypt y crear una sesión.

Para ello se puede implementar un LoginServlet con estas responsabilidades:
1. Recibir usuario y contraseña mediante POST.
2. Consultar el usuario en la base de datos.
3. Verificar que esté activo.
4. Comparar la contraseña mediante BCrypt.checkpw().
5. Invalidar una sesión previa si existe.
6. Crear una nueva sesión.
7. Guardar en la sesión el identificador del cliente y su rol.
8. Redirigir al dashboard.
Ejemplo del núcleo de validación:

```
boolean credencialesValidas =
    usuario != null
    && usuario.isActivo()
    && BCrypt.checkpw(
        password,
        usuario.getPasswordHash()
    );
```
Para completar el mecanismo deben implementarse también las restricciones por rol, los mensajes genéricos ante credenciales incorrectas, la limitación de intentos y la invalidación de sesiones.

#### CREAR EL DASHBOARD DE EUREKABANK
Archivo:
dashboard.jsp
*Ver el código de Código 16. Formulario dashboard.jsp*

#### CREAR LA VISTA DE CUENTAS
Archivo:
cuentas.jsp
*Ver el código de Código 17. Formulario cuentas.jsp*
Para una implementación más robusta, recomiendo utilizar JSTL y Expression Language en lugar de scriptlets JSP, además de escapar los valores mostrados para prevenir XSS.

#### CREAR LA VISTA DE CONVERSIÓN MONETARIA
Archivo:
conversion.jsp
*Ver el código de Código 18. Formulario conversion.jsp*
La vista muestra la información devuelta por el controlador. La comunicación con la API REST no debe realizarse directamente desde el JSP.

#### DISEÑAR LA INTERFAZ GRÁFICA CON CSS
Crear:
src/main/webapp/css/estilos.css
*Ver el código de Código 19. Archivo estilos.css*
*Código 16. Formulario Dashboard.jsp*

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Dashboard EurekaBank</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<header>
    <h1>EurekaBank</h1>
    <p>Bienvenido al sistema bancario</p>
</header>
<nav>
    <a href="${pageContext.request.contextPath}/cuentas">
        Mis cuentas
    </a>
    <a href="${pageContext.request.contextPath}/conversion">
        Conversión monetaria
    </a>
    <a href="${pageContext.request.contextPath}/logout">
        Cerrar sesión
    </a>
</nav>
<main>
    <h2>Panel principal</h2>
    <p>Bienvenido a EurekaBank.</p>
    <section class="card">
        <h3>Servicios disponibles</h3>
        <ul>
            <li>Consulta de cuentas bancarias.</li>
            <li>Consulta de saldos.</li>
            <li>Consulta de movimientos.</li>
            <li>Registro de depósitos.</li>
            <li>Registro de retiros.</li>
            <li>Conversión de monedas.</li>
        </ul>
    </section>
</main>
</body>
</html>
```

*Código 17. Formulario Cuentas.jsp*

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.eurekabank.model.Cuenta" %>
<%
    List<Cuenta> cuentas =
        (List<Cuenta>) request.getAttribute("cuentas");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Mis cuentas - EurekaBank</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<h1>Mis cuentas bancarias</h1>
<table>
    <thead>
        <tr>
            <th>Número</th>
            <th>Tipo</th>
            <th>Saldo</th>
            <th>Moneda</th>
            <th>Estado</th>
        </tr>
    </thead>
    <tbody>
    <% for (Cuenta cuenta : cuentas) { %>
        <tr>
            <td>
                <%= cuenta.getNumeroCuenta() %>
            </td>
            <td>
                <%= cuenta.getTipo() %>
            </td>
            <td>
                <%= cuenta.getSaldo() %>
            </td>
            <td>
                <%= cuenta.getMoneda() %>
            </td>
            <td>
                <%= cuenta.getEstado() %>
            </td>
        </tr>
    <% } %>
    </tbody>
</table>
<a href="${pageContext.request.contextPath}/dashboard">
    Regresar
</a>
</body>
</html>
```

*Código 18. Formulario Conversion.jsp*

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Conversión monetaria</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<h1>Conversor monetario EurekaBank</h1>
<p>Servicio integrado mediante API REST externa.</p>
<form method="POST"
      action="${pageContext.request.contextPath}/conversion">
    <label>Importe:</label>
    <input type="number"
           name="importe"
           min="0"
           step="0.01"
           required>
    <label>Moneda de origen:</label>
    <select name="origen">
        <option value="USD">Dólar (USD)</option>
        <option value="EUR">Euro (EUR)</option>
        <option value="GBP">Libra (GBP)</option>
    </select>
    <label>Moneda de destino:</label>
    <select name="destino">
        <option value="EUR">Euro (EUR)</option>
        <option value="USD">Dólar (USD)</option>
        <option value="GBP">Libra (GBP)</option>
    </select>
    <button type="submit">
        Convertir
    </button>
</form>
<% if (request.getAttribute("resultado") != null) { %>
    <h2>Resultado de conversión</h2>
    <p>
        Importe:
        <%= request.getAttribute("importe") %>
    </p>
    <p>
        Resultado:
        <%= request.getAttribute("resultado") %>
        <%= request.getAttribute("destino") %>
    </p>
<% } %>
</body>
</html>
```

*Código 19. Archivo estilos.css*

```yaml
* {
    box-sizing: border-box;
}
body {
    font-family: Arial, sans-serif;
    background-color: #f1f4f8;
    margin: 0;
    padding: 30px;
    color: #263445;
}
header {
    background-color: #123c69;
    color: white;
    padding: 25px;
    border-radius: 10px;
}
header h1 {
    margin: 0;
}
nav {
    margin: 20px 0;
    background-color: white;
    padding: 15px;
    border-radius: 8px;
}
nav a {
    text-decoration: none;
    margin-right: 20px;
    color: #123c69;
    font-weight: bold;
}
.card,
.login-container {
    background-color: white;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 2px 8px #00000015;
}
.login-container {
    max-width: 400px;
    margin: 70px auto;
}
input, select {
    width: 100%;
    padding: 12px;
    margin: 10px 0 18px;
    border: 1px solid #ccd3dc;
    border-radius: 5px;
}
button {
    background-color: #123c69;
    color: white;
    padding: 12px 20px;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}
table {
    width: 100%;
    border-collapse: collapse;
    background: white;
}
th, td {
    border: 1px solid #ddd;
    padding: 12px;
    text-align: left;
}
th {
    background-color: #123c69;
    color: white;
}
```

### IMPLEMENTAR EL FLUJO COMPLETO DEL MASHUP
Una vez implementadas las capas anteriores, debemos comprender cómo interactúan todas ellas. Suponga que un cliente desea consultar su saldo y conocer su equivalente en euros.

#### SECUENCIA DE EJECUCIÓN DEL MASHUP
1. Cliente ingresa a EurekaBank
Introduce su usuario y contraseña.
2. LoginServlet
Valida las credenciales y crea la sesión.
3. CuentaServlet
Recibe la solicitud de consulta de cuentas.
4. CuentaService / CuentaRepository
Recuperan la información de la cuenta mediante Hibernate.
5. MySQL en AWS
Devuelve los datos bancarios almacenados.
6. ConversionService
Recibe el saldo y las monedas seleccionadas.
7. FrankfurterClient
Realiza una petición HTTP a la API REST externa.
8. Servicio Frankfurter
Devuelve la tasa de conversión en formato JSON.
9. Vista JSP
Presenta el saldo y su equivalente convertido.

#### EJEMPLO DE RESULTADO ESPERADO

![Imagen 57](img/image17.png)
*Figura 11. Ejemplo del resultado esperado dell Mashup Web EurekaBank.*

El dashboard debe permitir visualizar:
*Tabla 11. Información del dashboard.*

| Información | Ejemplo |
| --- | --- |
| Cliente | Juan Pérez |
| Número de cuenta | 22000012345 |
| Saldo | USD 2.700,00 |
| Moneda de conversión | EUR |
| Tasa de cambio | Consultada mediante API |
| Saldo equivalente | Calculado por Java |

La tasa y el resultado deben indicar la fecha de referencia de la cotización.

### CONFIGURAR Y EJECUTAR LA APLICACIÓN EN PAYARA SERVER
Una vez terminada la programación, debemos desplegar la aplicación en el servidor.

#### REGISTRAR PAYARA SERVER EN NETBEANS
1. Abrir Apache NetBeans.
2. Seleccionar la pestaña Services.
3. Ubicar la sección Servers.
4. Seleccionar Add Server.
5. Elegir Payara Server.
6. Seleccionar la carpeta donde está instalado Payara.
7. Configurar el dominio de ejecución.
8. Finalizar el asistente.

#### COMPILAR EL PROYECTO
Seleccionar el proyecto EurekaBankMashup.
Ejecutar:

```
    Clean and Build
```
Maven generará:

```
    target/EurekaBankMashup.war
```
El archivo WAR contiene la aplicación web preparada para desplegarse.

#### DESPLEGAR LA APLICACIÓN
Hacer clic derecho sobre el proyecto y seleccionar:

```
Run
```
NetBeans realizará las siguientes operaciones:
1. Compilar las clases Java.
2. Empaquetar los archivos JSP, CSS y JavaScript.
3. Generar el archivo WAR.
4. Desplegarlo en Payara.
5. Iniciar la aplicación web.

#### ACCEDER A LA APLICACIÓN
La dirección será similar a:

```
    http://localhost:8080/EurekaBankMashup/
```
El puerto puede variar según la configuración del servidor.
## PRUEBAS FUNCIONALES DE EUREKABANK
Una aplicación no está terminada solamente porque compile. Es necesario verificar que cumpla con los requerimientos establecidos. Se propone ejecutar las siguientes pruebas.

### PRUEBA DE CONEXIÓN CON MYSQL
Objetivo: comprobar que la aplicación puede conectarse a la base de datos alojada en AWS.

*Tabla 12. Prueba de conexión con MySQL.*

| Actividad | Resultado esperado |
| --- | --- |
| Iniciar Payara | Servidor iniciado correctamente. |
| Inicializar Hibernate | Se crea EntityManagerFactory. |
| Conectar con MySQL | Conexión establecida. |
| Consultar clientes | Se recuperan los registros. |
| Consultar cuentas | Se recuperan las cuentas bancarias. |

### PRUEBAS DE OPERACIONES BANCARIAS
Suponga que la cuenta tiene un saldo inicial de USD 2.500.

*Tabla 13. Prueba de operaciones bancarias.*

| Caso | Operación | Valor | Resultado esperado |
| --- | --- | --- | --- |
| CP01 | Consultar saldo | — | USD 2.500 |
| CP02 | Depositar | USD 500 | USD 3.000 |
| CP03 | Retirar | USD 300 | USD 2.700 |
| CP04 | Retirar más del saldo | USD 5.000 | Operación rechazada |
| CP05 | Depositar valor negativo | -100 | Operación rechazada |
| CP06 | Retirar valor cero | 0 | Operación rechazada |
| CP07 | Operar cuenta inexistente | — | Operación rechazada |
| CP08 | Operar cuenta inactiva | — | Operación rechazada |
|   |   |   |   |

### PRUEBAS DEL SERVICIO REST
*Tabla 14. Prueba del servicio Rest.*

| Caso | Prueba | Resultado esperado |
| --- | --- | --- |
| API01 | Consultar USD a EUR | Obtener tasa de cambio. |
| API02 | Consultar EUR a USD | Obtener tasa de cambio. |
| API03 | Convertir USD 100 a EUR | Calcular el importe convertido. |
| API04 | Consultar una moneda no admitida | Mostrar error controlado. |
| API05 | Simular indisponibilidad de API | Informar que el servicio externo no está disponible. |
| API06 | Consultar monedas iguales | Devolver el importe original. |

### PRUEBAS DE INTEGRACIÓN DEL MASHUP
Estas pruebas son especialmente importantes porque permiten verificar la integración de fuentes heterogéneas.

*Tabla 15. Prueba de integración del Mashup EurekaBank.*

| Caso | Fuente 1 | Fuente 2 | Resultado esperado |
| --- | --- | --- | --- |
| INT01 | MySQL | Frankfurter | Mostrar saldo y tasa de cambio. |
| INT02 | MySQL | Frankfurter | Mostrar saldo convertido. |
| INT03 | MySQL | API no disponible | Mostrar saldo y advertir que no fue posible obtener la tasa. |
| INT04 | MySQL | Frankfurter | Mostrar la fecha de referencia de la tasa. |

### EJEMPLO DE PRUEBA INTEGRAL
Escenario: un cliente desea conocer el equivalente en euros de su saldo bancario.

Datos de entrada:
- Cliente: Juan Pérez.
- Saldo en MySQL: USD 2.700.
- Moneda de origen: USD.
- Moneda de destino: EUR.
- Tasa ilustrativa: 0,86.

Resultado:

![Imagen 59](img/image18.png)
*Figura 12. Ejemplo de prueba integral del Mashup Web EurekaBank.*

### APLICACIÓN DE LOS CONCEPTOS ARQUITECTÓNICOS Y TECNOLÓGICOS
Es importante que los estudiantes puedan identificar dónde se aplica cada tecnología y qué problema resuelve.

*Tabla 16. Aplicación de conceptos arquitectónicos y tecnológicos del Mashup EurekaBank.*
| Concepto | Implementación en EurekaBank | Beneficio |
| --- | --- | --- |
| Mashup Web | Integración de MySQL y Frankfurter API. | Combina información de diferentes fuentes. |
| MVC | JSP, Servlets y Modelo. | Separa responsabilidades. |
| POO | Clases Cliente, Cuenta y Movimiento. | Facilita reutilización y mantenimiento. |
| Encapsulamiento | Atributos privados y métodos de acceso. | Protege los datos de los objetos. |
| Abstracción | Entidades y servicios de negocio. | Oculta detalles de implementación. |
| Herencia | Puede utilizarse en jerarquías de tipos de cuentas. | Reutiliza comportamiento común. |
| Polimorfismo | Interfaces para distintos proveedores de tasas. | Facilita sustituir servicios externos. |
| ORM | Hibernate. | Relaciona objetos Java con tablas MySQL. |
| JPA | Anotaciones y EntityManager. | Estandariza la persistencia. |
| API REST | Frankfurter. | Permite consumir información externa. |
| JSON | Respuestas de Frankfurter. | Facilita el intercambio de información. |
| Maven | Archivo pom.xml. | Gestiona dependencias y compilación. |
| Jakarta Servlet | Controladores. | Procesa solicitudes HTTP. |
| MySQL Cloud | Amazon RDS. | Almacena información remotamente. |

### MEJORAS RECOMENDADAS PARA COMPLETAR EL PROYECTO
El ejemplo desarrollado establece una base funcional para el aprendizaje. Sin embargo, para que el proyecto tenga una arquitectura más completa, recomiendo implementar las siguientes mejoras.

### MEJORAS ARQUITECTÓNICAS
- Implementar interfaces para los repositorios y servicios.
- Crear una clase abstracta para operaciones bancarias comunes, si existen comportamientos compartidos.
- Incorporar DTO (Data Transfer Objects) para evitar enviar entidades JPA directamente a las vistas.
- Implementar inyección de dependencias mediante CDI.
- Incorporar manejo centralizado de excepciones.
- Separar la configuración de persistencia de las credenciales.
- Implementar pruebas unitarias de los servicios.

### MEJORAS EN LA INTEGRACIÓN MASHUP
- Implementar caché de tasas de cambio.
- Mostrar la fecha de actualización de los datos.
- Controlar tiempos de espera de la API.
- Implementar reintentos limitados.
- Incorporar un mecanismo de respaldo cuando el servicio externo no responda.
- Permitir agregar otros proveedores de tasas de cambio.

Por ejemplo, podríamos definir:

```
public interface ExchangeRateProvider {
    BigDecimal obtenerTasa(
        String origen,
        String destino
    );
}
```

Después podría implementar:

```java
public class FrankfurterProvider
    implements ExchangeRateProvider {
    // Implementación del proveedor
}
```
De esta manera, EurekaBank podría incorporar otro proveedor sin tener que modificar toda la aplicación.

### MEJORAS DE SEGURIDAD
Para una aplicación financiera real, es indispensable incorporar:
1. HTTPS obligatorio.
2. Contraseñas almacenadas mediante algoritmos seguros de hash.
3. Protección contra SQL Injection mediante consultas parametrizadas.
4. Protección contra XSS y CSRF.
5. Control de acceso basado en roles.
6. Control de sesiones y expiración automática.
7. Auditoría de las operaciones.
8. Protección frente a ataques de fuerza bruta.
9. Transacciones bancarias con controles de concurrencia.
10. Gestión segura de credenciales y secretos.
Advertencia: el prototipo presentado no debe utilizarse para administrar dinero real ni información bancaria sensible. Una aplicación bancaria productiva requiere controles de seguridad, disponibilidad, auditoría, cumplimiento normativo y pruebas mucho más rigurosas.
### CORRECCIONES NECESARIAS PARA EJECUTAR EL PROYECTO COMPLETO
Antes de considerar finalizado el taller, hay cuatro detalles técnicos que deben completarse en el código presentado.

CORREGIR EL BLOQUE CATCH DE MOVIMIENTOSERVLET
En Java no se pueden colocar NumberFormatException e IllegalArgumentException juntas en el mismo multi-catch, porque la primera hereda de la segunda.

Utilizar:

```
} catch (IllegalArgumentException e) {
    response.sendRedirect(
        request.getContextPath() +
        "/cuentas?resultado=error"
    );
}
```
IMPLEMENTAR EL MÉTODO GET de ConversionServlet
El enlace del dashboard necesita mostrar el formulario de conversión. Añadir:

```
@Override
protected void doGet(
    HttpServletRequest request,
    HttpServletResponse response
) throws IOException {
    request.getRequestDispatcher(
        "/WEB-INF/views/conversion.jsp"
    ).forward(request, response);
}
```

CREAR LOS CONTROLADORES PENDIENTES
También deben implementarse:
- LoginServlet: autenticar usuarios y establecer sesiones.
- DashboardServlet: consultar los datos del cliente y mostrar el panel.
- LogoutServlet: invalidar la sesión y regresar al inicio de sesión.

IMPLEMENTAR LAS CONSULTAS DE MOVIMIENTOS
Se debe agregar un controlador que consulte los movimientos de una cuenta, verificando previamente que dicha cuenta pertenezca al cliente autenticado.

Con estas implementaciones adicionales se completa el flujo de navegación entre los módulos del sistema.

### RESULTADO FINAL DEL PROYECTO
Al terminar el taller, los estudiantes habrán construido una aplicación web con la siguiente arquitectura:
![Imagen 60](img/image19.png)
*Figura 13. Resultado final del Mashup Web EurekaBank.*
#### Módulos funcionales
- Autenticación de usuarios.
- Gestión de clientes.
- Consulta de cuentas.
- Consulta de saldos.
- Registro de depósitos y retiros simulados.
- Consulta de movimientos.
- Conversión de monedas.
- Integración de información bancaria y financiera externa.

### ACTIVIDADES DE APRENDIZAJE PARA LOS ESTUDIANTES
Para comprobar que los estudiantes comprendieron los conceptos, propongo las siguientes actividades complementarias.

*Tabla 17. Actividades de aprendizaje para los estudiantes.*
| N.º | Actividad | Resultado esperado |
| --- | --- | --- |
| 1 | Crear el proyecto Maven en NetBeans. | Proyecto web funcional. |
| 2 | Diseñar la base de datos MySQL. | Modelo relacional implementado. |
| 3 | Crear las entidades JPA. | Clases Java mapeadas. |
| 4 | Configurar Hibernate. | Persistencia funcional. |
| 5 | Implementar los repositorios. | Acceso a datos. |
| 6 | Implementar los servicios. | Reglas de negocio. |
| 7 | Crear los Servlets. | Controladores MVC. |
| 8 | Diseñar las páginas JSP. | Interfaz web. |
| 9 | Consumir Frankfurter API. | Integración REST. |
| 10 | Integrar MySQL y API externa. | Mashup Web funcional. |
| 11 | Ejecutar pruebas. | Evidencias de funcionamiento. |
| 12 | Desplegar en Payara. | Aplicación ejecutándose. |

### PREGUNTAS PARA ANALIZAR CON LOS ESTUDIANTES
Estas preguntas permiten evaluar si los estudiantes realmente comprenden las tecnologías utilizadas.
Pregunta 1. ¿Por qué EurekaBank constituye un Mashup Web y no solamente una aplicación web tradicional?

Pregunta 2. ¿Qué ventajas ofrece el patrón MVC frente a una aplicación que contiene toda la lógica de negocio dentro de los JSP?

Pregunta 3. ¿Cuál es la diferencia entre una entidad JPA y una tabla de MySQL?

Pregunta 4. ¿Qué función cumple Hibernate ORM y qué problema resuelve?

Pregunta 5. ¿Por qué se utiliza BigDecimal para almacenar y calcular valores monetarios?

Pregunta 6. ¿Qué sucedería si el servicio REST Frankfurter deja de funcionar?

Pregunta 7. ¿Por qué es conveniente separar los paquetes Controller, Model, Repository, Service e Integration?

Pregunta 8. ¿Qué ventajas ofrece almacenar la base de datos en AWS RDS en lugar de instalar MySQL únicamente en el computador del desarrollador?

Pregunta 9. ¿Cómo se aplican los cuatro pilares de la Programación Orientada a Objetos en EurekaBank?

Pregunta 10. ¿Qué cambios serían necesarios para convertir EurekaBank en una arquitectura basada en microservicios?

### RÚBRICA DE EVALUACIÓN DEL TALLER
Se propone evaluar el proyecto sobre 100 puntos.

*Tabla 18. Rúbrica de evaluación del taller.*
| Criterio | Ponderación |
| --- | --- |
| Diseño de la base de datos MySQL | 10 |
| Configuración de Maven y NetBeans | 5 |
| Implementación de POO | 10 |
| Implementación de Hibernate y JPA | 15 |
| Aplicación del patrón MVC | 15 |
| Implementación de reglas de negocio | 10 |
| Integración de API REST | 15 |
| Diseño de la interfaz web | 5 |
| Pruebas funcionales y de integración | 10 |
| Documentación técnica y sustentación | 5 |
| TOTAL | 100 |

## AMPLIACIÓN DEL PROYECTO EUREKABANK: IMPLEMENTACIÓN DE PAGOS MEDIANTE CÓDIGOS QR A ESTABLECIMIENTOS COMERCIALES
Se puede incorporar un nuevo módulo al proyecto anterior denominado Pagos mediante códigos QR, que permitirá que un cliente de EurekaBank escanee o ingrese un código QR de un establecimiento comercial, consulte la información del comercio, indique el importe que desea pagar y autorice una transferencia simulada desde su cuenta bancaria.

Esta ampliación es especialmente interesante desde el punto de vista académico porque permitirá integrar nuevos conceptos:
- Generación de códigos QR.
- Lectura y procesamiento de códigos QR.
- Servicios web REST.
- Integración de aplicaciones.
- Validación de transacciones.
- Transacciones ACID en MySQL.
- Seguridad y autenticación.
- POO, MVC y ORM.
- Registro y auditoría de pagos.

El módulo se incorporará a la arquitectura existente de EurekaBank, sin necesidad de desarrollar una aplicación independiente.
Nuevo módulo integrado al proyecto
Pagos QR + MVC + JPA + MySQL

### DESCRIPCIÓN DEL NUEVO MÓDULO: PAGOS QR EUREKABANK
#### ESCENARIO DE FUNCIONAMIENTO
Suponga que un cliente de EurekaBank acude a un establecimiento comercial denominado Supermercado TuMonster, donde desea comprar productos por un valor de USD 45,50. El establecimiento dispone de un código QR que identifica su comercio.

El cliente realiza el siguiente procedimiento:
1. Ingresa a la aplicación web EurekaBank.
2. Selecciona la opción «Pagar mediante QR».
3. Escanea el código QR del establecimiento con la cámara de su dispositivo, o introduce el código manualmente.
4. EurekaBank identifica al establecimiento.
5. La aplicación muestra el nombre del establecimiento y los datos del pago.
6. El cliente introduce el importe de USD 45,50.
7. Selecciona la cuenta bancaria desde la cual realizará el pago.
8. El sistema muestra una pantalla de confirmación.
9. El cliente confirma la operación.
10. EurekaBank verifica el saldo disponible.
11. Se debita el importe de la cuenta del cliente.
12. Se acredita el importe en la cuenta receptora del establecimiento.
13. Se registra la transacción en MySQL.
14. Se genera un comprobante electrónico de pago.
El resultado es que el cliente puede pagar a un establecimiento utilizando un código QR desde la aplicación EurekaBank.
#### EJEMPLO VISUAL DEL PROCESO
![Imagen 62](img/image20.png)
*Figura 14. Ejemplo visual del proceso.*
La vista real deberá utilizar los atributos recuperados del objeto Pago.
### OBJETIVOS DEL MÓDULO DE PAGOS QR
El objetivo principal de un módulo de pagos QR es habilitar transacciones financieras rápidas, seguras y sin contacto mediante el escaneo de un código bidimensional, eliminando la necesidad de efectivo o tarjetas físicas

#### OBJETIVO GENERAL
Implementar un módulo de pagos electrónicos mediante códigos QR que permita a los clientes de EurekaBank realizar pagos simulados a establecimientos comerciales, utilizando una cuenta bancaria previamente registrada.

#### OBJETIVOS ESPECÍFICOS
1. Registrar establecimientos comerciales.
2. Generar códigos QR únicos para identificar los establecimientos.
3. Permitir que los clientes escaneen códigos QR.
4. Identificar automáticamente al establecimiento.
5. Solicitar el importe que se desea pagar.
6. Validar la cuenta de origen y el saldo disponible.
7. Procesar el débito y el crédito mediante una transacción atómica.
8. Registrar el pago en la base de datos MySQL.
9. Generar un comprobante de pago.
10. Consultar el historial de pagos realizados.
### AMPLIAR LOS REQUERIMIENTOS FUNCIONALES DEL PROYECTO
Se añadirán los siguientes requerimientos a los diez que ya tenía EurekaBank.

*Tabla 19. Requerimientos funcionales adicionales.*

| Código | Nuevo requerimiento | Descripción |
| --- | --- | --- |
| RF11 | Registro de establecimientos | Registrar los comercios que recibirán pagos. |
| RF12 | Generación de QR | Generar un código QR único para cada establecimiento. |
| RF13 | Lectura de QR | Permitir escanear el código mediante la cámara del dispositivo. |
| RF14 | Identificación del comercio | Obtener los datos del establecimiento a partir del QR. |
| RF15 | Registro del importe | Permitir introducir el importe del pago. |
| RF16 | Selección de cuenta | Seleccionar la cuenta bancaria de origen. |
| RF17 | Validación del pago | Verificar saldo, estado de las cuentas y autorización. |
| RF18 | Procesamiento del pago | Debitar al cliente y acreditar al comercio. |
| RF19 | Comprobante | Generar un comprobante electrónico. |
| RF20 | Historial de pagos | Consultar los pagos efectuados. |
| RF21 | Anulación de pago | Gestionar una reversión autorizada y auditada, cuando corresponda. |

#### ACTORES ADICIONALES

*Tabla 20. Actores adicionales.*
| Actor | Responsabilidad |
| --- | --- |
| Cliente | Escanear QR, seleccionar cuenta y autorizar pagos. |
| Establecimiento | Recibir pagos y consultar sus transacciones. |
| Administrador | Registrar comercios y habilitar sus códigos QR. |
| Servicio QR | Generar y validar identificadores QR. |
| Servicio bancario | Procesar las operaciones de débito y crédito. |

#### CASOS DE USO ADICIONALES
![Imagen 63](img/image21.png)
*Figura 15. Casos de Uso adicionales.*
### AMPLIAR LA ARQUITECTURA MVC DE EUREKABANK
No se va a cambiar la arquitectura que ya desarrollamos. Vamos a incorporar nuevas clases, controladores, servicios y vistas.

#### ARQUITECTURA AMPLIADA
![Imagen 2146782917](img/image22.png)
*Figura 16. Arquitectura ampliada.*

### NUEVA ESTRUCTURA DE PAQUETES
Añadir a la estructura anterior:

```
com.eurekabank
│
├── controller
│   ├── PagoQRServlet.java
│   ├── QRServlet.java
│   ├── ConfirmarPagoServlet.java
│   └── HistorialPagosServlet.java
│
├── model
│   ├── Establecimiento.java
│   ├── CodigoQR.java
│   └── Pago.java
│
├── repository
│   ├── EstablecimientoRepository.java
│   ├── CodigoQRRepository.java
│   └── PagoRepository.java
│
├── service
│   ├── PagoService.java
│   └── QRService.java
│
└── integration
    └── QRGenerator.java
```
### RESPONSABILIDAD DE CADA COMPONENTEE
*Tabla 21. Responsabilidad de cada componente.*
| Componente | Responsabilidad |
| --- | --- |
| Establecimiento | Representar al comercio que recibe el pago. |
| CodigoQR | Representar el identificador QR del comercio. |
| Pago | Registrar la transacción realizada. |
| QRGenerator | Generar la imagen QR. |
| QRService | Crear y validar los códigos QR. |
| PagoService | Aplicar las reglas de negocio del pago. |
| PagoRepository | Consultar y almacenar pagos. |
| PagoQRServlet | Mostrar la pantalla de escaneo. |
| ConfirmarPagoServlet | Recibir la autorización del pago. |
| HistorialPagosServlet | Consultar las transacciones realizadas. |

### AMPLIAR EL DISEÑO DE LA BASE DE DATOS MYSQL
Esta es una de las modificaciones más importantes. La base de datos anterior ya tenía las tablas clientes, usuarios, cuentas y movimientos.

Ahora va a incorporar tres tablas nuevas:
1. establecimientos.
2. codigos_qr.
3. pagos.

#### RELACIÓN ENTRE LAS NUEVAS ENTIDADES
![Imagen 2146782918](img/image23.png)
*Figura 17. Relación entre tablas.*

#### CREAR LA TABLA ESTABLECIMIENTOS
Ejecutar en MySQL:

```sql
USE eurekabank_db;
CREATE TABLE establecimientos (
    id_establecimiento BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    ruc VARCHAR(20) NOT NULL UNIQUE,
    direccion VARCHAR(200),
    telefono VARCHAR(20),
    correo VARCHAR(120),
    id_cuenta_receptora BIGINT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVO',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_establecimiento_cuenta
    FOREIGN KEY (id_cuenta_receptora)
    REFERENCES cuentas(id_cuenta),
    CONSTRAINT uq_cuenta_comercio
    UNIQUE (id_cuenta_receptora)
);
```
La cuenta receptora debe ser una cuenta bancaria previamente creada para el comercio. Para este taller podemos representar al establecimiento como un titular comercial registrado en clientes, de modo que reutilice la tabla cuentas existente. En un diseño empresarial definitivo convendría generalizar el concepto de titular de cuenta para admitir clientes personales y establecimientos comerciales sin confundir sus identidades.

### CREAR LA TABLA CODIGOS_QR

```sql
CREATE TABLE codigos_qr (
    id_qr BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_establecimiento BIGINT NOT NULL,
    token CHAR(36) NOT NULL UNIQUE,
    estado VARCHAR(20) NOT NULL DEFAULT 'ACTIVO',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_expiracion DATETIME NULL,
    CONSTRAINT fk_qr_establecimiento
    FOREIGN KEY (id_establecimiento)
    REFERENCES establecimientos(id_establecimiento)
);
```
¿POR QUÉ UTILIZAR UN TOKEN UUID?
El QR no debe contener el número de cuenta, el saldo, la contraseña ni información bancaria confidencial.

Contendrá un identificador aleatorio que permitirá localizar el registro del establecimiento en MySQL.

Ejemplo:

```
EUREKABANK|PAY|a3f15d8e-9a21-4e72-8d51-3c7f6b2a91d0
```
Este identificador no autoriza por sí mismo un pago. El sistema deberá autenticar al cliente y solicitar su confirmación.

### CREAR LA TABLA PAGOS
Crear Tabla Pagos en MySQL en Amazon Web Service
*Ver el código de Código 20. Script tabla Pagos en AWS*
### ¿PARA QUÉ SIRVE CADA TABLA?
*Tabla 22. Utilidad de cada tabla.*
| Tabla | Información almacenada |
| --- | --- |
| establecimientos | Identificación y datos de los comercios. |
| codigos_qr | Identificadores QR asociados a cada comercio. |
| pagos | Información de cada operación de pago. |
| cuentas | Cuentas bancarias de clientes y comercios. |
| movimientos | Débitos y créditos asociados a las operaciones. |

### REGISTRAR UN ESTABLECIMIENTO DE PRUEBA
Primero se debe crear un titular comercial y su cuenta receptora.
Crear Tabla Pagos en MySQL en Amazon Web Service
*Ver el código de Código 21. Script Registrar Estableciiento de Prueba*

De esta forma, el supermercado dispone de una cuenta receptora en EurekaBank.
### INCORPORAR LAS DEPENDENCIAS PARA GENERAR CÓDIGOS QR
Se va a utilizar la biblioteca Java ZXing, que permite generar imágenes QR desde código Java.

En el archivo pom.xml del proyecto anterior, agregar:
*Ver el código de Código 22. Script que incorpora dependencias para generar códigos QR*

Después de guardar:
1. Clic derecho sobre el proyecto.
2. Seleccionar Maven.
3. Seleccionar Reload Project.
4. Ejecutar Clean and Build.
5. Verificar que se descarguen las dependencias.

La biblioteca ZXing permitirá generar códigos QR en formato PNG.
*Código 20. Script tabla pagos en AWS*

```sql
CREATE TABLE pagos (
    id_pago BIGINT AUTO_INCREMENT PRIMARY KEY,
    referencia VARCHAR(50) NOT NULL UNIQUE,
    id_cliente BIGINT NOT NULL,
    id_cuenta_origen BIGINT NOT NULL,
    id_establecimiento BIGINT NOT NULL,
    id_qr BIGINT NOT NULL,
    importe DECIMAL(15,2) NOT NULL,
    moneda CHAR(3) NOT NULL DEFAULT 'USD',
    estado VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE',
    clave_idempotencia VARCHAR(64) NOT NULL UNIQUE,
    fecha_pago TIMESTAMP NULL,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pago_cliente
    FOREIGN KEY (id_cliente)
    REFERENCES clientes(id_cliente),
    CONSTRAINT fk_pago_cuenta
    FOREIGN KEY (id_cuenta_origen)
    REFERENCES cuentas(id_cuenta),
    CONSTRAINT fk_pago_establecimiento
    FOREIGN KEY (id_establecimiento)
    REFERENCES establecimientos(id_establecimiento),
    CONSTRAINT fk_pago_qr
    FOREIGN KEY (id_qr)
    REFERENCES codigos_qr(id_qr),
    CONSTRAINT chk_pago_importe
    CHECK (importe > 0)
);
```

*Código 21. Registrar un establecimiento de prueba.*

```sql
INSERT INTO clientes
(identificacion, nombre, apellido, correo, telefono)
VALUES
('1799999999001', 'Supermercado', 'Los Andes',
 'pagos@losandes.example', '022345678');
INSERT INTO cuentas
(id_cliente, numero_cuenta, tipo, saldo, moneda, estado)
VALUES
(2, '99000012345', 'COMERCIAL', 0.00, 'USD', 'ACTIVA');
```
El identificador 2 supone que ese fue el identificador asignado al registro comercial; se debe verificar en la base de datos.
Registrar el establecimiento:

```sql
INSERT INTO establecimientos
(nombre, ruc, direccion, telefono,
 correo, id_cuenta_receptora)
VALUES
('Supermercado Los Andes',
 '1799999999001',
 'Av. Principal y Calle Central',
 '022345678',
 'pagos@losandes.example',
 2);
```

*Código 21. Script para incorporar dependencias para generar códigos QR.*
Se va a utilizar la biblioteca Java ZXing, que permite generar imágenes QR desde código Java.
En el archivo pom.xml del proyecto anterior, agregar:

```xml
<!-- Generación de códigos QR -->
<dependency>
    <groupId>com.google.zxing</groupId>
    <artifactId>core</artifactId>
    <version>3.5.3</version>
</dependency>
<dependency>
    <groupId>com.google.zxing</groupId>
    <artifactId>javase</artifactId>
    <version>3.5.3</version>
</dependency>
```

### IMPLEMENTAR LAS CLASES DEL MODELO (POO + ORM)
Ahora vamos a implementar las tres nuevas entidades JPA.

### Clase Establecimiento.java
Crear el paquete:

```
com.eurekabank.model
```

Crear la clase Establecimiento.java
*Ver el código de Código 22. Clase Establecimiento.java.*

### Clase CodigoQR.java
Crear la clase CodigoQR.java
*Ver el código de Código 23. Clase CodigoQR.java.*

### Clase Pago.java
Crear la clase Pago.java
*Ver el código de Código 24. Clase Pago.java.*

### Registrar las entidades en persistence.xml
Agregar las tres clases a la unidad de persistencia:

```xml
<class>com.eurekabank.model.Establecimiento</class>
<class>com.eurekabank.model.CodigoQR</class>
<class>com.eurekabank.model.Pago</class>
```
Con ello Hibernate podrá administrar también estas nuevas tablas.

*Código 22. Clase Establecimiento.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
@Entity
@Table(name = "establecimientos")
public class Establecimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_establecimiento")
    private Long idEstablecimiento;
    private String nombre;
    private String ruc;
    private String direccion;
    private String telefono;
    private String correo;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta_receptora")
    private Cuenta cuentaReceptora;
    private String estado;
    public Establecimiento() {
  
  }
    public Long getIdEstablecimiento() {
        return idEstablecimiento;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getRuc() {
        return ruc;
    }
    public void setRuc(String ruc) {
        this.ruc = ruc;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
   
    public Cuenta getCuentaReceptora() {
        return cuentaReceptora;
    }
    public void setCuentaReceptora(Cuenta cuenta) {
        this.cuentaReceptora = cuenta;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
```

*Código 23. Clase CodigoQR.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "codigos_qr")
public class CodigoQR {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_qr")
    private Long idQR;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_establecimiento")
    private Establecimiento establecimiento;
    @Column(nullable = false, unique = true, length = 36)
    private String token;
    private String estado;
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    @Column(name = "fecha_expiracion")
    private LocalDateTime fechaExpiracion;
    public CodigoQR() {
    }
    
    @PrePersist
    public void inicializarFecha() {
        fechaCreacion = LocalDateTime.now();
    }
    public Long getIdQR() {
        return idQR;
    }
    public Establecimiento getEstablecimiento() {
        return establecimiento;
    }
    public void setEstablecimiento(
        Establecimiento establecimiento
    ) {
        this.establecimiento = establecimiento;
    }
    public String getToken() {
        return token;
    }
    public void setToken(String token) {
        this.token = token;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }
    public void setFechaExpiracion(
        LocalDateTime fechaExpiracion
    ) {
        this.fechaExpiracion = fechaExpiracion;
    }
}
```

*Código 24. Clase Pago.java.*

```java
package com.eurekabank.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name = "pagos")
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Long idPago;
    @Column(nullable = false, unique = true)
    private String referencia;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta_origen")
    private Cuenta cuentaOrigen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_establecimiento")
    private Establecimiento establecimiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_qr")
    private CodigoQR codigoQR;
    @Column(precision = 15, scale = 2)
    private BigDecimal importe;
    private String moneda;
    private String estado;
    @Column(name = "clave_idempotencia")
    private String claveIdempotencia;
    @Column(name = "fecha_pago")
    private LocalDateTime fechaPago;
    public Pago() {
    }
    public Long getIdPago() {
        return idPago;
    }
    public String getReferencia() {
        return referencia;
    }
    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public Cuenta getCuentaOrigen() {
        return cuentaOrigen;
    }
    public void setCuentaOrigen(Cuenta cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }
    public Establecimiento getEstablecimiento() {
        return establecimiento;
    }
    public void setEstablecimiento(
        Establecimiento establecimiento
    ) {
        this.establecimiento = establecimiento;
    }
    public CodigoQR getCodigoQR() {
        return codigoQR;
    }
    public void setCodigoQR(CodigoQR codigoQR) {
        this.codigoQR = codigoQR;
    }
    public BigDecimal getImporte() {
        return importe;
    }
    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }
    public String getMoneda() {
        return moneda;
    }
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getClaveIdempotencia() {
        return claveIdempotencia;
    }
    public void setClaveIdempotencia(String clave) {
        this.claveIdempotencia = clave;
    }
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
}
```

### IMPLEMENTAR LA GENERACIÓN DE CÓDIGOS QR
Ahora se desarrollará el componente que genera los códigos QR de los establecimientos.

#### ¿CÓMO FUNCIONARÁ?
Cuando el administrador registre un establecimiento, EurekaBank generará un token único.
Por ejemplo:

```
EUREKABANK|PAY|a3f15d8e-9a21-4e72-8d51-3c7f6b2a91d0
```
Este contenido se convertirá en una imagen QR. El establecimiento podrá imprimir esa imagen y colocarla en su local comercial.

### Crear Clase QRGenerator.java
Crear el paquete:

```
com.eurekabank.integration
```

Crear la clase QRGenerator.java
*Ver el código de Código 26. Clase QRGenerator.java.*
### Crear QRService.java
Este servicio genera el identificador, lo almacena en MySQL y prepara el contenido del QR.
Crear la clase QRService.java
*Ver el código de Código 27. Clase QRService.java.*
#### EJEMPLO DEL CÓDIGO QR GENERADO
![Imagen 2146782945](img/image24.png)
*Figura 18. Ejemplo del código QR generado.*
La imagen mostrada es ilustrativa; el código funcional debe generarse utilizando el token registrado en MySQL.
### Crear QRServlet.java
Este servlet devolverá la imagen QR al navegador.
*Ver el código de Código 28. Clase QRServlet.java.*
*Código 26. Clase QRGenerator.java.*

```java
package com.eurekabank.integration;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
public class QRGenerator {
    public byte[] generarQR(String contenido) {
        try {
            Map<EncodeHintType, Object> hints =
                new HashMap<>();
            hints.put(
                EncodeHintType.MARGIN,
                2
            );
            BitMatrix matrix =
                new MultiFormatWriter().encode(
                    contenido,
                    BarcodeFormat.QR_CODE,
                    300,
                    300,
                    hints
                );
            ByteArrayOutputStream output =
                new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(
                matrix,
                "PNG",
                output
            );
            return output.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException(
                "Error al generar el código QR", e
            );
        }
    }
}
```

*Código 27. Clase QRService.java.*

```java
package com.eurekabank.service;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.CodigoQR;
import com.eurekabank.model.Establecimiento;
import jakarta.persistence.EntityManager;
import java.util.UUID;
public class QRService {
    public Long generarCodigo(Long idEstablecimiento) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Establecimiento establecimiento =
                em.find(
                    Establecimiento.class,
                    idEstablecimiento
                );
            if (establecimiento == null ||
                !"ACTIVO".equals(
                    establecimiento.getEstado()
                )) {
                throw new IllegalArgumentException(
                    "Establecimiento no disponible"
                );
            }
            String token = UUID.randomUUID().toString();
            CodigoQR qr = new CodigoQR();
            qr.setEstablecimiento(establecimiento);
            qr.setToken(token);
            qr.setEstado("ACTIVO");
            em.persist(qr);
            em.getTransaction().commit();
            return qr.getIdQR();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                "No se pudo generar el código QR", e
            );
        } finally {
            em.close();
        }
    }
}
```

*Código 28. Clase QRServlet.java.*

```java
package com.eurekabank.controller;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.integration.QRGenerator;
import com.eurekabank.model.CodigoQR;
import jakarta.persistence.EntityManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
@WebServlet("/qr/imagen")
public class QRServlet extends HttpServlet {
    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            !"ADMIN".equals(session.getAttribute("rol"))) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN
            );
            return;
        }
        Long idQR;
        try {
            idQR = Long.valueOf(
                request.getParameter("id")
            );
        } catch (Exception e) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST
            );
            return;
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            CodigoQR qr = em.find(CodigoQR.class, idQR);
            if (qr == null ||
                !"ACTIVO".equals(qr.getEstado())) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND
                );
                return;
            }
            String contenido =
                "EUREKABANK|PAY|" + qr.getToken();
            byte[] imagen =
                new QRGenerator().generarQR(contenido);
            response.setContentType("image/png");
            response.setHeader(
                "Cache-Control", "no-store"
            );
            response.getOutputStream().write(imagen);
        } finally {
            em.close();
        }
    }
}
```

Para probarlo, una vez generado el código y registrado su identificador, el administrador podrá acceder a:

```
http://localhost:8080/EurekaBankMashup/qr/imagen?id=1
```
El resultado será una imagen PNG generada a partir de la información almacenada en MySQL.

### IMPLEMENTAR EL PROCESAMIENTO DE PAGOS QR
Esta es la parte central del nuevo módulo. Un pago QR no consiste solamente en leer un código y descontar dinero. Es necesario garantizar que la operación sea válida, que se realice una sola vez y que el débito y el crédito sean consistentes.

#### FLUJO DE PROCESAMIENTO
## Proceso de pago bancario
1. Leer el token del código QR.
2. Consultar el establecimiento en MySQL.
3. Verificar que el comercio y su QR estén activos.
4. Obtener el importe y la cuenta de origen.
5. Solicitar la confirmación del cliente.
6. Bloquear las cuentas de origen y destino para actualización.
7. Verificar el saldo y las monedas.
8. Debitar la cuenta del cliente.
9. Acreditar la cuenta del establecimiento.
10. Registrar el pago y los dos movimientos.
11. Confirmar la transacción.
12. Generar el comprobante.

#### REGLAS DE NEGOCIO DEL PAGO
Antes de procesar una operación, EurekaBank deberá verificar:

*Tabla 23. Reglas de negocio del pago.*
| Código | Regla de negocio |
| --- | --- |
| RN01 | El cliente debe estar autenticado. |
| RN02 | El establecimiento debe estar activo. |
| RN03 | El código QR debe existir. |
| RN04 | El código QR debe estar activo y no expirado. |
| RN05 | La cuenta de origen debe pertenecer al cliente. |
| RN06 | La cuenta de origen debe estar activa. |
| RN07 | La cuenta receptora debe estar activa. |
| RN08 | El importe debe ser mayor que cero. |
| RN09 | El importe no puede superar el saldo disponible. |
| RN10 | Las monedas de origen y destino deben coincidir. |
| RN11 | El pago no puede procesarse dos veces. |
| RN12 | El débito y el crédito deben confirmarse conjuntamente. |

#### CREAR PAGOSERVICE.JAVA
Este servicio ejecutará el pago utilizando una única transacción JPA. Es importante observar que el débito al cliente y el crédito al establecimiento se realizan en la misma transacción. Si alguna operación falla, se ejecuta un rollback.

Crear la clase PagoService.java
*Ver el código de Código 29. Clase PagoService.java.*

*Código 29. Clase QRServlet.java.*

```sql
package com.eurekabank.service;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
public class PagoService {
    public String procesarPago(
        Long idCliente,
        Long idCuentaOrigen,
        String tokenQR,
        BigDecimal importe,
        String claveIdempotencia
    ) {
        validarImporte(importe);
        if (tokenQR == null ||
            claveIdempotencia == null) {
            throw new IllegalArgumentException(
                "Datos del pago incompletos"
            );
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            // 1. Evitar procesar nuevamente una solicitud.
            Pago pagoExistente = em.createQuery(
                "SELECT p FROM Pago p " +
                "WHERE p.claveIdempotencia = :clave",
                Pago.class
            )
            .setParameter("clave", claveIdempotencia)
            .getResultStream()
            .findFirst()
            .orElse(null);
            if (pagoExistente != null) {
                throw new IllegalStateException(
                    "La solicitud ya fue procesada"
                );
            }
            // 2. Recuperar y validar el código QR.
            CodigoQR qr = em.createQuery(
                "SELECT q FROM CodigoQR q " +
                "JOIN FETCH q.establecimiento e " +
                "JOIN FETCH e.cuentaReceptora " +
                "WHERE q.token = :token",
                CodigoQR.class
            )
            .setParameter("token", tokenQR)
            .getSingleResult();
            if (!"ACTIVO".equals(qr.getEstado())) {
                throw new IllegalArgumentException(
                    "Código QR inactivo"
                );
            }
            if (qr.getFechaExpiracion() != null &&
                qr.getFechaExpiracion().isBefore(
                    LocalDateTime.now()
                )) {
                throw new IllegalArgumentException(
                    "Código QR expirado"
                );
            }
            Establecimiento comercio =
                qr.getEstablecimiento();
            if (!"ACTIVO".equals(comercio.getEstado())) {
                throw new IllegalArgumentException(
                    "Establecimiento inactivo"
                );
            }
            Long idCuentaDestino =
                comercio.getCuentaReceptora().getIdCuenta();
            // 3. Impedir el pago a la misma cuenta.
            if (idCuentaOrigen.equals(idCuentaDestino)) {
                throw new IllegalArgumentException(
                    "Las cuentas no pueden ser iguales"
                );
            }
            // 4. Bloquear ambas cuentas en orden
            // ascendente para reducir riesgo de deadlock.
            Long primero = Math.min(
                idCuentaOrigen, idCuentaDestino
            );
            Long segundo = Math.max(
                idCuentaOrigen, idCuentaDestino
            );
            Cuenta cuentaPrimera = em.find(
                Cuenta.class,
                primero,
                LockModeType.PESSIMISTIC_WRITE
            );
            Cuenta cuentaSegunda = em.find(
                Cuenta.class,
                segundo,
                LockModeType.PESSIMISTIC_WRITE
            );
            Cuenta origen =
                idCuentaOrigen.equals(primero)
                ? cuentaPrimera : cuentaSegunda;
            Cuenta destino =
                idCuentaDestino.equals(primero)
                ? cuentaPrimera : cuentaSegunda;
            // 5. Validar cuentas.
            if (origen == null || destino == null) {
                throw new IllegalArgumentException(
                    "No se encontraron las cuentas"
                );
            }
            if (!origen.getCliente()
                       .getIdCliente()
                       .equals(idCliente)) {
                throw new SecurityException(
                    "La cuenta no pertenece al cliente"
                );
            }
            if (!"ACTIVA".equals(origen.getEstado()) ||
                !"ACTIVA".equals(destino.getEstado())) {
                throw new IllegalArgumentException(
                    "Alguna cuenta está inactiva"
                );
            }
            // 6. Verificar monedas.
            if (!origen.getMoneda().equals(
                    destino.getMoneda())) {
                throw new IllegalArgumentException(
                    "Las monedas no coinciden"
                );
            }
            if (!"USD".equals(origen.getMoneda())) {
                throw new IllegalArgumentException(
                    "Moneda no habilitada para este pago"
                );
            }
            // 7. Verificar saldo.
            if (origen.getSaldo().compareTo(importe) < 0) {
                throw new IllegalArgumentException(
                    "Saldo insuficiente"
                );
            }
            // 8. Calcular saldos.
            BigDecimal saldoOrigen =
                origen.getSaldo().subtract(importe);
            BigDecimal saldoDestino =
                destino.getSaldo().add(importe);
            origen.setSaldo(saldoOrigen);
            destino.setSaldo(saldoDestino);
            // 9. Crear referencia única.
            String referencia =
                "EB-" + UUID.randomUUID();
            // 10. Registrar pago.
            Pago pago = new Pago();
            pago.setReferencia(referencia);
            pago.setCliente(
                em.getReference(Cliente.class, idCliente)
            );
            pago.setCuentaOrigen(origen);
            pago.setEstablecimiento(comercio);
            pago.setCodigoQR(qr);
            pago.setImporte(importe);
            pago.setMoneda(origen.getMoneda());
            pago.setEstado("CONFIRMADO");
            pago.setClaveIdempotencia(
                claveIdempotencia
            );
            pago.setFechaPago(LocalDateTime.now());
            em.persist(pago);
            // 11. Registrar débito.
            Movimiento debito = new Movimiento();
            debito.setCuenta(origen);
            debito.setTipo("PAGO_QR_SALIDA");
            debito.setValor(importe);
            debito.setDescripcion(
                "Pago QR a " + comercio.getNombre()
            );
            debito.setSaldoResultante(saldoOrigen);
            em.persist(debito);
            // 12. Registrar crédito.
            Movimiento credito = new Movimiento();
            credito.setCuenta(destino);
            credito.setTipo("PAGO_QR_ENTRADA");
            credito.setValor(importe);
            credito.setDescripcion(
                "Pago recibido: " + referencia
            );
            credito.setSaldoResultante(saldoDestino);
            em.persist(credito);
            // 13. Confirmar todas las operaciones.
            em.getTransaction().commit();
            return referencia;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                "No se pudo procesar el pago QR", e
            );
        } finally {
            em.close();
        }
    }
    private void validarImporte(BigDecimal importe) {
        if (importe == null ||
            importe.compareTo(BigDecimal.ZERO) <= 0 ||
            importe.scale() > 2) {
            throw new IllegalArgumentException(
                "Importe inválido"
            );
        }
    }
}
```

#### ¿QUÉ OCURRE DURANTE EL PAGO?
Suponga los siguientes saldos:
![Imagen 2146782946](img/image25.png)
*Figura 19. Registros de saldos durante la transacción.*

El pago debe generar tres registros relacionados:

*Tabla 24. Registros relacionados con el pago.*

| Registro | Resultado |
| --- | --- |
| Pago | Operación confirmada por USD 45,50. |
| Movimiento de origen | Débito de USD 45,50. |
| Movimiento de destino | Crédito de USD 45,50. |

Concepto fundamental: ACID.
- Atomicidad: o se realizan todas las operaciones o ninguna.
- Consistencia: los datos bancarios deben conservar su integridad.
- Aislamiento: se controlan las operaciones concurrentes.
- Durabilidad: una vez confirmado el pago, los cambios quedan almacenados.

Una consideración importante: la clave de idempotencia debe generarse en el servidor y vincularse a la solicitud concreta. Para una implementación productiva, las solicitudes concurrentes con la misma clave también deben resolverse mediante la restricción única de MySQL y una respuesta idempotente, no solamente mediante la consulta inicial.

### IMPLEMENTAR LA INTERFAZ PARA ESCANEAR CÓDIGOS QR
Ahora se construirá la pantalla que utilizará el cliente para escanear el código QR. Para la lectura utilizará la biblioteca JavaScript html5-qrcode, que permite acceder a la cámara del dispositivo y decodificar códigos QR desde el navegador.

### 10.1. Crear la página pago-qr.jsp
Ubicación:

```
    src/main/webapp/WEB-INF/views/pago-qr.jsp
```

Archivo:
pago-qr.jsp
*Ver el código de Código 26. Formulario pago-qr.jsp*

*Código 26. Archivo pago-qr.jsp.*

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Pagos QR - EurekaBank</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
    <script src="https://unpkg.com/html5-qrcode@2.3.8/html5-qrcode.min.js">
    </script>
</head>
<body>
<header>
    <h1>EurekaBank</h1>
    <p>Pagos mediante códigos QR</p>
</header>
<main class="card">
    <h2>Escanear código QR</h2>
    <p>
        Coloque el código QR del establecimiento
        frente a la cámara de su dispositivo.
    </p>
    <div id="reader" style="max-width:400px"></div>
    <p id="mensaje"></p>
    <hr>
    <h3>También puede introducir el código manualmente</h3>
    <form id="formManual">
        <input type="text"
               id="tokenManual"
               placeholder="Introduzca el token QR"
               required>
        <button type="submit">
            Buscar establecimiento
        </button>
    </form>
</main>
<script>
const baseUrl =
    "${pageContext.request.contextPath}";
function procesarQR(contenido) {
    const partes = contenido.split("|");
    if (
        partes.length !== 3 ||
        partes[0] !== "EUREKABANK" ||
        partes[1] !== "PAY"
    ) {
        document.getElementById("mensaje").innerText =
            "Código QR no válido";
        return;
    }
    const token = partes[2];
    window.location.href =
        baseUrl + "/pago/qr?token=" +
        encodeURIComponent(token);
}
const scanner = new Html5QrcodeScanner(
    "reader",
    {
        fps: 10,
        qrbox: {
            width: 250,
            height: 250
        }
    }
);
scanner.render(
    (decodedText) => {
        scanner.clear();
        procesarQR(decodedText);
    },
    () => {}
);
document.getElementById("formManual")
    .addEventListener("submit", function(e) {
        e.preventDefault();
        const token =
            document.getElementById("tokenManual").value;
        procesarQR("EUREKABANK|PAY|" + token);
    });
</script>
</body>
</html>
```

### ¿CÓMO FUNCIONA?
1. El navegador solicita permiso para utilizar la cámara.
2. La biblioteca html5-qrcode accede al dispositivo.
3. El escáner detecta el código QR.
4. Obtiene el contenido codificado.
5. Verifica que corresponda al formato de EurekaBank.
6. Extrae el token.
7. Redirige al controlador para identificar al establecimiento.

Importante: para utilizar la cámara desde un navegador se requiere HTTPS, excepto en entornos considerados seguros como localhost. Además, el usuario debe autorizar el acceso a la cámara.

### IDENTIFICAR EL ESTABLECIMIENTO COMERCIAL
Una vez escaneado el código, EurekaBank debe consultar MySQL para recuperar la información del establecimiento.
#### CREAR CLASE PagoQRServlet.java
Este controlador recibirá el token y consultará el establecimiento.

Crear el paquete:

```
com.eurekabank.controller
```

Crear la clase QRGenerator.java

```
Ver el código de Código 27. Clase PagoQRServlet.java.
```
### ¿QUÉ REALIZA ESTE CONTROLADOR?
El controlador:
- Comprueba que el cliente esté autenticado.
- Valida el formato del token.
- Busca el código QR en MySQL.
- Verifica que el QR esté activo y vigente.
- Obtiene los datos del establecimiento.
- Recupera las cuentas activas del cliente.
- Envía la información a la vista de confirmación.
Una consideración importante: la identificación del comercio no significa que el pago esté autorizado. El cliente todavía debe revisar los datos y confirmar la operación.
### IMPLEMENTAR LA CONFIRMACIÓN DEL PAGO
Esta etapa es muy importante desde el punto de vista de seguridad. No debemos ejecutar un pago inmediatamente después de leer un código QR. El cliente debe conocer quién recibirá el dinero y cuánto pagará.

### 12.1. Crear confirmar-pago.jsp
Crear la vista confirmar-pago.jsp

```
Ver el código de Código 28. Vista confirmar-pago.jsp.
```
*Código 27. Código Clase  Pago-QRServlet.java.*

```sql
package com.eurekabank.controller;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.*;
import jakarta.persistence.EntityManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@WebServlet("/pago/qr")
public class PagoQRServlet extends HttpServlet {
    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        String token = request.getParameter("token");
        if (token == null ||
            !token.matches(
                "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-" +
                "[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-" +
                "[0-9a-fA-F]{12}"
            )) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST
            );
            return;
        }
        EntityManager em = JpaUtil.getEntityManager();
        try {
            CodigoQR qr = em.createQuery(
                "SELECT q FROM CodigoQR q " +
                "JOIN FETCH q.establecimiento e " +
                "WHERE q.token = :token",
                CodigoQR.class
            )
            .setParameter("token", token)
            .getResultStream()
            .findFirst()
            .orElse(null);
            if (qr == null ||
                !"ACTIVO".equals(qr.getEstado()) ||
                !"ACTIVO".equals(
                    qr.getEstablecimiento().getEstado()
                ) ||
                (qr.getFechaExpiracion() != null &&
                 qr.getFechaExpiracion().isBefore(
                     LocalDateTime.now()
                 ))) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Código QR no disponible"
                );
                return;
            }
            Long clienteId = (Long)
                session.getAttribute("clienteId");
            List<Cuenta> cuentas = em.createQuery(
                "SELECT c FROM Cuenta c " +
                "WHERE c.cliente.idCliente = :id " +
                "AND c.estado = 'ACTIVA'",
                Cuenta.class
            )
            .setParameter("id", clienteId)
            .getResultList();
            request.setAttribute(
                "establecimiento",
                qr.getEstablecimiento()
            );
            request.setAttribute("token", token);
            request.setAttribute("cuentas", cuentas);
            // Clave generada por el servidor para
            // identificar esta solicitud de pago.
            request.setAttribute(
                "claveIdempotencia",
                UUID.randomUUID().toString()
            );
            request.getRequestDispatcher(
                "/WEB-INF/views/confirmar-pago.jsp"
            ).forward(request, response);
        } finally {
            em.close();
        }
    }
}
```

```xml
Código 28. Vista confirmar-pago.jsp.
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.eurekabank.model.Establecimiento" %>
<%@ page import="com.eurekabank.model.Cuenta" %>
<%@ page import="java.util.List" %>
<%
    Establecimiento comercio =
        (Establecimiento) request.getAttribute(
            "establecimiento"
        );
    List<Cuenta> cuentas =
        (List<Cuenta>) request.getAttribute("cuentas");
    String token =
        (String) request.getAttribute("token");
    String clave =
        (String) request.getAttribute("claveIdempotencia");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Confirmar pago QR</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<header>
    <h1>EurekaBank</h1>
    <p>Confirmación de pago</p>
</header>
<main class="card">
    <h2>Establecimiento receptor</h2>
    <h3><%= comercio.getNombre() %></h3>
    <p>
        RUC:
        <%= comercio.getRuc() %>
    </p>
    <p>
        Dirección:
        <%= comercio.getDireccion() %>
    </p>
    <hr>
    <h2>Datos de la operación</h2>
    <form method="POST"
          action="${pageContext.request.contextPath}/pago/confirmar">
        <input type="hidden"
               name="token"
               value="<%= token %>">
        <input type="hidden"
               name="claveIdempotencia"
               value="<%= clave %>">
        <label>Cuenta de origen:</label>
        <select name="idCuenta" required>
            <% for (Cuenta cuenta : cuentas) { %>
                <option value="<%= cuenta.getIdCuenta() %>">
                    <%= cuenta.getNumeroCuenta() %>
                    -
                    <%= cuenta.getMoneda() %>
                    -
                    <%= cuenta.getSaldo() %>
                </option>
            <% } %>
        </select>
        <label>Importe del pago:</label>
        <input type="number"
               name="importe"
               min="0.01"
               max="9999999999999.99"
               step="0.01"
               required>
        <p>
            Revise el establecimiento y el importe
            antes de confirmar.
        </p>
        <button type="submit">
            Confirmar pago
        </button>
    </form>
</main>
</body>
</html>
```

#### ¿QUÉ SUCEDE EN ESTA PANTALLA?
El cliente puede observar:
- El nombre del establecimiento.
- El RUC del comercio.
- La dirección.
- La cuenta bancaria de origen.
- El importe que desea pagar.
La aplicación debe presentar claramente la moneda y el importe antes de solicitar la autorización.

### IMPLEMENTAR EL CONTROLADOR DE CONFIRMACIÓN
Crear la clase ConfirmarPagoServlet.java

```
Ver el código de Código 29. Clase ConfirmarPagoServlet.java.
```

Este servlet recibe los datos de la operación y llama a PagoService.
Nota de seguridad para completar esta implementación: debe añadirse un token CSRF asociado a la sesión, validarse en el POST y almacenarse la clave de idempotencia en el servidor, vinculada al cliente y a la solicitud. No basta con aceptar una clave enviada por el navegador. También se debe evitar revelar detalles internos de las excepciones.
### IMPLEMENTAR EL COMPROBANTE ELECTRÓNICO
Después de procesar correctamente el pago, el sistema debe generar un comprobante.

### INFORMACIÓN DEL COMPROBANTE
*Tabla 25. Información del comprobante electrónico generado.*

| Campo | Ejemplo |
| --- | --- |
| Institución | EurekaBank |
| Referencia | EB-7f32... |
| Cliente | Juan Pérez |
| Establecimiento | Supermercado Los Andes |
| Importe | USD 45,50 |
| Tipo de operación | Pago QR |
| Cuenta de origen | 22000012345 |
| Estado | CONFIRMADO |
| Fecha | Fecha y hora de la transacción |

*Código 29. Código Clase  ConfirmarPagoServlet.java.*

```java
package com.eurekabank.controller;
import com.eurekabank.service.PagoService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
@WebServlet("/pago/confirmar")
public class ConfirmarPagoServlet extends HttpServlet {
    private final PagoService servicio =
        new PagoService();
    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        try {
            Long idCliente = (Long)
                session.getAttribute("clienteId");
            Long idCuenta = Long.valueOf(
                request.getParameter("idCuenta")
            );
            String token =
                request.getParameter("token");
            BigDecimal importe = new BigDecimal(
                request.getParameter("importe")
            );
            String clave =
                request.getParameter("claveIdempotencia");
            // La clave debe validarse y vincularse
            // a la sesión y al formulario autorizado.
            if (clave == null ||
                !clave.matches(
                    "[0-9a-fA-F-]{36}"
                )) {
                response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST
                );
                return;
            }
            String referencia = servicio.procesarPago(
                idCliente,
                idCuenta,
                token,
                importe,
                clave
            );
            response.sendRedirect(
                request.getContextPath() +
                "/pago/comprobante?referencia=" +
                java.net.URLEncoder.encode(
                    referencia,
                    java.nio.charset.StandardCharsets.UTF_8
                )
            );
        } catch (IllegalArgumentException e) {
            response.sendRedirect(
                request.getContextPath() +
                "/pago/error?tipo=datos"
            );
        } catch (SecurityException e) {
            response.sendError(
                HttpServletResponse.SC_FORBIDDEN
            );
        } catch (Exception e) {
            response.sendRedirect(
                request.getContextPath() +
                "/pago/error?tipo=procesamiento"
            );
        }
    }
}
```

### CREAR ComprobanteServlet.java
El comprobante debe obtenerse consultando el registro persistido de la transacción, nunca utilizando directamente los datos que envía el navegador.
Una consulta JPA de referencia sería:

```sql
Pago pago = em.createQuery(
    "SELECT p FROM Pago p " +
    "JOIN FETCH p.cliente " +
    "JOIN FETCH p.establecimiento " +
    "JOIN FETCH p.cuentaOrigen " +
    "WHERE p.referencia = :referencia " +
    "AND p.cliente.idCliente = :cliente",
    Pago.class
)
.setParameter("referencia", referencia)
.setParameter("cliente", clienteId)
.getSingleResult();
```

El controlador debe verificar que el pago esté confirmado y que pertenezca al cliente autenticado.

### DISEÑO DE LA VISTA COMPROBANTE.JSP
La vista real deberá utilizar los atributos recuperados del objeto Pago.
![Imagen 29](img/image26.png)
*Figura 20. Vista comprobante.jsp.*
### IMPLEMENTAR EL HISTORIAL DE PAGOS QR
El cliente debe disponer de una opción para consultar todos los pagos realizados mediante códigos QR.

### CREAR PagoRepository.java
Crear el paquete:

```
com.eurekabank.repository
```
Crear la clase PagoRepository.java

```
Ver el código de Código 30. Clase PagoRepository.java.
```
*Código 30. Código Clase  PagoRepository.java.*

```sql
package com.eurekabank.repository;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Pago;
import jakarta.persistence.EntityManager;
import java.util.List;
public class PagoRepository {
    public List<Pago> listarPorCliente(Long idCliente) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT p FROM Pago p " +
                "JOIN FETCH p.establecimiento " +
                "WHERE p.cliente.idCliente = :id " +
                "ORDER BY p.fechaPago DESC",
                Pago.class
            )
            .setParameter("id", idCliente)
            .getResultList();
        } finally {
            em.close();
        }
    }
}
```

### Crear clase HistorialPagosServlet.java
Crear o usar el paquete:

```
com.eurekabank.controller
```
Crear la clase HistorialPagosServlet.java

```
Ver el código de Código 30. Clase PagoRepository.java.
```

### Crear vista historial-pagos.jsp
Crear la clase HistorialPagosServlet.java

```
Ver el código de Código 31. Vista historial de pagos.jsp
```
### INTEGRAR LOS PAGOS QR EN EL DASHBOARD DE EUREKABANK
Ahora debe incorporar el nuevo módulo a la pantalla principal de la aplicación que desarrolló anteriormente.

En dashboard.jsp, añadir las siguientes opciones de navegación:

```xml
<nav>
    <a href="${pageContext.request.contextPath}/cuentas">
        Mis cuentas
    </a>
    <a href="${pageContext.request.contextPath}/conversion">
        Conversión monetaria
    </a>
    <a href="${pageContext.request.contextPath}/pago-qr">
        Pagar mediante QR
    </a>
    <a href="${pageContext.request.contextPath}/pagos/historial">
        Historial de pagos
    </a>
    <a href="${pageContext.request.contextPath}/logout">
        Cerrar sesión
    </a>
</nav>
```
Para que el enlace de pago funcione, crear un servlet que presente la pantalla del escáner:

```java
@WebServlet("/pago-qr")
public class MostrarPagoQRServlet extends HttpServlet {
    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        request.getRequestDispatcher(
            "/WEB-INF/views/pago-qr.jsp"
        ).forward(request, response);
    }
}
```

*Código 31. Código Clase  HistorialPagosServlet.java.*

```sql
package com.eurekabank.controller;
import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Pago;
import jakarta.persistence.EntityManager;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
@WebServlet("/pagos/historial")
public class HistorialPagosServlet extends HttpServlet {
    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null ||
            session.getAttribute("clienteId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login"
            );
            return;
        }
        Long idCliente = (Long)
            session.getAttribute("clienteId");
        EntityManager em = JpaUtil.getEntityManager();
        try {
            List<Pago> pagos = em.createQuery(
                "SELECT p FROM Pago p " +
                "JOIN FETCH p.establecimiento " +
                "WHERE p.cliente.idCliente = :id " +
                "ORDER BY p.fechaPago DESC",
                Pago.class
            )
            .setParameter("id", idCliente)
            .getResultList();
            request.setAttribute("pagos", pagos);
            request.getRequestDispatcher(
                "/WEB-INF/views/historial-pagos.jsp"
            ).forward(request, response);
        } finally {
            em.close();
        }
    }
}
```

```
Código 32. Vista historial-pagos.jsp.
```

```xml
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.eurekabank.model.Pago" %>
<%
    List<Pago> pagos =
        (List<Pago>) request.getAttribute("pagos");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Historial de pagos</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<h1>Historial de pagos QR</h1>
<table>
    <thead>
        <tr>
            <th>Referencia</th>
            <th>Establecimiento</th>
            <th>Importe</th>
            <th>Moneda</th>
            <th>Fecha</th>
            <th>Estado</th>
        </tr>
    </thead>
    <tbody>
    <% for (Pago p : pagos) { %>
        <tr>
            <td><%= p.getReferencia() %></td>
            <td>
                <%= p.getEstablecimiento().getNombre() %>
            </td>
            <td><%= p.getImporte() %></td>
            <td><%= p.getMoneda() %></td>
            <td><%= p.getFechaPago() %></td>
            <td><%= p.getEstado() %></td>
        </tr>
    <% } %>
    </tbody>
</table>
</body>
</html>
```

### NUEVO DASHBOARD FUNCIONAL

![Imagen 24](img/image27.png)
*Figura 21. Nuevo Dashboard funcional.*

### VERIFICAR LAS CORRESPONDENCIAS ORM DE LAS NUEVAS ENTIDADES
Antes de ejecutar, hay que revisar algunos nombres de columnas para garantizar que Hibernate coincida exactamente con el esquema MySQL.

En Pago.java, utilizar:

```java
@Column(
    name = "clave_idempotencia",
    nullable = false,
    unique = true
)
private String claveIdempotencia;
@Column(name = "fecha_pago")
private LocalDateTime fechaPago;
```

En CodigoQR.java:

```java
@Column(name = "fecha_creacion")
private LocalDateTime fechaCreacion;
@Column(name = "fecha_expiracion")
private LocalDateTime fechaExpiracion;
```

También hay que asegurarse de que la relación con la cuenta receptora de Establecimiento.java utilice:

```java
@OneToOne(fetch = FetchType.LAZY)
@JoinColumn(
    name = "id_cuenta_receptora",
    nullable = false,
    unique = true
)
private Cuenta cuentaReceptora;
```

#### ACTUALIZAR PERSISTENCE.XML
La unidad de persistencia debe incluir todas las entidades:

```xml
<class>com.eurekabank.model.Cliente</class>
<class>com.eurekabank.model.Usuario</class>
<class>com.eurekabank.model.Cuenta</class>
<class>com.eurekabank.model.Movimiento</class>
<class>com.eurekabank.model.Establecimiento</class>
<class>com.eurekabank.model.CodigoQR</class>
<class>com.eurekabank.model.Pago</class>
```

#### CORRECCIÓN DEL MANEJO DE EXCEPCIONES DE PAGOSERVICE
En el código de procesamiento anterior, conviene distinguir las excepciones de negocio de los errores de infraestructura.

Utilizar esta estructura:

```
} catch (RuntimeException e) {
    if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
    }
    throw e;
} catch (Exception e) {
    if (em.getTransaction().isActive()) {
        em.getTransaction().rollback();
    }
    throw new RuntimeException(
        "Error interno al procesar el pago", e
    );
} finally {
    em.close();
}
```
Así, las excepciones de autorización y validación no quedan ocultas dentro de una excepción genérica.

También debe contemplarse que la consulta de un QR inexistente puede producir NoResultException, que deberá convertirse en un error de negocio controlado.
### PRUEBAS FUNCIONALES DEL NUEVO MÓDULO QR
Es necesario incorporar pruebas específicas para verificar el correcto funcionamiento de las transacciones.

#### MATRIZ DE PRUEBAS
Una matriz de pruebas para un mashup web (aplicación híbrida que integra datos y servicios de múltiples fuentes) debe validar tanto la integración de las APIs externas como la correcta visualización en la interfaz de usuario.

*Tabla 26. Matriz de pruebas Mashup EurekaBank.*
| Código | Escenario | Resultado esperado |
| --- | --- | --- |
| QR01 | Escanear QR válido | Identifica el comercio. |
| QR02 | Escanear QR inexistente | Rechaza el código. |
| QR03 | Escanear QR inactivo | Rechaza la operación. |
| QR04 | Escanear QR expirado | Rechaza la operación. |
| QR05 | Introducir importe válido | Permite continuar. |
| QR06 | Introducir importe negativo | Rechaza el pago. |
| QR07 | Seleccionar cuenta propia | Permite validar la operación. |
| QR08 | Seleccionar cuenta ajena | Rechaza la operación. |
| QR09 | Saldo suficiente | Procesa el pago. |
| QR10 | Saldo insuficiente | Rechaza el pago. |
| QR11 | Comercio inactivo | Rechaza el pago. |
| QR12 | Monedas diferentes | Rechaza el pago. |
| QR13 | Repetir solicitud | Evita duplicar el pago. |
| QR14 | Error durante el crédito | Revierte también el débito. |
| QR15 | Consultar historial | Muestra los pagos realizados. |
| QR16 | Consultar comprobante ajeno | Deniega el acceso. |

#### PRUEBA INTEGRAL DEL PAGO
Una prueba integral del pago (End-to-End Payment Testing) para un mashup entre un establecimiento y un banco es el conjunto de validaciones diseñadas para verificar que una transacción financiera fluya correctamente, de principio a fin, a través de todas las capas tecnológicas y de negocio que conectan ambas entidades.

Dado que un mashup integra datos y servicios de distintas fuentes (el sistema de punto de venta o e-commerce del comercio, la pasarela o API de integración y el core bancario), la prueba no se limita a confirmar si el botón de pago funciona, sino que audita la integridad completa del ciclo de vida del dinero y los datos, utilice los siguientes datos:

*Tabla 27. Prueba integral del pago Mashup EurekaBank.*
| Elemento | Valor |
| --- | --- |
| Cliente | Juan Pérez |
| Cuenta del cliente | 22000012345 |
| Saldo inicial del cliente | USD 500,00 |
| Establecimiento | Supermercado Los Andes |
| Cuenta del establecimiento | 99000012345 |
| Saldo inicial del establecimiento | USD 1.000,00 |
| Importe del pago | USD 45,50 |

#### Resultado esperado:
El resultado esperado de un mashup que relaciona un establecimiento con un banco es una aplicación web o móvil integrada que muestra, en una misma interfaz (como un mapa interactivo o una lista geolocalizada), los comercios cercanos junto con las sucursales, cajeros automáticos y beneficios financieros (descuentos, promociones o meses sin intereses) asociados a ese banco.

*Tabla 28. Resultado esperado Mashup EurekaBank.*

| Elemento | Antes | Después |
| --- | --- | --- |
| Saldo cliente | 500,00 | 454,50 |
| Saldo comercio | 1.000,00 | 1.045,50 |
| Registros de pago | 0 | 1 |
| Movimientos de débito | 0 | 1 |
| Movimientos de crédito | 0 | 1 |

#### COMPROBAR LA CONSISTENCIA DE LOS DATOS
Ejecutar las siguientes consultas en MySQL:
Consultar los pagos:

```sql
SELECT
    id_pago,
    referencia,
    importe,
    moneda,
    estado,
    fecha_pago
FROM pagos;
```

Consultar los movimientos:

```sql
SELECT
    id_movimiento,
    id_cuenta,
    tipo,
    valor,
    saldo_resultante,
    fecha
FROM movimientos
WHERE tipo IN (
    'PAGO_QR_SALIDA',
    'PAGO_QR_ENTRADA'
);
```

Comprobar los saldos de las cuentas:

```sql
SELECT
    id_cuenta,
    numero_cuenta,
    saldo,
    moneda
FROM cuentas
WHERE numero_cuenta IN (
    '22000012345',
    '99000012345'
);
```
La verificación debe confirmar que existe un débito y un crédito por el mismo importe y que los saldos resultantes son correctos.
### PRUEBAS DE SEGURIDAD DEL MÓDULO DE PAGOS QR
Para asegurar un módulo de pagos QR en una arquitectura tipo mashup (donde una aplicación cliente o intermedia orquesta la comunicación entre el sistema del establecimiento comercial y las APIs del banco), las pruebas de seguridad deben enfocarse en la integridad de los datos, la autenticación entre partes y la prevención de manipulación en tránsito. Por tratarse de una aplicación financiera, debemos incluir pruebas adicionales.

*Tabla 29. Pruebas de seguridad del módulo de pagos QR del Mashup EurekaBank.*

| Riesgo | Medida de protección |
| --- | --- |
| Falsificación de códigos QR | Validar el token contra MySQL. |
| Modificación del importe | Validar el importe en el servidor. |
| Acceso a cuentas ajenas | Verificar la propiedad de la cuenta autenticada. |
| Doble pago | Implementar idempotencia y restricciones únicas. |
| Robo de sesión | Utilizar cookies HttpOnly, Secure y SameSite. |
| CSRF | Incorporar tokens CSRF en los formularios. |
| Manipulación de transacciones | Registrar auditoría y aplicar transacciones ACID. |
| QR sustituido | Mostrar el nombre del comercio antes de confirmar. |
| Exposición de información | No incluir cuentas ni datos personales en el QR. |

Una recomendación importante: para el proyecto académico utilizaremos un QR estático que identifica al establecimiento y permite que el cliente introduzca el importe. En una solución financiera de mayor nivel se recomienda utilizar QR dinámicos, con importe, referencia, vencimiento y firma digital, para reducir los riesgos de sustitución y manipulación.

### ORDEN RECOMENDADO PARA IMPLEMENTAR EL PROYECTO COMPLETO EN NETBEANS
Para facilitar el trabajo de los estudiantes, recomiendo desarrollar el proyecto en el siguiente orden:

#### PLAN DE IMPLEMENTACIÓN DE EUREKABANK
1. Primera etapa: infraestructura
  - Instalar JDK 21.
  - Configurar Apache NetBeans.
  - Configurar Maven.
  - Configurar Payara Server.
  - Crear MySQL en AWS RDS.
2. Segunda etapa: arquitectura y persistencia
  - Crear el proyecto Maven.
  - Configurar MVC.
  - Crear las entidades JPA.
  - Configurar Hibernate.
  - Implementar Repository y Service.
3. Tercera etapa: servicios bancarios
  - Implementar autenticación.
  - Consultar cuentas.
  - Consultar saldos.
  - Registrar depósitos.
  - Registrar retiros.
  - Consultar movimientos.

4. Cuarta etapa: Mashup Web
  - Consumir Frankfurter API.
  - Procesar respuestas JSON.
  - Implementar conversión monetaria.
  - Integrar información bancaria y financiera externa.
5. Quinta etapa: pagos QR
  - Registrar establecimientos.
  - Crear códigos QR.
  - Escanear códigos QR.
  - Identificar comercios.
  - Implementar confirmación de pagos.
  - Debitar y acreditar cuentas.
  - Generar comprobantes.
6. Sexta etapa: pruebas y despliegue
  - Ejecutar pruebas unitarias.
  - Ejecutar pruebas de integración.
  - Verificar transacciones ACID.
  - Ejecutar pruebas de seguridad.
  - Desplegar en Payara Server.

### ARQUITECTURA FINAL DEL PROYECTO EUREKABANK MASHUP
La incorporación de pagos QR amplía considerablemente el proyecto original.
![Imagen 23](img/image28.png)
*Figura 22. Arquitectura final del mashup EurekaBank.*
### Resultado: módulos que tendrá la aplicación
*Tabla 30. Módulos una vez implementado pagos QR del Mashup EurekaBank.*

| N.º | Módulo | Tecnología principal |
| --- | --- | --- |
| 1 | Autenticación | Jakarta Servlet + BCrypt |
| 2 | Gestión de clientes | Java + JPA |
| 3 | Gestión de cuentas | Hibernate ORM |
| 4 | Consulta de saldos | Hibernate + MySQL |
| 5 | Depósitos y retiros | Java + transacciones |
| 6 | Consulta de movimientos | JPA |
| 7 | Conversión monetaria | API REST + JSON |
| 8 | Registro de establecimientos | JPA + MySQL |
| 9 | Generación de códigos QR | ZXing |
| 10 | Escaneo de códigos QR | JavaScript + cámara |
| 11 | Procesamiento de pagos QR | Java + ACID |
| 12 | Comprobantes de pago | JSP + JPA |
| 13 | Historial de pagos | Hibernate + MySQL |

### CONSIDERACIÓN SOBRE PAGOS REALES EN ECUADOR
Es importante distinguir entre el prototipo académico y un sistema de pagos bancarios real. La implementación propuesta permite simular un pago entre dos cuentas administradas por EurekaBank. No se conecta a redes interbancarias ni a sistemas de compensación de pagos.

Para permitir pagos reales a establecimientos comerciales en Ecuador habría que integrar un proveedor de servicios de pago o una institución financiera autorizada, conforme a sus protocolos, mecanismos de interoperabilidad y requisitos regulatorios.

Por tanto, el código QR desarrollado en este taller es un mecanismo de identificación del establecimiento y no un instrumento de autorización bancaria por sí mismo.

### NUEVA RÚBRICA DE EVALUACIÓN DEL PROYECTO
Al añadir pagos QR, recomiendo actualizar la evaluación anterior de 100 puntos:

*Tabla 31. Nueva rúbrica de evaluación del Mashup EurekaBank.*

| Criterio de evaluación | Puntos |
| --- | --- |
| Base de datos MySQL en la nube | 10 |
| Programación orientada a objetos | 10 |
| Arquitectura MVC | 10 |
| Implementación ORM con Hibernate/JPA | 10 |
| Servicios bancarios y reglas de negocio | 10 |
| Integración de servicios REST | 10 |
| Generación y lectura de códigos QR | 10 |
| Procesamiento transaccional de pagos | 15 |
| Seguridad y pruebas | 10 |
| Documentación y sustentación | 5 |
| TOTAL | 100 |

## PARTE PRÁCTICA TRES
Suponiendo que el banco tiene varias agencias y se tiene la información de cada agencia en MYSQL en la nube implementar un mashup que le permita ubicarse en un mapa y me nuestre diferentes rutas y escoja la mejor ruta para ir como cliente desde una ubicación actual hacia una agencia del Banco EurekaBank

## MASHUP WEB PARA LOCALIZAR AGENCIAS Y SELECCIONAR LA MEJOR RUTA HACIA EUREKABANK
Se va a ampliar el proyecto EurekaBank para incorporar un módulo de geolocalización que permita al cliente:
1. Obtener su ubicación actual mediante el GPS o los servicios de ubicación del navegador.
2. Visualizar en un mapa todas las agencias de EurekaBank registradas en MySQL en la nube.
3. Seleccionar una agencia bancaria.
4. Consultar diferentes rutas desde su ubicación actual hasta la agencia seleccionada.
5. Comparar las alternativas por distancia y tiempo estimado.
6. Seleccionar la mejor ruta y visualizarla en el mapa.
7. Consultar información de la agencia: dirección, teléfono, horario y servicios disponibles.

La aplicación será un Mashup Web, porque integra información propia de EurekaBank almacenada en MySQL con servicios externos de mapas, geolocalización y cálculo de rutas.

### TECNOLOGÍAS UTILIZADAS
Se mantendrás la arquitectura del proyecto académico EurekaBank que se venía desarrollando.

*Tabla 32. Tecnologías utilizadas al incorporar geolocalización al Mashup EurekaBank.*

| Componente | Tecnología | Función |
| --- | --- | --- |
| IDE | Apache NetBeans 21+ | Desarrollo |
| Lenguaje | Java 21 | Lógica de negocio |
| Plataforma web | Jakarta EE | Aplicación web |
| Servidor | Payara 6 Community | Despliegue |
| Gestión de dependencias | Maven | Dependencias |
| Base de datos | MySQL en la nube | Información de agencias |
| Persistencia | Hibernate / JPA | Acceso a MySQL |
| Arquitectura | MVC | Separación de responsabilidades |
| Mapa | Leaflet | Visualización del mapa |
| Cartografía | OpenStreetMap | Calles y lugares |
| Geolocalización | Geolocation API | Ubicación actual del cliente |
| Cálculo de rutas | OSRM | Rutas alternativas |
| Interfaz | HTML, CSS y JavaScript | Interacción con el mapa |

¿Por qué utilizar Leaflet, OpenStreetMap y OSRM?
- Leaflet permite incorporar mapas interactivos en una página web.
- OpenStreetMap proporciona información cartográfica.
- OSRM permite calcular rutas entre dos coordenadas geográficas.
- La API de geolocalización permite obtener la ubicación del cliente, siempre que este conceda permiso.
Para el prototipo académico se utilizará OSRM con su servidor público de demostración. Para producción, EurekaBank debería contratar o desplegar un servicio de rutas con capacidad, disponibilidad y condiciones de uso apropiadas.

### ARQUITECTURA GENERAL DEL MASHUP
El proceso comienza cuando el cliente ingresa al portal EurekaBank y selecciona la opción

![Imagen 2146782958](img/image29.png)

*Figura 23. Arquitectura general del mashup EurekaBank.*

Es importante distinguir dos responsabilidades:
- MySQL almacena las agencias y sus coordenadas.
- OSRM calcula las rutas utilizando la ubicación del cliente y las coordenadas de la agencia.
La aplicación combina ambas fuentes para presentar el resultado.

### DISEÑO DE LA BASE DE DATOS MYSQL
Primero se debe registrar todas las agencias de EurekaBank en MySQL, incluyendo sus coordenadas geográficas.
Una coordenada geográfica tiene dos componentes:
- Latitud: posición norte-sur.
- Longitud: posición este-oeste.
Por ejemplo, una ubicación puede representarse mediante:
Latitud: -0.180653 Longitud: -78.467834

#### CREAR LA TABLA AGENCIAS
Agregar la siguiente tabla al esquema de EurekaBank:
Crear Tabla Agencias en MySQL en Amazon Web Service
*Ver el código de Código 33. Script tabla Agencias en AWS*

```
Código 33. Script tabla Agencias para MySQL en AWS
```

CREATE TABLE agencias (
id_agencia BIGINT AUTO_INCREMENT PRIMARY KEY,
codigo VARCHAR(15) NOT NULL UNIQUE,
nombre VARCHAR(100) NOT NULL,
direccion VARCHAR(200) NOT NULL,
ciudad VARCHAR(80) NOT NULL,
provincia VARCHAR(80) NOT NULL,
telefono VARCHAR(20),
correo VARCHAR(120),

latitud DECIMAL(10,7) NOT NULL,
longitud DECIMAL(10,7) NOT NULL,

horario VARCHAR(150),
servicios VARCHAR(500),

estado ENUM('ACTIVA','INACTIVA')
NOT NULL DEFAULT 'ACTIVA',

fecha_registro TIMESTAMP
DEFAULT CURRENT_TIMESTAMP,

INDEX idx_agencia_estado (estado)
);

¿Por qué se necesita latitud y longitud?
No es suficiente almacenar únicamente la dirección de una agencia. Para ubicarla correctamente en el mapa y calcular una ruta necesitamos sus coordenadas geográficas.

REGISTRAR AGENCIAS DE EJEMPLO
Los siguientes registros son datos ilustrativos para desarrollar el ejercicio. No representan necesariamente sucursales reales de EurekaBank.

Insertar registros en la Tabla Agencias.
*Ver el código de Código 33. Script para insertar registros en la tabla Agencias.*

En un sistema real, las coordenadas deben obtenerse mediante geocodificación o levantamiento de ubicación y verificarse antes de publicarlas.

### ORGANIZACIÓN DEL PROYECTO EN APACHE NETBEANS
Dentro del proyecto Maven EurekaBank, se agregan los siguientes paquetes y archivos:

EurekaBank
│
├── src/main/java
│   │
│   └── com.eurekabank
│       │
│       ├── controller
│       │   └── AgenciaServlet.java
│       │
│       ├── model
│       │   └── Agencia.java
│       │
│       ├── repository
│       │   └── AgenciaRepository.java
│       │
│       ├── service
│       │   └── AgenciaService.java
│       │
│       └── config
│           └── JPAUtil.java
│
├── src/main/resources
│   └── META-INF
│       └── persistence.xml
│
└── src/main/webapp
│
├── agencias.jsp
│
├── css
│   └── mapa.css
│
└── js
└── mapa.js

```
Código 34. Script para añadir registros en la tabla Agencias.
```

INSERT INTO agencias
(codigo, nombre, direccion, ciudad, provincia,
telefono, correo, latitud, longitud,
horario, servicios, estado)
VALUES
('AGE001',
'Agencia EurekaBank Centro',
'Centro de Quito',
'Quito',
'Pichincha',
'022345678',
'centro@eurekabank.com',
-0.220164,
-78.512327,
'Lunes a viernes 09:00-17:00',
'Cajeros, depósitos, retiros, créditos',
'ACTIVA'),

('AGE002',
'Agencia EurekaBank Norte',
'Sector norte de Quito',
'Quito',
'Pichincha',
'022345679',
'norte@eurekabank.com',
-0.151820,
-78.484120,
'Lunes a viernes 09:00-17:00',
'Cajeros, depósitos, retiros, atención al cliente',
'ACTIVA'),

('AGE003',
'Agencia EurekaBank Valle',
'Sector del Valle de Los Chillos',
'Quito',
'Pichincha',
'022345680',
'valle@eurekabank.com',
-0.292000,
-78.459000,
'Lunes a viernes 09:00-17:00',
'Cajeros, depósitos, retiros, créditos',
'ACTIVA');
Verificamos los registros:
SELECT
id_agencia,
codigo,
nombre,
direccion,
latitud,
longitud,
estado
FROM agencias;

La estructura sigue el patrón MVC:

*Tabla 33. Estructura del Mashup EurekaBank implementado patrón arquitectónico MVC.*

| Capa | Clase o archivo | Responsabilidad |
| --- | --- | --- |
| Modelo | Agencia.java | Representa una agencia bancaria |
| Repositorio | AgenciaRepository.java | Consulta MySQL |
| Servicio | AgenciaService.java | Reglas de negocio |
| Controlador | AgenciaServlet.java | Atiende solicitudes HTTP |
| Vista | agencias.jsp | Presenta el mapa |
| JavaScript | mapa.js | Geolocalización y rutas |

#### IMPLEMENTAR LA ENTIDAD Agencia.java
Esta clase representa la tabla agencias mediante JPA.

Crear o usar el paquete:

```
com.eurekabank.model
```
Crear la clase Agencia.java

```
Ver el código de Código 35. Clase Agencia.java.
```

Observación: en esta entidad se utiliza BigDecimal para representar las coordenadas, evitando pérdidas innecesarias de precisión al recuperar los valores almacenados en MySQL.

#### IMPLEMENTAR AgenciaRepository.java
El repositorio se encarga de consultar las agencias registradas en MySQL.
Crear o usar el paquete:

```
com.eurekabank.repository
```
Crear la clase Agencia.java

```
Ver el código de Código 36. Clase Agencia.java.
```

La consulta utiliza JPQL, no SQL directamente. Hibernate traduce la consulta al lenguaje SQL correspondiente a MySQL.

#### IMPLEMENTAR AgenciaService.java
La capa de servicios aplica las reglas de negocio.
Crear o usar el paquete:

```
com.eurekabank.service
```
Crear la clase AgenciaService.java

```
Ver el código de Código 37. Clase AgenciaService.java.
```
La capa de servicios aplica las reglas de negocio.

Por ejemplo:
- No mostrar agencias inactivas.
- No permitir agencias sin coordenadas.
- Verificar que las coordenadas estén dentro de rangos geográficos válidos.
- Devolver únicamente las agencias disponibles para los clientes.
La validación evita que una agencia mal registrada genere errores al intentar representarla en el mapa.

```
Código 35. Clase Agencia.java.
```

package com.eurekabank.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "agencias")
public class Agencia implements Serializable {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_agencia")
private Long idAgencia;

@Column(nullable = false, unique = true)
private String codigo;

@Column(nullable = false)
private String nombre;

@Column(nullable = false)
private String direccion;

private String ciudad;
private String provincia;
private String telefono;
private String correo;

@Column(nullable = false, precision = 10, scale = 7)
private BigDecimal latitud;

@Column(nullable = false, precision = 10, scale = 7)
private BigDecimal longitud;

private String horario;

@Column(length = 500)
private String servicios;

@Column(nullable = false)
private String estado;

public Agencia() {
}

public Long getIdAgencia() {
return idAgencia;
}

public void setIdAgencia(Long idAgencia) {
this.idAgencia = idAgencia;
}

public String getCodigo() {
return codigo;
}
public void setCodigo(String codigo) {
this.codigo = codigo;
}

public String getNombre() {
return nombre;
}

public void setNombre(String nombre) {
this.nombre = nombre;
}

public String getDireccion() {
return direccion;
}

public void setDireccion(String direccion) {
this.direccion = direccion;
}

public String getCiudad() {
return ciudad;
}

public void setCiudad(String ciudad) {
this.ciudad = ciudad;
}

public String getProvincia() {
return provincia;
}
public void setProvincia(String provincia) {
this.provincia = provincia;
}

public String getTelefono() {
return telefono;
}

public void setTelefono(String telefono) {
this.telefono = telefono;
}

public String getCorreo() {
return correo;
}

public void setCorreo(String correo) {
this.correo = correo;
}

public BigDecimal getLatitud() {
return latitud;
}

public void setLatitud(BigDecimal latitud) {
this.latitud = latitud;
}

public BigDecimal getLongitud() {
return longitud;
}
public void setLongitud(BigDecimal longitud) {
this.longitud = longitud;
}

public String getHorario() {
return horario;
}

public void setHorario(String horario) {
this.horario = horario;
}

public String getServicios() {
return servicios;
}

public void setServicios(String servicios) {
this.servicios = servicios;
}

public String getEstado() {
return estado;
}

public void setEstado(String estado) {
this.estado = estado;
}
}

```
Código 36. Clase AgenciaRepository.java.
```

package com.eurekabank.repository;

import com.eurekabank.model.Agencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.util.List;

public class AgenciaRepository {

private final EntityManagerFactory emf;

public AgenciaRepository(EntityManagerFactory emf) {
this.emf = emf;
}

public List<Agencia> listarAgenciasActivas() {

EntityManager em = emf.createEntityManager();

try {

return em.createQuery(
"SELECT a FROM Agencia a " +
"WHERE a.estado = :estado " +
"ORDER BY a.nombre",
Agencia.class
)
.setParameter("estado", "ACTIVA")
.getResultList();

} finally {
em.close();
}
}

public Agencia buscarPorId(Long id) {

EntityManager em = emf.createEntityManager();

try {
return em.find(Agencia.class, id);

} finally {
em.close();
}
}
}

```
Código 37. Clase AgenciaService.
```

package com.eurekabank.service;

import com.eurekabank.model.Agencia;
import com.eurekabank.repository.AgenciaRepository;
import java.util.List;

public class AgenciaService {

private final AgenciaRepository repository;

public AgenciaService(AgenciaRepository repository) {
this.repository = repository;
}

public List<Agencia> obtenerAgenciasDisponibles() {

List<Agencia> agencias =
repository.listarAgenciasActivas();

return agencias.stream()
.filter(a -> a.getLatitud() != null)
.filter(a -> a.getLongitud() != null)
.filter(a -> a.getLatitud().doubleValue() >= -90
&& a.getLatitud().doubleValue() <= 90)
.filter(a -> a.getLongitud().doubleValue() >= -180
&& a.getLongitud().doubleValue() <= 180)
.toList();
}
}

### CREAR EL CONTROLADOR AgenciaServlet.java
El controlador expone las agencias a la interfaz web mediante una respuesta JSON.
Para generar JSON utilizará Gson, agregar esta dependencia en pom.xml:
<dependency>
<groupId>com.google.code.gson</groupId>
<artifactId>gson</artifactId>
<version>2.13.1</version>
</dependency>
La versión debe mantenerse compatible con el entorno Maven utilizado.

El controlador:
Crear o usar el paquete:

```
com.eurekabank.controller
```
Crear la clase AgenciaServlet.java

```
Ver el código de Código 38. Clase AgenciaServlet.java.
```

La dirección del servicio será:
http://localhost:8080/EurekaBank/api/agencias

Cuando se despliegue en Payara, el navegador recibirá una respuesta JSON semejante a esta:
[
{
"idAgencia": 1,
"codigo": "AGE001",
"nombre": "Agencia EurekaBank Centro",
"direccion": "Centro de Quito",
"ciudad": "Quito",
"provincia": "Pichincha",
"latitud": -0.220164,
"longitud": -78.512327,
"horario": "Lunes a viernes 09:00-17:00",
"estado": "ACTIVA"
}
]
Para un proyecto de producción conviene utilizar un DTO específico, en lugar de serializar directamente la entidad JPA. Así evitamos exponer atributos internos y controlamos exactamente los campos que recibe el navegador.

### CREAR LA INTERFAZ Agencias.jsp
Esta es la vista principal del Mashup.
Crear la Vista Agencias.jsp

```
Ver el código de Código 39. Vista Agencias.jsp.
```
El cliente podrá:
- Visualizar su ubicación.
- Ver todas las agencias.
- Seleccionar una agencia.
- Solicitar las rutas disponibles.
- Comparar los resultados.
- Elegir la ruta que prefiera.
Usará Leaflet y OpenStreetMap.

```
Código 38. Clase AgenciaServlet.
```

package com.eurekabank.controller;

import com.eurekabank.model.Agencia;
import com.eurekabank.repository.AgenciaRepository;
import com.eurekabank.service.AgenciaService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/agencias")
public class AgenciaServlet extends HttpServlet {

private EntityManagerFactory emf;
private AgenciaService agenciaService;

@Override
public void init() throws ServletException {

try {
emf = Persistence
.createEntityManagerFactory("EurekaBankPU");

AgenciaRepository repository =
new AgenciaRepository(emf);

agenciaService =
new AgenciaService(repository);

} catch (Exception e) {
throw new ServletException(
"No fue posible inicializar el servicio de agencias",
e
);
}
}

@Override
protected void doGet(
HttpServletRequest request,
HttpServletResponse response)
throws IOException {

response.setContentType("application/json");
response.setCharacterEncoding("UTF-8");

try {

List<Agencia> agencias =
agenciaService.obtenerAgenciasDisponibles();

response.setStatus(HttpServletResponse.SC_OK);

new Gson().toJson(agencias, response.getWriter());

} catch (Exception e) {

getServletContext().log(
"Error al consultar agencias",
e
);

response.setStatus(
HttpServletResponse.SC_INTERNAL_SERVER_ERROR
);

response.getWriter().write(
"{\"error\":\"No fue posible consultar las agencias\"}"
);
}
}

@Override
public void destroy() {

if (emf != null && emf.isOpen()) {
emf.close();
}
}
}

```
Código 39. Vista Agencias.jsp.
```

<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html lang="es">

<head>
<meta charset="UTF-8">
<title>EurekaBank - Localizar agencias</title>

<meta name="viewport"
content="width=device-width, initial-scale=1.0">

<link rel="stylesheet"
href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css">

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/mapa.css">

</head>

<body>

<header>
<h1>EurekaBank</h1>
<h2>Localización de agencias bancarias</h2>
</header>

<main>

<section class="panel">

<h3>Buscar una agencia</h3>

<button id="btnUbicacion">
Obtener mi ubicación actual
</button>

<p id="estadoUbicacion">
Esperando ubicación del cliente...
</p>

<label for="agencia">
Seleccione una agencia:
</label>

<select id="agencia">
<option value="">
Seleccione una agencia
</option>
</select>

<button id="btnRutas">
Calcular rutas
</button>

<div id="datosAgencia"></div>

<h3>Rutas disponibles</h3>

<div id="resultadosRutas"></div>

</section>

<section class="mapa">
<div id="map"></div>
</section>

</main>

<script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js">
</script>

<script src="${pageContext.request.contextPath}/js/mapa.js">
</script>

</body>

</html>

### CREAR EL ARCHIVO mapa.css
Crear el archivo mapa.css

```
Ver el código de Código 40. Mapa.css
```
### IMPLEMENTAR LA GEOLOCALIZACIÓN Y EL CÁLCULO DE RUTAS EN MAPA.JS
Esta es la parte central del Mashup. Aquí integramos tres servicios:
1. La API de geolocalización del navegador.
2. El servicio REST de EurekaBank que entrega las agencias.
3. El servicio OSRM que calcula las rutas.

INICIALIZAR EL MAPA

// ======================================
// 1. INICIALIZAR MAPA
// ======================================

const mapa = L.map('map').setView(
[-0.180653, -78.467834],
12
);

L.tileLayer(
'https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',
{
attribution:
'&copy; OpenStreetMap contributors'
}
).addTo(mapa);

// Variables globales de la aplicación
let ubicacionCliente = null;
let marcadorCliente = null;
let marcadorAgencia = null;
let agencias = [];
let rutasDibujadas = [];
let rutaSeleccionada = null;

Las coordenadas iniciales solamente permiten mostrar Quito al abrir el prototipo. No representan la ubicación real del cliente. Esta se obtendrá mediante geolocalización.

```
Código 40 Archivo Mapa.css.
```

body {
margin: 0;
font-family: Arial, sans-serif;
background: #f4f6f8;
}

header {
background: #003366;
color: white;
padding: 15px;
text-align: center;
}

main {
display: grid;
grid-template-columns: 340px 1fr;
gap: 15px;
padding: 15px;
}

.panel {
background: white;
padding: 20px;
border-radius: 8px;
}

.mapa {
min-width: 0;
}

#map {
width: 100%;
height: 650px;
border-radius: 8px;
}

button {
width: 100%;
padding: 12px;
margin: 8px 0;
background: #0066a1;
color: white;
border: none;
border-radius: 5px;
cursor: pointer;
}

button:hover {
background: #004c7a;
}

select {
width: 100%;
padding: 10px;
margin: 10px 0;
}

.ruta {
border: 1px solid #ddd;
padding: 10px;
margin: 10px 0;
border-radius: 5px;
}

@media (max-width: 800px) {
main {
grid-template-columns: 1fr;
}

#map {
height: 450px;
}
}

#### OBTENER LA UBICACIÓN ACTUAL DEL CLIENTE
Utilizará navigator.geolocation.

Crear la función obtenerUbicación()
Ver el código de Código 41. función obtenerUbicación()

¿Qué sucede en este proceso?
Suponga que un cliente se encuentra en el sector de Conocoto. Cuando presiona «Obtener mi ubicación actual», el navegador solicita permiso para acceder a su ubicación.
Si el cliente acepta, la aplicación recibe:
position.coords.latitude
position.coords.longitude
Por ejemplo, podría recibir unas coordenadas como las siguientes:
Latitud: -0.291000 Longitud: -78.477000
Son valores ilustrativos, no una ubicación determinada del usuario.  La aplicación coloca un marcador en el mapa para representar la posición del cliente.

Importante: la geolocalización normalmente requiere HTTPS. Para desarrollo local, localhost es considerado un contexto seguro. Si el cliente deniega el permiso, la aplicación debe permitir que introduzca una ubicación manual o seleccione un punto en el mapa.

#### CONSULTAR LAS AGENCIAS DESDE MySQL
Ahora se recuperan los datos de las agencias mediante el servicio REST de EurekaBank.

Crear la función cargarAgencias()
Ver el código de Código 42. función cargarAgencias()

Con esta función, las agencias no están escritas directamente en JavaScript. Se consultan dinámicamente desde MySQL a través de Java. Si el administrador registra una nueva agencia y le asigna coordenadas válidas, esta aparecerá cuando se vuelva a consultar el servicio.

#### SELECCIONAR UNA AGENCIA
El cliente selecciona una agencia en el cuadro desplegable.

Crear la función mostrarAgencia()
Ver el código de Código 43. función mostrarAgencia()

#### CALCULAR DIFERENTES RUTAS UTILIZANDO OSRM
Este es el punto más importante de la aplicación.
El servicio OSRM recibe:
- Coordenadas de origen.
- Coordenadas de destino.
- Solicitud de rutas alternativas.
- Información sobre distancia y duración.

```
Código 41 funcion obtenerUbicacion().
```

// ======================================
// 2. OBTENER UBICACIÓN DEL CLIENTE
// ======================================

document.getElementById('btnUbicacion')
.addEventListener('click', obtenerUbicacion);

function obtenerUbicacion() {
const estado =
document.getElementById('estadoUbicacion');

if (!navigator.geolocation) {

estado.textContent =
'El navegador no soporta geolocalización.';

return;
}

estado.textContent =
'Obteniendo ubicación actual...';

navigator.geolocation.getCurrentPosition(

function(position) {

const latitud =
position.coords.latitude;

const longitud =
position.coords.longitude;

ubicacionCliente = [
latitud,
longitud
];

estado.textContent =
'Ubicación obtenida correctamente.';

if (marcadorCliente) {
mapa.removeLayer(marcadorCliente);
}

marcadorCliente = L.marker(
ubicacionCliente
)
.addTo(mapa)
.bindPopup(
'<b>Mi ubicación actual</b>'
);

marcadorCliente.openPopup();

mapa.setView(
ubicacionCliente,
15
);

},
function(error) {
let mensaje;
switch(error.code) {
case error.PERMISSION_DENIED:
mensaje =
'El cliente no autorizó la ubicación.';
break;

case error.POSITION_UNAVAILABLE:
mensaje =
'No se pudo determinar la ubicación.';
break;

case error.TIMEOUT:
mensaje =
'Se agotó el tiempo para obtener la ubicación.';
break;

default:
mensaje =
'Error desconocido de geolocalización.';
}
estado.textContent = mensaje;
},
{
enableHighAccuracy: true,
timeout: 15000,
maximumAge: 0
}
);
}

```
Código 42 funcion cargarAgencias().
```

// ======================================
// 3. CONSULTAR AGENCIAS
// ======================================

async function cargarAgencias() {

try {

const respuesta = await fetch(
'api/agencias'
);

if (!respuesta.ok) {
throw new Error(
'Error al consultar agencias'
);
}

agencias = await respuesta.json();

const combo =
document.getElementById('agencia');

agencias.forEach(a => {

const opcion =
document.createElement('option');

opcion.value = a.idAgencia;

opcion.textContent =
a.nombre + ' - ' + a.ciudad;

combo.appendChild(opcion);

const marcador = L.marker([
Number(a.latitud),
Number(a.longitud)
])
.addTo(mapa);

marcador.bindPopup(
`<b>${escapeHTML(a.nombre)}</b><br>` +
`${escapeHTML(a.direccion)}`
);

});

} catch(error) {

console.error(error);

alert(
'No fue posible cargar las agencias.'
);
}
}

function escapeHTML(valor) {

return String(valor ?? '').replace(
/[&<>"']/g,
caracter => ({
'&': '&amp;',
'<': '&lt;',
'>': '&gt;',
'"': '&quot;',
"'": '&#39;'
})[caracter]
);
}

document.addEventListener(
'DOMContentLoaded',
cargarAgencias
);

```
Código 43. funcion mostrarAgencia().
```
// ======================================
// 4. SELECCIONAR AGENCIA
// ======================================

document.getElementById('agencia')
.addEventListener('change', mostrarAgencia);

function mostrarAgencia() {

const id = document.getElementById(
'agencia'
).value;

const agencia = agencias.find(
a => String(a.idAgencia) === id
);

if (!agencia) {
return;
}

const posicion = [
Number(agencia.latitud),
Number(agencia.longitud)
];

if (marcadorAgencia) {
mapa.removeLayer(marcadorAgencia);
}

marcadorAgencia = L.marker(posicion)
.addTo(mapa)
.bindPopup(
`<b>${escapeHTML(agencia.nombre)}</b>`
);

marcadorAgencia.openPopup();

document.getElementById(
'datosAgencia'
).textContent =
`${agencia.nombre}\n` +
`${agencia.direccion}\n` +
`Teléfono: ${agencia.telefono || 'No disponible'}\n` +
`Horario: ${agencia.horario || 'No disponible'}\n` +
`Servicios: ${agencia.servicios || 'No disponibles'}`;

mapa.setView(posicion, 15);
}

La petición tiene esta estructura:
https://router.project-osrm.org/route/v1/driving/
LONGITUD_ORIGEN,LATITUD_ORIGEN;
LONGITUD_DESTINO,LATITUD_DESTINO
?alternatives=true
&overview=full
&geometries=geojson
&steps=true

Observe que OSRM recibe las coordenadas en el orden:
longitud,latitud

Esto es diferente del orden que normalmente utilizamos para construir los marcadores en Leaflet:
latitud,longitud

Implementar la función calcularRutas()
Ver el código de Código 44. función calcularRutas()

El parámetro:
alternatives=true
solicita rutas alternativas cuando el motor de enrutamiento puede encontrarlas. No garantiza que siempre existan tres o más rutas.

#### MOSTRAR LAS RUTAS Y SELECCIONAR LA MEJOR ALTERNATIVA
Una vez recibidas las rutas, debe compararlas.

OSRM devuelve información como:

*Tabla 34. Atributos de las rutas.*

| Atributo | Significado |
| --- | --- |
| distance | Distancia en metros |
| duration | Tiempo estimado en segundos |
| geometry | Coordenadas del recorrido |
| legs | Tramos de la ruta |
| steps | Instrucciones de navegación |

Por ejemplo, el servicio podría devolver resultados ilustrativos como estos:

*Tabla 35 Información de las mejores tres rutas.*

| Alternativa | Distancia | Tiempo |
| --- | --- | --- |
| Ruta 1 | 12,5 km | 24 minutos |
| Ruta 2 | 14,2 km | 20 minutos |
| Ruta 3 | 11,8 km | 29 minutos |

En este escenario:
- Ruta 1 tiene un tiempo intermedio.
- Ruta 2 es la más rápida.
- Ruta 3 es la más corta.
La aplicación permitirá elegir entre la ruta más rápida y la más corta.

```
Código 44. Implementar funcion calcularRutas().
```

// ======================================
// 5. CALCULAR RUTAS ALTERNATIVAS
// ======================================

document.getElementById('btnRutas')
.addEventListener('click', calcularRutas);

async function calcularRutas() {

if (!ubicacionCliente) {

alert(
'Primero debe obtener su ubicación actual.'
);

return;
}

const id = document.getElementById(
'agencia'
).value;

const agencia = agencias.find(
a => String(a.idAgencia) === id
);

if (!agencia) {

alert(
'Seleccione una agencia bancaria.'
);

return;
}

const origen = ubicacionCliente;

const destino = [
Number(agencia.latitud),
Number(agencia.longitud)
];

const coordenadas =
`${origen[1]},${origen[0]};` +
`${destino[1]},${destino[0]}`;

const url =
`https://router.project-osrm.org/route/v1/driving/${coordenadas}` +
`?alternatives=true&overview=full&geometries=geojson&steps=true`;

try {

document.getElementById(
'resultadosRutas'
).textContent = 'Calculando rutas...';

const respuesta = await fetch(url);

if (!respuesta.ok) {
throw new Error(
'Error de comunicación con OSRM'
);
}

const datos = await respuesta.json();

if (
datos.code !== 'Ok' ||
!datos.routes ||
datos.routes.length === 0
) {
throw new Error(
'No se encontraron rutas disponibles.'
);
}

mostrarRutas(datos.routes);

} catch(error) {

console.error(error);

document.getElementById(
'resultadosRutas'
).textContent =
'No fue posible calcular las rutas. Intente nuevamente.';
}
}

#### IMPLEMENTAR FUNCIÓN mostrarRutas()
Implementar la función mostrarRutas()
Ver el código de Código 45. función mostrarRutas()

#### DIBUJAR UNA RUTA EN EL MAPA
Implementar la función seleccionarRuta()
Ver el código de Código 46. función seleccionarRuta()

Con esto, cuando el cliente selecciona una alternativa, el mapa dibuja el recorrido correspondiente. La selección inicial es la ruta con menor duración. Sin embargo, el usuario conserva la posibilidad de seleccionar otra alternativa.

Importante: el tiempo es una estimación del motor de rutas. No debe interpretarse como una predicción garantizada del tráfico en tiempo real.

### MEJORAR LA SELECCIÓN DE LA MEJOR RUTA
No siempre la ruta más rápida es la más conveniente. El cliente podría preferir una ruta más corta, o una ruta con menos tiempo de desplazamiento.

Por ello, puede incorporar un criterio de selección.

*Tabla 36 Mejorar la selección de la mejor ruta.*

| Criterio | Regla |
| --- | --- |
| Más rápida | Menor tiempo estimado |
| Más corta | Menor distancia |
| Equilibrada | Combina distancia y tiempo |
| Selección manual | El cliente decide |

Para incorporar esta funcionalidad, puede agregar en agencias.jsp:
<label for="criterio">
Criterio para seleccionar la ruta:
</label>

Implementar la función seleccionarMejorRuta()
Ver el código de Código 47. función seleccionarMejorRuta()

Así, el cliente puede cambiar el criterio sin tener que solicitar nuevamente las rutas.

### RESULTADO ESPERADO DEL MASHUP
La pantalla principal tendrá dos áreas:
- A la izquierda, las opciones para localizar agencias, seleccionar una sucursal y comparar rutas.
- A la derecha, el mapa con la ubicación del cliente, las agencias y el recorrido seleccionado.

```
Código 45. Implementar función mostrarRutas().
```

// ======================================
// 6. MOSTRAR RUTAS
// ======================================

function mostrarRutas(rutas) {

limpiarRutas();

const contenedor =
document.getElementById(
'resultadosRutas'
);

contenedor.replaceChildren();

rutaSeleccionada = null;

rutas.forEach((ruta, indice) => {

const distanciaKm =
ruta.distance / 1000;

const minutos =
ruta.duration / 60;

const tarjeta =
document.createElement('div');

tarjeta.className = 'ruta';

const titulo =
document.createElement('h4');

titulo.textContent =
`Ruta alternativa ${indice + 1}`;

const distancia =
document.createElement('p');

distancia.textContent =
`Distancia: ${distanciaKm.toFixed(2)} km`;

const tiempo =
document.createElement('p');

tiempo.textContent =
`Tiempo estimado: ${minutos.toFixed(0)} minutos`;

const boton =
document.createElement('button');

boton.textContent = 'Seleccionar esta ruta';

boton.addEventListener('click', () => {

seleccionarRuta(indice, rutas);

});

tarjeta.append(
titulo,
distancia,
tiempo,
boton
);

contenedor.appendChild(tarjeta);

});

// Seleccionar inicialmente la ruta más rápida.

let indiceRapida = 0;

rutas.forEach((ruta, indice) => {

if (
ruta.duration <
rutas[indiceRapida].duration
) {
indiceRapida = indice;
}

});

seleccionarRuta(indiceRapida, rutas);
}

```
Código 45. Implementar función seleccionarRuta().
```

// ======================================
// 7. SELECCIONAR Y DIBUJAR RUTA
// ======================================

function seleccionarRuta(indice, rutas) {

limpiarRutas();

rutaSeleccionada = rutas[indice];

const geometria =
rutaSeleccionada.geometry;

const linea = L.geoJSON(
geometria,
{
style: {
color: '#0066cc',
weight: 6,
opacity: 0.85
}
}
).addTo(mapa);

rutasDibujadas.push(linea);

mapa.fitBounds(
linea.getBounds(),
{
padding: [30, 30]
}
);

const distancia =
(rutaSeleccionada.distance / 1000)
.toFixed(2);

const tiempo =
(rutaSeleccionada.duration / 60)
.toFixed(0);

document.getElementById(
'estadoUbicacion'
).textContent =
`Ruta seleccionada: ${distancia} km, ` +
`${tiempo} minutos aproximadamente.`;
}

function limpiarRutas() {

rutasDibujadas.forEach(
linea => mapa.removeLayer(linea)
);

rutasDibujadas = [];
}

```
Código 47. Implementar función seleccionarMejorRuta().
```

<select id="criterio">
<option value="tiempo">
Ruta más rápida
</option>

<option value="distancia">
Ruta más corta
</option>
</select>

Y reemplazar la selección automática al final de mostrarRutas() por:

function seleccionarMejorRuta(rutas) {
const criterio =
document.getElementById('criterio').value;

let indiceMejor = 0;

rutas.forEach((ruta, indice) => {

const valorActual =
criterio === 'tiempo'
? ruta.duration
: ruta.distance;

const valorMejor =
criterio === 'tiempo'
? rutas[indiceMejor].duration
: rutas[indiceMejor].distance;

if (valorActual < valorMejor) {
indiceMejor = indice;
}

});

seleccionarRuta(indiceMejor, rutas);
}
Para utilizarlo, debemos conservar las rutas recibidas en una variable global:
let rutasDisponibles = [];
Dentro de mostrarRutas() agregamos:
rutasDisponibles = rutas;
Y sustituimos la selección inicial por:
seleccionarMejorRuta(rutas);
Finalmente, agregamos el evento:
document.getElementById('criterio')
.addEventListener('change', () => {

if (rutasDisponibles.length > 0) {
seleccionarMejorRuta(rutasDisponibles);
}

});

El flujo de funcionamiento será:
EurekaBank — Localizador de agencias

Ejemplo de funcionamiento
![Как сделать интерактивную карту с маршрутами на Python / Хабр](img/image30.jpeg)

*Figura 24. Funcionamiento de los mapas para el mashup EurekaBank.*

1. Obtener ubicación actual
El navegador solicita autorización para acceder a la ubicación del cliente.
2. Visualizar agencias
La aplicación consulta MySQL y muestra los marcadores de las agencias activas.
3. Seleccionar agencia
El cliente elige, por ejemplo, Agencia EurekaBank Centro.
4. Calcular alternativas
OSRM devuelve las rutas disponibles, sus distancias y sus tiempos estimados.
5. Seleccionar la mejor ruta
El cliente puede elegir la ruta más rápida, la más corta o una alternativa manualmente.
6. Visualizar recorrido
Leaflet dibuja el recorrido seleccionado sobre el mapa.

La imagen es ilustrativa de la presentación; el mapa funcional se construye con los archivos agencias.jsp y mapa.js anteriores.

### MEJORAS PARA OBTENER INSTRUCCIONES DE NAVEGACIÓN
En la implementación anterior mostramos el recorrido completo, pero también podemos presentar las instrucciones de cada tramo.

OSRM entrega estas instrucciones cuando se utiliza:
steps=true

Podemos recorrer los pasos de la primera sección de la ruta:
function mostrarInstrucciones(ruta) {

const contenedor =
document.getElementById('resultadosRutas');

const instrucciones = document.createElement('div');

const titulo = document.createElement('h3');

titulo.textContent = 'Instrucciones del recorrido';

instrucciones.appendChild(titulo);

ruta.legs.forEach((tramo, indice) => {

const subtitulo = document.createElement('h4');

subtitulo.textContent =
`Tramo ${indice + 1}`;

instrucciones.appendChild(subtitulo);

tramo.steps.forEach(paso => {

const texto = document.createElement('p');

texto.textContent =
`${paso.maneuver.type} - ` +
`${paso.name || 'Continuar por la vía'} ` +
`(${(paso.distance / 1000).toFixed(2)} km)`;

instrucciones.appendChild(texto);

});

});

contenedor.appendChild(instrucciones);
}

Para integrarlo, al final de seleccionarRuta() podemos invocar:
mostrarInstrucciones(rutaSeleccionada);

Esto permite mostrar indicaciones básicas del recorrido. Para una navegación giro a giro más completa, con instrucciones localizadas, tráfico y recalculado cuando el cliente se desvía, conviene utilizar un proveedor especializado de navegación.

### CASOS DE PRUEBA DEL SISTEMA
Para comprobar el funcionamiento del Mashup, propongo los siguientes casos de prueba:

| Código | Escenario | Resultado esperado |
| --- | --- | --- |
| MAP01 | Abrir el módulo de agencias | Se muestra el mapa |
| MAP02 | Consultar agencias | Se recuperan las agencias activas |
| MAP03 | Registrar una nueva agencia | Aparece al actualizar la consulta |
| MAP04 | Agencia inactiva | No aparece en el mapa |
| MAP05 | Autorizar geolocalización | Se muestra la ubicación del cliente |
| MAP06 | Denegar geolocalización | Se informa que no se obtuvo ubicación |
| MAP07 | Seleccionar agencia | Se muestran sus datos |
| MAP08 | Calcular rutas | Se presentan las alternativas disponibles |
| MAP09 | Seleccionar ruta más rápida | Se dibuja la alternativa con menor duración |
| MAP10 | Seleccionar ruta más corta | Se dibuja la alternativa con menor distancia |
| MAP11 | Servicio de rutas no disponible | Se informa del error sin bloquear el sistema |
| MAP12 | Agencia sin coordenadas válidas | Se excluye del resultado y se registra el problema |

### SEGURIDAD Y CONSIDERACIONES DE PRODUCCIÓN
Aunque el ejercicio es académico, debemos considerar algunos aspectos importantes.

#### PROTECCIÓN DE LAS COORDENADAS
La ubicación del cliente es información sensible desde el punto de vista de privacidad. Por tanto:
- Solicitar autorización antes de obtenerla.
- No almacenar su ubicación permanentemente sin una justificación y consentimiento adecuados.
- No enviar coordenadas a terceros sin informar al usuario.
- Evitar incluir coordenadas personales en logs.
- Permitir que el cliente utilice una ubicación introducida manualmente.

#### PROTECCIÓN DEL SERVICIO SOAP o RESTFUL
El endpoint /api/agencias debe:
- Mostrar únicamente agencias activas.
- Validar los datos de coordenadas.
- No exponer información administrativa interna.
- Utilizar HTTPS en producción.
- Implementar límites de solicitudes si el servicio puede ser abusado.

#### SERVICIO DE RUTAS
El servidor público de OSRM es apropiado para experimentar, pero no constituye una garantía de disponibilidad para una institución financiera. En producción conviene:
- Contratar un proveedor de rutas o desplegar una instancia propia.
- Controlar el consumo y la disponibilidad.
- Evitar exponer claves de servicios comerciales en JavaScript.
- Implementar un backend intermediario para las solicitudes que requieran credenciales.
- Considerar las condiciones de uso de OpenStreetMap y del proveedor de rutas.

#### SELECCIÓN DE RUTAS
La ruta más rápida calculada no necesariamente es la más segura o conveniente. Para una versión institucional avanzada podrían incorporarse:
- Información de tráfico en tiempo real.
- Restricciones de circulación.
- Vías cerradas.
- Accesibilidad para personas con movilidad reducida.
- Horarios de atención de las agencias.
- Disponibilidad de cajeros automáticos.
Una mejora interesante sería permitir que el cliente seleccione la agencia considerando no solamente la distancia, sino también el horario de atención y los servicios disponibles.

### ¿CÓMO FUNCIONA REALMENTE EL MASHUP?
La integración de tecnologías se puede resumir en esta matriz:

| Tecnología | Información que proporciona | Integración |
| --- | --- | --- |
| MySQL Cloud | Agencias y coordenadas | Hibernate/JPA |
| Java/Jakarta EE | Servicios de agencias | REST/Servlet |
| JavaScript | Interacción del cliente | Frontend |
| Geolocation API | Ubicación actual | Navegador |
| OpenStreetMap | Información cartográfica | Leaflet |
| OSRM | Rutas, distancias y tiempos | HTTP/REST |
| Leaflet | Representación de rutas | Mapa interactivo |

El valor del Mashup no está simplemente en mostrar un mapa. Está en combinar información institucional de EurekaBank con servicios externos para resolver una necesidad real del cliente.

### ACTIVIDAD PRÁCTICA PARA LOS ESTUDIANTES
Caso: Sistema de localización de agencias de EurekaBank
La institución financiera EurekaBank dispone de varias agencias distribuidas en diferentes ciudades del Ecuador. La información de cada agencia se encuentra almacenada en una base de datos MySQL en la nube.

Se requiere desarrollar un Mashup Web que permita a los clientes identificar su ubicación actual, visualizar las agencias disponibles y calcular diferentes rutas para llegar a la agencia seleccionada.

Actividades que deben desarrollar:
1. Diseñar la tabla agencias en MySQL.
2. Registrar al menos cinco agencias con coordenadas geográficas válidas.
3. Implementar la entidad JPA Agencia.
4. Crear el repositorio para consultar las agencias activas.
5. Implementar el servicio REST para entregar la información en JSON.
6. Desarrollar una interfaz con Leaflet y OpenStreetMap.
7. Incorporar la geolocalización del navegador.
8. Integrar OSRM para obtener rutas alternativas.
9. Permitir seleccionar la ruta más rápida y la más corta.
10. Mostrar distancia, tiempo estimado y recorrido en el mapa.
11. Implementar las pruebas funcionales y documentar los resultados.

Rúbrica de evaluación
| Criterio | Puntos |
| --- | --- |
| Diseño de base de datos MySQL | 10 |
| Implementación de POO y JPA | 10 |
| Arquitectura MVC | 10 |
| Servicio REST de agencias | 10 |
| Integración de Leaflet y OpenStreetMap | 15 |
| Geolocalización del cliente | 10 |
| Integración de OSRM y rutas alternativas | 15 |
| Selección de la mejor ruta | 10 |
| Pruebas, seguridad y documentación | 10 |
| Total | 100 |

### ARQUITECTURA FINAL DE EUREKABANK
Con esta ampliación, el proyecto ya dispone de tres funcionalidades de integración importantes:

![Imagen 2146782959](img/image31.png)
*Figura 25. Arquitectura final del mashup EurekaBank.*

Recomendación para el desarrollo académico: implementar primero la localización de las agencias y la visualización de marcadores; después incorporar la geolocalización del cliente y, finalmente, el cálculo y comparación de rutas. De esta manera, cada etapa puede probarse independientemente antes de integrar todo el Mashup.

# CONCLUSIONES
- Ahora has creado un mashup básico que combina datos de una base de datos MySQL y los expone a través de un servicio web SOAP en una aplicación cliente, este es un tutorial básico, pero puedes expandirlo agregando más fuentes de datos o integrando APIs externas para enriquecer tu mashup.

# RECOMENDACIONES ACADÉMICAS
Recomendación académica: se sugiere desarrollar este taller en tres entregas para los estudiantes:
- Primera entrega: diseño de la base de datos, arquitectura MVC, clases Java y persistencia con Hibernate.
- Segunda entrega: desarrollo de las funcionalidades bancarias, controladores y vistas web.
- Tercera entrega: integración del servicio REST externo, pruebas del Mashup y despliegue en Payara.
- Convertir el módulo de pagos QR en una práctica independiente dentro del proyecto EurekaBank. De esta forma, los estudiantes podrán demostrar que comprenden no solamente cómo generar y leer códigos QR, sino cómo integrar un mecanismo de identificación comercial con MVC, POO, ORM, servicios web y transacciones bancarias ACID.
- De esta manera, los estudiantes no solamente aprenderán a programar una aplicación Java, sino que comprenderán cómo se integran MVC, POO, ORM, bases de datos en la nube y servicios REST para construir una aplicación web Mashup.
- El resultado será un proyecto integrador bastante completo, que reúne desarrollo web empresarial, Mashup Web, persistencia en la nube e integración de pagos electrónicos simulados.

# BIBLIOGRAFÍA Y DOCUMENTACIÓN TÉCNICA

| [1] | D. Web, «Desarrollo Web,» 2020 Julio 28. [En línea]. Available: https://desarrolloweb.com/articulos/que-es-mvc.html. [Último acceso: Febrero 2023]. |
| --- | --- |
| [2] | «Integración con servicios web, Java y bases de datos,» IBM, 03 04 2021. [En línea]. Available: https://www.ibm.com/docs/es/bpm/8.5.7?topic=deprecated-integrating-web-services-java-databases. [Último acceso: 23 01 2023]. |
| [3] | «Tratamiento de los datos entre las capas,» Junta de Andalucía, [En línea]. Available: https://tinyurl.com/2u8abays. [Último acceso: 23 01 2023]. |
| [4] | «CAPÍTULO 18 INTERFACES,» arkaitzgarro, [En línea]. Available: https://www.arkaitzgarro.com/java/capitulo-18.html. [Último acceso: 23 01 2023]. |
| [5] | «JavaServer Faces(JSF),» Junta de desarrollo de Andalucía, 13 11 2016. [En línea]. Available: https://www.juntadeandalucia.es/servicios/madeja/contenido/recurso/101. [Último acceso: 06 01 2023]. |
| [6] | Microsoft, «Microsoft,» [En línea]. Available: https://support.microsoft.com/es-es/office/access-sql-conceptos-b%C3%A1sicos-vocabulario-y-sintaxis-444d0303-cde1-424e-9a74-e8dc3e460671. [Último acceso: Enero 2023]. |
| [7] | Vivek, «Baeldung,» 23 Febrero 2022. [En línea]. Available: baeldung.com/jpa-entities. [Último acceso: Enero 2023]. |
| [8] | «Qué es MySQL: Características y ventajas,» openwebinars, [En línea]. Available: https://openwebinars.net/blog/que-es-mysql/. [Último acceso: 23 01 2023]. |
| [9] | J. Segovia, «todoPostgreSQL,» 7 Noviembre 2017. [En línea]. Available: https://www.todopostgresql.com/diferencias-entre-ddl-dml-y-dcl/. [Último acceso: 7 Enero 2023]. |
| [10] | J. A. Senso, «La definición de roles en la gestión de un sitio web,» Universidad de Granada, 17 11 2014. [En línea]. Available: https://tinyurl.com/yc2zbnse. [Último acceso: 23 01 2023]. |
| [11] | «MySQL Connectors,» MySQL, [En línea]. Available: https://www.mysql.com/products/connector/. [Último acceso: 03 01 2023]. |
| [12] | «Roles de base de datos,» IBM, 17 03 2021. [En línea]. Available: https://tinyurl.com/5bky97tb. [Último acceso: 23 01 2023]. |
| [13] | H. Mejía y A. Montero, «Php Progra33,» [En línea]. Available: https://phpprogra33.webcindario.com/Fundamentos%20P.O.O.html. [Último acceso: 8 Febrero 2023]. |
| [14] | «Desarrollo Web,» 8 Abril 2014. [En línea]. Available: https://desarrolloweb.com/articulos/herencia-en-programacion-orientada-objetos.html. [Último acceso: 8 Febrero 2023]. |
| [15] | IBM, «IBM,» 14 Abril 2021. [En línea]. Available: https://www.ibm.com/docs/es/i/7.3?topic=information-smtp. |
| [16] | Felipe, «HostingPlus,» 8 Marzo 2021. [En línea]. Available: https://www.hostingplus.pe/blog/protocolo-pop-que-es-y-como-funciona/. |
| [17] | J. Jimenez, «Redes Zone,» 2022 Diciembre 28. [En línea]. [Último acceso: 2023]. |
| [18] | «Cómo crear una Base de Datos con phpMyAdmin en MySQL,» disenowebakus, [En línea]. Available: https://tinyurl.com/mvys95pb. [Último acceso: 23 01 2023]. |
| [19] | O. Blancarte, «OscarBlancarte,» [En línea]. Available: https://www.oscarblancarteblog.com/tutoriales/java-persistence-api-jpa/. [Último acceso: Enero 2023]. |
| [20] | TuProgramacion, «TuProgramacion,» [En línea]. Available: http://www.tuprogramacion.com/glosario/que-es-un-orm/. [Último acceso: Enero 2022]. |

[1]
D. Web, «Desarrollo Web,» 2020 Julio 28. [En línea]. Available: https://desarrolloweb.com/articulos/que-es-mvc.html. [Último acceso: Febrero 2023].
[2]
«Integración con servicios web, Java y bases de datos,» IBM, 03 04 2021. [En línea]. Available: https://www.ibm.com/docs/es/bpm/8.5.7?topic=deprecated-integrating-web-services-java-databases. [Último acceso: 23 01 2023].
[3]
«Tratamiento de los datos entre las capas,» Junta de Andalucía, [En línea]. Available: https://tinyurl.com/2u8abays. [Último acceso: 23 01 2023].
[4]
«CAPÍTULO 18 INTERFACES,» arkaitzgarro, [En línea]. Available: https://www.arkaitzgarro.com/java/capitulo-18.html. [Último acceso: 23 01 2023].
[5]
«JavaServer Faces(JSF),» Junta de desarrollo de Andalucía, 13 11 2016. [En línea]. Available: https://www.juntadeandalucia.es/servicios/madeja/contenido/recurso/101. [Último acceso: 06 01 2023].
[6]
Microsoft, «Microsoft,» [En línea]. Available: https://support.microsoft.com/es-es/office/access-sql-conceptos-b%C3%A1sicos-vocabulario-y-sintaxis-444d0303-cde1-424e-9a74-e8dc3e460671. [Último acceso: Enero 2023].
[7]
Vivek, «Baeldung,» 23 Febrero 2022. [En línea]. Available: baeldung.com/jpa-entities. [Último acceso: Enero 2023].
[8]
«Qué es MySQL: Características y ventajas,» openwebinars, [En línea]. Available: https://openwebinars.net/blog/que-es-mysql/. [Último acceso: 23 01 2023].
[9]
J. Segovia, «todoPostgreSQL,» 7 Noviembre 2017. [En línea]. Available: https://www.todopostgresql.com/diferencias-entre-ddl-dml-y-dcl/. [Último acceso: 7 Enero 2023].
[10]
J. A. Senso, «La definición de roles en la gestión de un sitio web,» Universidad de Granada, 17 11 2014. [En línea]. Available: https://tinyurl.com/yc2zbnse. [Último acceso: 23 01 2023].
[11]
«MySQL Connectors,» MySQL, [En línea]. Available: https://www.mysql.com/products/connector/. [Último acceso: 03 01 2023].
[12]
«Roles de base de datos,» IBM, 17 03 2021. [En línea]. Available: https://tinyurl.com/5bky97tb. [Último acceso: 23 01 2023].
[13]
H. Mejía y A. Montero, «Php Progra33,» [En línea]. Available: https://phpprogra33.webcindario.com/Fundamentos%20P.O.O.html. [Último acceso: 8 Febrero 2023].
[14]
«Desarrollo Web,» 8 Abril 2014. [En línea]. Available: https://desarrolloweb.com/articulos/herencia-en-programacion-orientada-objetos.html. [Último acceso: 8 Febrero 2023].
[15]
IBM, «IBM,» 14 Abril 2021. [En línea]. Available: https://www.ibm.com/docs/es/i/7.3?topic=information-smtp.
[16]
Felipe, «HostingPlus,» 8 Marzo 2021. [En línea]. Available: https://www.hostingplus.pe/blog/protocolo-pop-que-es-y-como-funciona/.
[17]
J. Jimenez, «Redes Zone,» 2022 Diciembre 28. [En línea]. [Último acceso: 2023].
[18]
«Cómo crear una Base de Datos con phpMyAdmin en MySQL,» disenowebakus, [En línea]. Available: https://tinyurl.com/mvys95pb. [Último acceso: 23 01 2023].
[19]
O. Blancarte, «OscarBlancarte,» [En línea]. Available: https://www.oscarblancarteblog.com/tutoriales/java-persistence-api-jpa/. [Último acceso: Enero 2023].
[20]
TuProgramacion, «TuProgramacion,» [En línea]. Available: http://www.tuprogramacion.com/glosario/que-es-un-orm/. [Último acceso: Enero 2022].

Para profundizar en las tecnologías utilizadas se recomienda consultar:
1. Apache NetBeans: [Documentación oficial](https://netbeans.apache.org/?utm_source=chatgpt.com).
2. Jakarta EE: [Documentación oficial](https://jakarta.ee/?utm_source=chatgpt.com).
3. Hibernate ORM: [Documentación Hibernate](https://hibernate.org/orm/documentation/index.html?utm_source=chatgpt.com).
4. MySQL: [Manual oficial](https://dev.mysql.com/doc/?utm_source=chatgpt.com).
5. Amazon RDS: [Documentación AWS](https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/Welcome.html?utm_source=chatgpt.com).
6. Frankfurter: [Documentación de la API REST](https://frankfurter.dev/es/?utm_source=chatgpt.com).

