Proyecto de Automatización DemoQA
Descripción General

Este proyecto contiene pruebas automatizadas UI para la aplicación DemoQA Book Store utilizando Selenium WebDriver, Java, Maven y TestNG.

El framework fue desarrollado siguiendo el patrón de diseño Page Object Model (POM) e incluye escenarios positivos y negativos.

Tecnologías Utilizadas
Java
Selenium WebDriver
Maven
TestNG
IntelliJ IDEA
Arquitectura del Framework

Este proyecto sigue la estructura Page Object Model (POM).

src
└── test
└── java
├── base
├── pages
└── tests
Paquetes
base

Contiene la configuración base de las pruebas.

pages

Contiene las clases Page Object.

tests

Contiene las clases de pruebas automatizadas.

Escenarios Automatizados
Pruebas de Login
Login Exitoso
Abrir la página Book Store
Hacer click en Login
Ingresar credenciales válidas
Validar login exitoso
Validar URL redirigida
Validar usuario logueado
Login Inválido
Ingresar credenciales inválidas
Validar fallo de login
Validar que el usuario permanezca en la página login
Pruebas de Búsqueda
Buscar Libro Existente
Buscar un libro existente
Validar que el libro sea mostrado
Buscar Libro Inexistente
Buscar un libro inexistente
Validar que no existan resultados
Estudio de Factibilidad - Funcionalidad New User

La funcionalidad "New User" es parcialmente automatizable.

El formulario de registro puede automatizarse; sin embargo, la aplicación utiliza validación Google reCAPTCHA.

Debido a que reCAPTCHA está diseñado específicamente para prevenir interacciones automatizadas, no es viable automatizar completamente el flujo end-to-end sin configuraciones especiales o estrategias de mocking.

Recomendación
Automatizar únicamente validaciones del formulario
Excluir reCAPTCHA del alcance de automatización
Utilizar mock/stub del captcha en ambientes de testing si está disponible
Cómo Ejecutar el Proyecto
Usando IntelliJ IDEA
Abrir el proyecto
Click derecho sobre cualquier clase de prueba
Click en Run
Usando Maven
mvn test
Clases de Prueba
LoginTest.java
InvalidLoginTest.java
SearchBookTest.java
InvalidSearchTest.java
Notas
Se implementaron Explicit Waits para mejorar la estabilidad.
Se agregaron assertions para validar el comportamiento esperado.
Se configuraron ChromeOptions para evitar popups del navegador durante la ejecución.
Autor

Proyecto de práctica QA Automation