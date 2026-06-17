#  Simulador del Mundial 2026 - Java MVC

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

Aplicación de consola desarrollada en Java que actúa como un simulador y gestor del Mundial de Fútbol 2026. El proyecto está construido siguiendo estrictamente el **Patrón de Arquitectura MVC (Modelo-Vista-Controlador)** y conecta con bases de datos relacionales y servicios web externos.

##  Características Principales

- **Consumo de API REST en tiempo real:** Conexión mediante `HttpClient` nativo de Java a una API externa para obtener los resultados reales y el calendario del Mundial 2026.
- **Parseo de JSON:** Transformación de respuestas JSON masivas a objetos de Java utilizando la librería **Gson** de Google.
- **Sincronización Automática:** Lógica inteligente que lee los países de la API, genera sus códigos ISO y los importa automáticamente a la base de datos local evitando duplicados.
- **Persistencia de Datos (DAO):** Gestión completa (CRUD) de las selecciones participantes utilizando una base de datos **MySQL**.
- **Motor de Simulación:** Algoritmos matemáticos para simular cruces y resultados basados en el nivel de potencia de cada equipo.
- **Consultas Avanzadas:** Uso de *Java Streams* para filtrado y ordenación de estadísticas, como el ranking histórico de campeones.

##  Tecnologías Utilizadas

* **Lenguaje:** Java 25+
* **Gestor de Dependencias:** Maven
* **Base de Datos:** MySQL (Driver JDBC 8.0.33)
* **Librerías Externas:** Gson (Tratamiento de JSON)
* **Arquitectura:** Patrón MVC y Patrón DAO

##  Instalación y Uso

1. Clona este repositorio en tu máquina local.
2. Asegúrate de tener un servidor MySQL en ejecución.
3. Importa la estructura de la base de datos (crea una base de datos y configura las credenciales en la clase de conexión).
4. Sincroniza las dependencias de Maven (`pom.xml`).
5. Ejecuta la clase `Main.java` para iniciar el simulador en la consola.
