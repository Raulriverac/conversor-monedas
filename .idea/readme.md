CONVERSOR_MONEDAS_README.txt
==================================================

🌍 Conversor de Monedas Java (Proyecto de Consola) 💰
==================================================

Este es un proyecto de consola desarrollado en Java que utiliza la API ExchangeRate-API para realizar conversiones de moneda en tiempo real. El diseño se basa en Programación Orientada a Objetos (POO), utilizando encapsulamiento, modelos de datos inmutables (Records) y manejo de excepciones personalizado.

📋 REQUISITOS DEL SISTEMA
-------------------------
* Java Development Kit (JDK): Versión 17 o superior (Necesario para HttpClient y Record).
* IntelliJ IDEA.
* Librería JSON: Se requiere el archivo org.json.jar para procesar las respuestas de la API.
* Clave API de ExchangeRate-API.

🗄️ ESTRUCTURA DEL CÓDIGO
-------------------------
El código se divide en cuatro archivos Java principales en la carpeta 'src':

1.  ConversorMonedas.java: Control Principal (contiene main(), menú y flujo).
2.  APIClient.java: Gestor de Dependencias (maneja la comunicación HTTP y JSON).
3.  ConversionResult.java: Modelo de Datos (Record inmutable).
4.  ConversionException.java: Manejo de Errores (Excepción personalizada).

🛠️ CONFIGURACIÓN MANUAL DE DEPENDENCIAS (SIN MAVEN)
---------------------------------------------------
Dado que no se utiliza Maven, la librería org.json debe agregarse manualmente:

1.  Descarga el archivo JAR: Obtén el archivo JAR de la librería org.json.
2.  Crea la carpeta 'lib': Crea una nueva carpeta llamada 'lib' en la raíz de tu proyecto (al mismo nivel que 'src').
3.  Mueve el JAR: Coloca el archivo 'json-*.jar' dentro de la carpeta 'lib'.

ENLACE EN INTELLIJ IDEA:
-----------------------
1.  Ve a File -> Project Structure.
2.  Selecciona Modules -> Dependencies.
3.  Haz clic en el botón '+' y selecciona "JARs or directories...".
4.  Navega a la carpeta 'lib' y selecciona el archivo 'json-*.jar'.
5.  Asegúrate de que el Scope (Ámbito) esté configurado como Compile.

▶️ USO DE LA APLICACIÓN
-----------------------
1.  CONFIGURACIÓN: Abre el archivo ConversorMonedas.java y reemplaza "TU_CLAVE_API" con tu clave real.
2.  EJECUTAR: En IntelliJ, ejecuta el método main() de la clase ConversorMonedas.

OPCIONES DE CONVERSIÓN:
----------------------
El menú interactivo ofrece conversiones bidireccionales:
- USD ↔ CLP (Peso Chileno)
- USD ↔ MXN (Peso Mexicano)
- USD ↔ COP (Peso Colombiano)
- USD ↔ BRL (Real Brasileño)

==================================================
FIN DEL ARCHIVO