# Práctica: Estructuras No Lineales - 

## Autor
- Nombre: Kelly Valeria Guaman Leon
- Carrera/Curso: Estructura de Datos


##  Nombre de la práctica - Fecha
- Práctica: Estructuras no lineakes
- Fecha: 05/01/2026

## Descripción
Se creo un árbol binario de búsqueda (IntTree) con inserción recursiva.
Se implemento tres recorridos clásicos: preorden, inorden y posorden.
Se cambio el cálculo del tamaño del árbol de O(n) (recursivo) a O(1) usando un contador que se actualiza en cada inserción.

## Evidencias
### Captura 1
![alt text](image.png)

### Captura 2 
![alt text](image-1.png)

## Práctica de Árboles 
– Practica:  Implementación Genéricos uso de interfaces Comparable
- Fecha: 06/01/2026
## Descripcion
El método search(T value) inicia la búsqueda desde la raíz del árbol.
Internamente llama a searchRecursive, que:
Caso base: si el nodo actual es null, significa que el valor no está en el árbol retorna null.
Comparación: usa compareTo para comparar el valor buscado con el valor del nodo actual.
Si son iguales retorna el valor encontrado.
Si el valor buscado es menor continúa la búsqueda en el subárbol izquierdo.
Si es mayor continúa en el subárbol derecho.

## Evidencias
### Captura 1 codigo fuente 
![alt text](image-4.png)

### Captura 2 
![alt text](src/assets/image3.png)

## Práctica de Graphs
– Practica:  Implementaciones obligatorias
Implementación con objetos String
- Fecha: 08/01/2026
## Descripcion
En estecódigo, se desarrolla un grafo no dirigido en Java empleando un mapa de adyacencia, en el que cada nodo (Node) actúa como un vértice y se guarda con la lista de sus adyacentes; la clase Graph facilita la inserción de nodos, la creación de aristas bidireccionales, la impresión de la estructura total del grafo y la obtención de los vecinos de un nodo en particular.  Por otro lado, la clase App genera un ejemplo práctico utilizando los nodos A, B, C y D, los cuales se enlazan entre ellos, y se visualizan tanto las conexiones generales como los nodos que están directamente conectados a A.

## Evidencias
### Captura 1 codigo fuente 
![alt text](src/assets/image4.png)

### Captura 2 
![alt text](src/assets/image5.png)