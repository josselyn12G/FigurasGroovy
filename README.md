# Sistema de Figuras Geométricas

## Descripción general

Este sistema está compuesto por dos proyectos independientes que trabajan en conjunto para la ejecución dinámica de figuras geométricas utilizando Java, Groovy y una API REST.

---

## Arquitectura del sistema

### 1. figuras-api (Servidor Spring Boot)

Este proyecto corresponde a una API REST desarrollada con Spring Boot, encargada de proveer definiciones de figuras geométricas en forma de scripts Groovy.

La API se ejecuta de manera local en el puerto **8080** y actúa como fuente de datos para la aplicación cliente. Su objetivo es permitir la extensión del sistema mediante la incorporación de nuevas figuras sin necesidad de modificar el código del cliente.

---

### 2. figuras-app (Cliente Java)

Este proyecto es una aplicación desarrollada en Java que consume diferentes fuentes de figuras geométricas:

- Clases nativas en Java
- Scripts Groovy almacenados localmente en una carpeta
- Figuras obtenidas desde la API REST (`figuras-api`)

La aplicación compila y ejecuta dinámicamente las figuras en tiempo de ejecución, aplicando reflexión y GroovyClassLoader.

Este proyecto se ejecuta en el puerto o entorno local del sistema cliente (no expone API).

---

## Orden de ejecución del sistema

Para que el sistema funcione correctamente, se debe seguir el siguiente orden:

### 1. Ejecutar primero el proyecto figuras-api
- Inicia el servidor Spring Boot
- Corre en:  
  http://localhost:8080

### 2. Ejecutar después el proyecto figuras-app
- Consume la API local
- Carga scripts Groovy locales
- Ejecuta figuras Java nativas
- Se ejecuta en el entorno local del cliente (puerto 9090 según configuración del sistema)

---

## Comunicación entre proyectos

El proyecto `figuras-app` consume la API del proyecto `figuras-api` mediante una solicitud HTTP GET a la siguiente URL:

http://localhost:8080/api/figuras

La respuesta contiene scripts Groovy que son compilados y ejecutados dinámicamente dentro del cliente.

---

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Groovy
- Maven
- Reflexión en Java
- Ejecución dinámica de código

---

## Resultado del sistema

El sistema permite:

- Ejecutar figuras geométricas en Java
- Cargar figuras dinámicamente desde Groovy local
- Consumir figuras desde una API REST local
- Compilar y ejecutar código en tiempo de ejecución
- Extender el sistema sin recompilar el cliente

---

## Nota importante

La API (`figuras-api`) debe estar ejecutándose antes de iniciar la aplicación cliente (`figuras-app`), ya que esta depende de los datos proporcionados por el servicio REST.

El proyecto cliente se ejecuta en entorno local (puerto 9090 según configuración del sistema).
