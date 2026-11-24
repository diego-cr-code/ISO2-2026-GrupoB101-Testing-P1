# ISO2-2026-GrupoB101-Testing-P1

## ET.02.02 Primer Problema
Se trata de escribir y probar un método que, aceptando dos objetos de tipo fecha/hora (representando el ticket de entrada y el de salida de un aparcamiento), devuelva el coste total de la estancia. En caso de que la fecha de salida sea anterior a la de entrada, o se pasen objetos nulos, se tiene que lanzar una excepción que indique esta situación. Valore la posibilidad de realizar estas comprobaciones a nivel de constructor, usando los métodos que aseguran el encapsulamiento. 

<p>Además, complete lo que se necesite para incluir los siguientes aspectos:</p>

- La interfaz de usuario será en línea de comandos. Desarrolle un componente con clases y métodos específicos para leer datos de teclado y escribir en pantalla.
- Las reglas de negocio estipulan que los primeros 30 minutos son gratuitos. A partir de ahí, se cobra a 0,05 € el minuto, con un tope máximo diario de 20 €.
- Utilice excepciones para controlar el flujo del programa donde sea necesario.
- No acople las clases de la lógica de dominio con la interfaz de usuario.
