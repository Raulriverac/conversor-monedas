CONVERSOR_MONEDAS_README.txt
==================================================

🌍 Conversor de Monedas Java (Proyecto de Consola) 💰
==================================================

Este es un proyecto de consola desarrollado en Java que utiliza la API ExchangeRate-API para conversiones en tiempo real. Está diseñado con Programación Orientada a Objetos (POO), haciendo uso de encapsulamiento, Records inmutables, manejo de excepciones y persistencia de datos local (JSON).

✨ CARACTERÍSTICAS PRINCIPALES
----------------------------
* Persistencia de Historial: Las conversiones se guardan en un archivo local 'historial.json'.
* Encapsulamiento: Uso de Records inmutables y ConversionException.
* Cobertura: Conversiones bidireccionales entre USD y CLP, MXN, COP, BRL.

📋 REQUISITOS Y DEPENDENCIAS
----------------------------
* Java Development Kit (JDK): Versión 17 o superior.
* Librería JSON: Se requiere el archivo org.json.jar para la lectura/escritura del historial.
* Clave API de ExchangeRate-API.

🗄️ ESTRUCTURA DEL CÓDIGO
----------------------------
* ConversorMonedas.java: Control Principal, menú y lógica de historial.
* HistoryManager.java: Gestión de la persistencia de datos con historial.json.
* APIClient.java: Comunicación HTTP con la API externa.
* ConversionResult.java: Record inmutable (incluye fecha y hora).
* historial.json: Archivo generado por el programa para guardar los datos.

🛠️ CONFIGURACIÓN MANUAL (SIN MAVEN)
--------------------------------------
1.  Descarga el archivo JAR: Obtén el archivo JAR de la librería org.json.
2.  Ubicación: Crea una carpeta 'lib' en la raíz del proyecto y coloca el archivo 'json-*.jar' dentro.
3.  Enlace en IntelliJ: En Project Structure -> Modules -> Dependencies, añade el archivo 'json-*.jar' y establece el Scope en 'Compile'.

▶️ USO DE LA APLICACIÓN
--------------------------
1.  CONFIGURACIÓN: Abre ConversorMonedas.java y reemplaza "TU_CLAVE_API" con tu clave real.
2.  EJECUTAR: Ejecuta el método main() de la clase ConversorMonedas.

OPCIONES DEL MENÚ:
------------------
* 1 - 8: Conversiones bidireccionales de moneda.
* 9: Muestra todas las conversiones guardadas en el historial.
* 0: Guarda el historial en 'historial.json' y cierra el programa.

==================================================
FIN DEL ARCHIVO
