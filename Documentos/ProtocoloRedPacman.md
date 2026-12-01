# Descripción del Protocolo de Red
## Para *Pacman en Red*

Realizado por Daniel López-Echazarreta Salceda.  
Estudiante del grado de Ingeniería Informática de la Universidad de La Rioja.

## Descripción general
Se utiliza una arquitectura Cliente - Servidor.

En esta el Cliente envía comandos al servidor, que pueden tener, o no tener, argumentos, y el servidor se limita únicamente a ejecutar dichos comandos, si se puede, y entregarle al cliente la respuesta adecuada a cada comando envíado en cada momento.

Para ser lo más eficientes posibles, el protocolo se ha definido sobre bytes, es decir, a algunos bytes concretos se les ha dado un significado concreto, para así poder interpretar los mensajes rápidamente y evitar tener que enviar largas cadenas de texto.

De este modo, cada comando y respuesta vienen identificados por su código, que es un único byte, seguido de la información adicional a enviar si la hubiera.

## Elementos genéricos y valores asignados

### Direcciones
  - **ARRIBA** := 30
  - **ABAJO** := 31
  - **DERECHA** := 32
  - **IZQUIERDA** := 33  

### Elementos estáticos
  - **PARED** := 40
  - **VACIO** := 41
  - **PUNTO** := 42

### Elementos Avanzables
  - **ANFITRION** := 50  
  - **INVITADO** := 51  
  - **FANTASMA** := 52    

### Estado Sala
  (Se reutiliza las constantes de **ANFITRION** e **INVITADO**)
  - **ANFITRION** := 50  
  - **INVITADO** := 51  

  - **NO_PRESENTE** := 72
  - **PRESENTE** := 73
  - **PREPARADO** := 74

  - **CANCELADA** := 70
  - **ACTIVA** := 71

### Estado Partida
  - **PARTIDA_ACTIVA** := 54
  - **PARTIDA_FINALIZADA** := 55


## Comandos del cliente

**OBTENER_SALAS** := 1  
No tiene argumentos.
Una vez enviado, el Servidor, si puede, crea una sala abierta y sin iniciar en la que el usuario que la ha creado es el anfitrión.

Solo se puede enviar cuando el usuario no se encuentra en ninguna sala.

No funcionará cuando ya se haya alcanzado el límite de salas abiertas, ya exista una sala en la que es anfitrión, o el usuario se encuentre ya en una sala.

**OBTENER_SALAS** := 2  
No tiene parámetros.
Una vez enviado el Servidor intentará responder con una lista de las salas disponibles en el momento de consulta.

No funcionará si el usuario se encuentra ya en una sala.

**UNIRSE_A_SALA** := 3  
Cuenta con 2 parámetros que sirven para identificar la sala.

El primero será la dirección IPv4 del anfitrión de la sala, y el segundo su puerto. Estos 2 datos conforman la clave de una sala, puesto que no podrá haber 2 usuarios con misma dirección y puerto conectados al servidor.

No funcionará si la sala no existe o si esta está cerrada. Tampoco funcionará si el usuario se encuentra ya en una sala.

Su modo de uso es que el cliente consulte previamente las salas disponibles, y escoga una de ellas a las que unirse.

**CANCELAR_SALA** := 4  
No tiene parámetros.
Al recibirlo el Servidor expulsará el otro usuario de la sala, si lo hay, la cerrará y la eliminará de entre las salas disponibles, regresando así el usuario a un estado sin sala.

No funcionará si la partida ya ha empezado o si el usuario no cuenta con sala.

**COMANDO_ACTUALIZAR_SALA** := 15  
No tiene parámetros
El Servidor responderá con una secuencia de bytes que describe el estado de la sala en el momento de consulta. Únicamente al recibir este comando el servidor actualizará su estado interno, si es necesario.

No funcionará si el usuario no se encuentra en una sala o si se encuentra ya en una partida.

**PREPARADO** := 5  
No tiene parámetros.
Indica al servidor que el usuario en espera está preparado para empezar la partida.

No funcionará si el jugador no se encuentra en una sala o si la partida ha empezado ya.

**MOVER** := 6  
Tiene un único parámetro, la dirección a la que se girará el jugador.
Esta dirección viene representada por uno de los bytes previamente especificados.

**OBTENER_MAPA_PARTIDA** := 7  
No tiene parámetros.
El Servidor responderá con una representación del mapa de la partida en el momento de consulta.

No funcionará si el usuari no se encuentra en una partida.

**OBTENER_ESTADO_PARTIDA** := 8  
No tiene parámetros.
El Servidor responderá con una representación del estado de la partida en el momento de consulta.

No funcionará si el usuari no se encuentra en una partida.

## Respuestas del servidor
**OK** := 10  
Respuesta genérica sin argumentos.
Sirve para confirmar que un comando se ha podido ejecutar correctamente.
Este se envía cuando se recibe un comando que no es una consulta y se ejecuta exitosamente.

**ERROR** := 11  
Respuesta genérica sin argumentos.
Se envía siempre que se incumpla alguna de las precondiciones de los comandos. Indica que el comando no era válido y que no se ha efectuado.

**MAPA_PARTIDA** := 12  
Respuesta que se envía como resultado exitoso de una consulta de mapa, es decir, se envía tras recibir un comando **OBTENER_MAPA_PARTIDA**.

Sigue el siguiente formato:
  * El primer byte será el nº de filas del mapa.
  * El segundo byte será el nº de columnas del mapa.
  * El resto de los bytes, que serán tantos como multiplicar el nº de filas y columnas, será uno de los 3 elementos estáticos, representado por sus correspondientes bytes especificados previamente.

**ESTADO_PARTIDA** := 13  
Respuesta que se envía como resultado exitoso de una consulta de partida, es decir, se envía tras recibir un comando **OBTENER_MAPA_ESTADO_PARTIDA**.

El primer byte indica si la partida está activa o finalizada según la representación previamente expuesta.

Seguido, viene una secuencia de fantasmas y jugadores, en cualquier orden. Se identifica que es según su código, expuesto previamente.

En cualquiera de ellos, el siguiente byte será su fila actual, y el siguiente su columna actual. Si es un jugador, además se indicará primero su número de vidas actuales y por último su puntuación actual.

**SALAS_ABIERTAS** := 14  
Respuesta que se envía como resultado exitoso de una consulta de salas, es decir, se envía tras recibir un comando **OBTENER_SALAS**.

El primer byte representa el nº de salas disponibles.
Seguido viene una lista de salas, tantas como se hayan indicado en el byte anterior.

Cada sala son 6 bytes, los cuatro primeros serán la dirección IPv4 del usuario anfitrión, y los 2 siguientes serán el puerto del anfitrión.

**ACTUALIZAR_SALA** := 16  
Respuesta que se envía como resultado exitoso de una consulta de estado de sala, es decir, se envía tras recibir un comando **COMANDO_ACTUALIZAR_SALA**.

El primer byte indicará si la sala está cancelada o está activa, según la representación expuesta anteriormente.

Seguido, aparecerá el anfitrión y el invitado, en cualquier orden, identificado por su código. Seguido de este código aparecerá un byte que exponga si el jugador está no presente, presente o preparado.