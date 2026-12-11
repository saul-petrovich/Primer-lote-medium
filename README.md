# Primer-lote-medium


# Ejercicio 51: Add Two Numbers

## Idea del algoritmo

El problema da dos listas enlazadas que representan dos numeros
enteros no negativos, con los digitos guardados al reves: el primer
nodo es el digito de las unidades. Hay que sumar los dos numeros y
devolver el resultado como otra lista enlazada, tambien con los
digitos al reves.

Como el primer nodo de cada lista es el digito de las unidades, se
puede sumar como en el cuaderno, empezando por ahi y con acarreo.
Mi solucion recorre las dos listas al mismo tiempo:

1. Creo un nodo inicial auxiliar y una variable ultimo que apunta al
   ultimo nodo de la lista resultado. Empiezo con un acarreo de 0.
2. Repito mientras alguna de las dos listas tenga nodos o quede
   acarreo.
3. En cada vuelta calculo la suma empezando con el acarreo. Si l1
   todavia tiene un nodo, le sumo su digito y avanzo l1. Si l2
   todavia tiene un nodo, le sumo su digito y avanzo l2. Si una lista
   ya se termino, su digito cuenta como 0.
4. El digito que escribo es el residuo de dividir la suma entre 10, y
   el nuevo acarreo es el resultado de dividirla entre 10. Con el
   digito creo un nodo nuevo y lo agrego al final de la lista
   resultado.
5. Al terminar, devuelvo el nodo que le sigue al nodo inicial
   auxiliar, que es el primer nodo real. El nodo auxiliar se usa para
   que todos los nodos se agreguen de la misma forma.

No convierto las listas a numeros porque pueden tener hasta 100
digitos y no caben en un int ni en un long.

Con `[2,4,3]` y `[5,6,4]`: 2 + 5 = 7, luego 4 + 6 = 10 se escribe 0 y
llevo 1, y por ultimo 3 + 4 + 1 = 8. El resultado es `[7,0,8]`, que
representa el 807.

## Evidencia

![Evidencia Add Two Numbers](img/capturas/ejercicio-51.png)




# Ejercicio 52: Longest Substring Without Repeating Characters

## Idea del algoritmo

El problema pide encontrar la longitud del substring (un pedazo
continuo del texto) mas largo que no tenga caracteres repetidos.

Mi solucion prueba cada posicion del texto como inicio de un substring
y lo va alargando hasta que aparece un caracter repetido:

1. Empiezo con una variable maximo igual a 0.
2. Con un ciclo elijo cada posicion i como inicio del substring.
3. Para cada inicio creo un arreglo de booleanos llamado visto, con
   una casilla por caracter y todas en false. Ahi anoto que
   caracteres ya aparecieron en el substring actual.
4. Pongo una variable j en i y avanzo mientras j este dentro del texto
   y el caracter de la posicion j no este marcado como visto. En cada
   paso lo marco como visto.
5. Cuando el ciclo se detiene, el substring sin repetidos va de i a
   j - 1 y su longitud es j - i. Si es mayor que maximo, actualizo
   maximo.
6. Al terminar con todos los inicios, devuelvo maximo.

Un caracter se usa como posicion del arreglo gracias a su codigo
numerico. El arreglo tiene 256 casillas, que alcanzan para todos los
caracteres ASCII.

Con `pwwkew`: desde la posicion 0 se forma `pw` (longitud 2), desde la
posicion 1 solo `w`, y desde la posicion 2 se forma `wke` (longitud 3).
El mayor es 3.

## Evidencia

![Evidencia Longest Substring](img/capturas/ejercicio-52.png)




# Ejercicio 53: Longest Palindromic Substring

## Idea del algoritmo

El problema pide encontrar el substring (un pedazo continuo del texto)
mas largo que sea un palindromo, es decir, que se lea igual de
izquierda a derecha que de derecha a izquierda.

Mi solucion prueba todos los substrings posibles y se queda con el
palindromo mas largo:

1. Guardo dos variables: inicioMejor y largoMejor, que indican donde
   empieza y cuanto mide el mejor palindromo encontrado. Empiezan en 0
   y 1, porque cualquier caracter solo ya es un palindromo.
2. Con el ciclo externo elijo el inicio i del substring y con el ciclo
   interno elijo su final j, que va de i hasta el final del texto.
3. Para revisar si el substring de i a j es palindromo, pongo un
   indice a en i y otro indice b en j, y los acerco hacia el centro
   mientras los caracteres sean iguales.
4. Si los indices se encontraron, todos los caracteres coincidieron y
   es palindromo. Si ademas es mas largo que largoMejor, actualizo
   inicioMejor y largoMejor.
5. Al terminar, devuelvo el substring que empieza en inicioMejor y
   mide largoMejor.

Solo actualizo cuando el nuevo palindromo es estrictamente mas largo,
asi que si hay varios de la misma longitud me quedo con el primero.

Con `babad`: `bab` mide 3 y aparece primero, `aba` tambien mide 3 pero
no es mas largo, por eso el resultado es `bab`.

## Evidencia

![Evidencia Longest Palindromic Substring](img/capturas/ejercicio-53.png)




# Ejercicio 54: Zigzag Conversion

## Idea del algoritmo

El problema pide escribir un texto en forma de zigzag sobre un numero
dado de filas, y despues leerlo fila por fila, de arriba hacia abajo y
de izquierda a derecha.

Mi solucion simula el zigzag: voy recorriendo el texto y coloco cada
caracter en la fila que le toca, sin dibujar la cuadricula:

1. Si numRows es 1, el zigzag no existe y devuelvo el texto igual.
2. Creo un arreglo con un StringBuilder por cada fila, y una variable
   fila que indica en que fila estoy. Empiezo en la fila 0.
3. Una variable direccion indica hacia donde me muevo: 1 es bajar y
   -1 es subir.
4. Para cada caracter del texto, lo agrego a la fila actual. Despues,
   si estoy en la primera fila, la direccion pasa a ser bajar, y si
   estoy en la ultima, la direccion pasa a ser subir.
5. Muevo la variable fila sumandole la direccion.
6. Al terminar con todos los caracteres, uno las filas de la primera a
   la ultima en un solo texto y lo devuelvo.

El caso de numRows igual a 1 se revisa aparte porque con una sola
fila la primera y la ultima son la misma, y la variable fila se
saldria del arreglo.

Con `PAYPALISHIRING` y 3 filas: la fila 0 queda con `PAHN`, la fila 1
con `APLSIIG` y la fila 2 con `YIR`. Al unirlas sale `PAHNAPLSIIGYIR`.

## Clases utilizadas

- StringBuilder (java.lang): es una clase que sirve para construir un
  texto agregandole caracteres sin crear una copia nueva cada vez. La
  use porque necesitaba ir agregando caracteres a cada fila, y con un
  String normal cada suma crearia un texto nuevo completo. Use su
  metodo append() para agregar un caracter o un texto al final y
  toString() para convertirlo a un String normal al final.

## Evidencia

![Evidencia Zigzag Conversion](img/capturas/ejercicio-54.png)
![Evidencia Zigzag Conversion](img/capturas/ejercici0-54.png)



# Ejercicio 55: Reverse Integer

## Idea del algoritmo

El problema pide invertir los digitos de un numero entero de 32 bits
con signo. Si el resultado se sale del rango de un int, hay que
devolver 0. Ademas, el problema no permite usar numeros de 64 bits
(long).

Mi solucion saca los digitos del numero uno por uno, empezando por el
ultimo, y los va agregando al final de un resultado:

1. Empiezo con una variable resultado igual a 0.
2. Repito mientras x sea distinto de 0.
3. En cada vuelta saco el ultimo digito de x, que es el residuo de
   dividir x entre 10, y lo guardo en la variable digito. En Java, si
   x es negativo, el residuo tambien es negativo, asi que el signo se
   conserva solo.
4. Antes de agregar el digito, reviso si el resultado se saldria del
   rango. Agregar un digito significa calcular resultado * 10 + digito,
   y eso se sale de rango en estos casos:
   - Si resultado ya es mayor que el maximo de un int dividido entre
     10, al multiplicarlo por 10 se pasaria.
   - Si resultado es justo igual a ese valor, el digito no puede ser
     mayor que 7, que es el ultimo digito del maximo (2147483647).
   - Lo mismo del lado negativo: el digito no puede ser menor que -8,
     que es el ultimo digito del minimo (-2147483648).
   En cualquiera de esos casos devuelvo 0.
5. Si no hay problema, calculo resultado * 10 + digito y le quito el
   ultimo digito a x dividiendolo entre 10.
6. Cuando x llega a 0, devuelvo resultado.

La revision se hace antes de multiplicar porque no se puede usar un
long para calcular el resultado completo y ver despues si se paso. En
un int, una multiplicacion que se pasa del rango no marca error: el
numero da la vuelta y queda con un valor incorrecto.

Con `x = 120`: salen los digitos 0, 2 y 1, y el resultado crece 0, 2
y 21. Los ceros del final desaparecen solos.

## Clases utilizadas

- Integer (java.lang): es la clase de Java que representa a los
  numeros enteros. Use sus constantes Integer.MAX_VALUE e
  Integer.MIN_VALUE, que guardan el numero mas grande (2147483647) y el
  mas pequeno (-2147483648) que caben en un int, para revisar si el
  resultado se saldria del rango.

## Evidencia

![Evidencia Reverse Integer](img/capturas/ejercicio-55.png)




# Ejercicio 56: String to Integer (atoi)

## Idea del algoritmo

El problema pide convertir un texto en un numero entero de 32 bits con
signo, siguiendo cuatro reglas: ignorar los espacios del principio,
leer el signo si lo hay, leer los digitos hasta encontrar algo que no
sea un digito, y si el numero se sale del rango de un int, dejarlo en
el limite mas cercano. No se puede usar ninguna funcion de Java que
convierta texto a numero, asi que la conversion se hace a mano.

Mi solucion sigue las reglas en orden, con una variable i que indica
en que posicion del texto voy:

1. Espacios: mientras el caracter en la posicion i sea un espacio,
   avanzo i.
2. Signo: si el caracter en i es '-' o '+', lo leo y avanzo i. Guardo
   el signo en una variable signo, que vale -1 si fue '-' y 1 en
   cualquier otro caso.
3. Digitos: mientras i este dentro del texto y el caracter en i sea un
   digito, lo convierto a numero restandole el caracter '0' (asi '7'
   da 7) y lo agrego al final del resultado con la cuenta
   resultado * 10 + digito. Los ceros del principio no afectan, porque
   0 * 10 + 0 sigue siendo 0.
4. Rango: antes de agregar cada digito reviso si el resultado se
   saldria del maximo de un int (2147483647). Pasa si resultado ya es
   mayor que ese maximo dividido entre 10, o si es justo igual y el
   digito es mayor que 7. En ese caso devuelvo el limite que
   corresponde: el maximo si el signo es positivo y el minimo
   (-2147483648) si es negativo.
5. Al terminar, devuelvo signo * resultado.

Si no se leyo ningun digito, resultado se queda en 0 y se devuelve 0.
El resultado se calcula siempre en positivo, y el signo se aplica hasta
el final. Como el minimo (-2147483648) tiene un digito final de 8 y el
maximo de 7, si se pasa del limite con signo negativo el resultado
correcto es el minimo.

La revision del rango se hace antes de multiplicar porque en un int una
multiplicacion que se pasa no marca error: el numero da la vuelta y
queda con un valor incorrecto.

Con ` -042`: se ignoran los espacios, se lee el signo -, se leen los
digitos 0, 4 y 2 (el resultado crece 0, 4 y 42) y se devuelve -42. Con
`words and 987`: el primer caracter no es espacio, signo ni digito, no
se lee nada y se devuelve 0.

## Clases utilizadas

- Integer (java.lang): es la clase de Java que representa a los
  numeros enteros. Use sus constantes Integer.MAX_VALUE e
  Integer.MIN_VALUE, que guardan el numero mas grande (2147483647) y el
  mas pequeno (-2147483648) que caben en un int, para revisar el rango
  y para devolver los limites. No use Integer.parseInt porque el
  problema lo prohibe.

## Evidencia

![Evidencia String to Integer](img/capturas/ejercicio-56.png)
![Evidencia String to Integer](img/capturas/ejercici0-56.png)



# Ejercicio 57: Container With Most Water

## Idea del algoritmo

El problema da un arreglo con las alturas de varias lineas verticales
y pide encontrar dos lineas que, junto con el eje x, formen un
recipiente que guarde la mayor cantidad de agua posible.

El agua que guarda un recipiente es su area: el ancho (la distancia
entre las dos lineas) por el alto (la altura de la linea mas baja de
las dos, porque el agua se derramaria por ese lado).

Mi primera idea fue probar todas las parejas de lineas, pero con hasta
100,000 lineas hace demasiadas comparaciones y LeetCode marca Time
Limit Exceeded. Por eso uso dos indices, uno en cada extremo del
arreglo, y los voy acercando:

1. Pongo un indice izquierda en la posicion 0 y un indice derecha en
   la ultima posicion. Empiezo con una variable maximo igual a 0.
2. Repito mientras izquierda sea menor que derecha.
3. Calculo el area del recipiente formado por las dos lineas: el alto
   es la menor de las dos alturas y el ancho es derecha - izquierda.
   Si el area es mayor que maximo, actualizo maximo.
4. Muevo el indice de la linea mas baja: si la linea de la izquierda
   es mas baja, avanzo izquierda, y si no, retrocedo derecha.
5. Cuando los indices se encuentran, devuelvo maximo.

Muevo la linea mas baja porque con ella el alto del recipiente nunca
puede superar su altura, y si me quedara con ella y moviera la otra,
el ancho solo seria menor. Asi que cualquier recipiente que use esa
linea con las lineas que quedan entre los dos indices tendria menos
area o igual que el que ya calcule. Moverla no me hace perder el mejor
recipiente.

Con `[1,8,6,2,5,4,8,3,7]`: empiezo con las lineas de altura 1 y 7 (area
8), muevo la de altura 1, luego comparo 8 y 7 (area 49), que es el
mayor que se encuentra.

## Evidencia

![Evidencia Container With Most Water](img/capturas/ejercicio-57.png)
![Evidencia Container With Most Water](img/capturas/ejercici0-57.png)



# Ejercicio 58: Integer to Roman

## Idea del algoritmo

El problema pide convertir un numero entero entre 1 y 3999 en un
numero romano. Los simbolos se escriben de mayor a menor, y hay seis
formas con resta (4, 9, 40, 90, 400 y 900) que se escriben con dos
simbolos, como IV para el 4.

Mi solucion va quitando del numero el valor mas grande que quepa, y
escribe su simbolo, hasta llegar a 0:

1. Guardo en un arreglo valores todos los valores que se pueden
   escribir, de mayor a menor, incluyendo las formas con resta:
   1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4 y 1. En otro
   arreglo simbolos guardo, en el mismo orden, el texto de cada uno:
   M, CM, D, CD, C, XC, L, XL, X, IX, V, IV e I.
2. Con un ciclo recorro los valores, del mas grande al mas pequeno.
3. Para cada valor, mientras num sea mayor o igual que ese valor,
   agrego su simbolo al resultado y le resto el valor a num.
4. Cuando termino de recorrer todos los valores, num llega a 0 y
   devuelvo el resultado.

Las formas con resta estan en la lista como si fueran un valor mas.
Asi no hace falta ninguna regla especial: por ejemplo, un 4 se escribe
IV porque 4 esta en la lista antes que 1, y se usa antes de que el
programa intente escribir IIII.

Con `1994`: cabe 1000 (M) y quedan 994, cabe 900 (CM) y quedan 94, cabe
90 (XC) y quedan 4, cabe 4 (IV) y queda 0. El resultado es `MCMXCIV`.

## Clases utilizadas

- StringBuilder (java.lang): es una clase que sirve para construir un
  texto agregandole partes sin crear una copia nueva cada vez. La use
  porque el resultado se arma agregando simbolos uno por uno. Use su
  metodo append() para agregar un simbolo al final y toString() para
  convertir el resultado a un String normal al terminar.

## Evidencia

![Evidencia Integer to Roman](img/capturas/ejercicio-58.png)




# Ejercicio 59: 3Sum

## Idea del algoritmo

El problema pide encontrar todos los grupos de tres numeros del
arreglo que sumen 0, sin repetir grupos.

Mi primera idea fue probar todos los grupos de tres posiciones con tres
ciclos, pero con hasta 3000 numeros eso hace miles de millones de
comparaciones y LeetCode marca Time Limit Exceeded. Por eso primero
ordeno el arreglo y despues, para cada numero, busco los otros dos con
dos indices que se acercan:

1. Ordeno el arreglo de menor a mayor y creo una lista vacia llamada
   resultado.
2. Con un ciclo elijo el primer numero del grupo, en la posicion i.
   Si es igual al numero de la posicion anterior, lo salto, porque
   daria los mismos grupos que ya encontre.
3. Pongo un indice izquierda en i + 1 y un indice derecha en la ultima
   posicion. Repito mientras izquierda sea menor que derecha.
4. Calculo la suma de los tres numeros: el de i, el de izquierda y el
   de derecha.
5. Si la suma es 0, agrego el grupo al resultado y acerco los dos
   indices. Despues sigo avanzando izquierda mientras apunte a un
   numero igual al anterior, y retrocediendo derecha mientras apunte
   a uno igual al siguiente, para no repetir grupos.
6. Si la suma es menor que 0, avanzo izquierda para que la suma
   aumente, porque el arreglo esta ordenado y el siguiente numero es
   mayor. Si la suma es mayor que 0, retrocedo derecha para que la
   suma disminuya.
7. Al terminar, devuelvo resultado.

Ordenar sirve para dos cosas: los numeros repetidos quedan juntos y es
facil saltarlos, y se sabe hacia donde mover los indices segun si la
suma es muy chica o muy grande.

Con `[-1,0,1,2,-1,-4]`: ordenado queda `[-4,-1,-1,0,1,2]`. Con i en el
primer -1 se encuentra `[-1,-1,2]` y luego `[-1,0,1]`. El segundo -1 se
salta porque es igual al anterior.

## Clases utilizadas

- List y ArrayList (java.util): List es una interfaz de Java que
  describe una lista ordenada de elementos, y ArrayList es la clase que
  la implementa con un arreglo que crece solo. Las use porque el
  problema pide devolver una lista de listas y no sabia de antemano
  cuantos grupos habria. Use el metodo add() para agregar un elemento
  al final.
- Arrays (java.util): es una clase con herramientas para trabajar con
  arreglos. Use sort() para ordenar el arreglo de menor a mayor y
  asList() para convertir los tres numeros de un grupo en una lista.

## Evidencia

![Evidencia 3Sum](img/capturas/ejercicio-59.png)
![Evidencia 3Sum](img/capturas/ejercici0-59.png)



# Ejercicio 60: 3Sum Closest

## Idea del algoritmo

El problema pide encontrar tres numeros del arreglo, en posiciones
distintas, cuya suma sea la mas cercana a un numero dado (target), y
devolver esa suma.

Mi solucion prueba todos los grupos de tres numeros y se queda con el
que quede mas cerca del target:

1. Guardo en la variable mejorSuma la suma de los tres primeros
   numeros del arreglo, como punto de partida.
2. Con el primer ciclo elijo el primer numero, en la posicion i.
3. Con el segundo ciclo elijo el segundo numero, en la posicion j, que
   empieza en i + 1.
4. Con el tercer ciclo elijo el tercer numero, en la posicion k, que
   empieza en j + 1.
5. Para cada grupo calculo su suma. Si la distancia entre esa suma y
   el target es menor que la distancia entre mejorSuma y el target,
   guardo esta suma como la nueva mejorSuma.
6. Al terminar con todos los grupos, devuelvo mejorSuma.

Como j empieza en i + 1 y k empieza en j + 1, las tres posiciones
siempre son distintas y cada grupo se revisa una sola vez.

La distancia entre dos numeros es el valor absoluto de su resta. Asi
no importa si la suma se paso del target o se quedo corta.

Con `[-1,2,1,-4]` y target 1: la suma -1 + 2 + 1 = 2 esta a distancia
1 del target, y las demas sumas (-3, -4 y -1) estan mas lejos. Por eso
el resultado es 2.

## Clases utilizadas

- Math (java.lang): es una clase de Java con herramientas para hacer
  operaciones matematicas. Use su metodo abs(), que devuelve el valor
  absoluto de un numero, es decir, el numero sin su signo negativo.
  Lo use para calcular la distancia entre una suma y el target sin
  importar si la suma queda por arriba o por abajo.

## Evidencia

![Evidencia 3Sum Closest](img/capturas/ejercicio-60.png)
