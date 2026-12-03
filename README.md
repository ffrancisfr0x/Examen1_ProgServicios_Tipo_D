# EXAMEN TIPO D
## Ejercicio 1
- Clase `Comprador`: Implementa `Runnable` para simular el proceso de compra en un entorno multi-hilo. Además de implementar `Random` para generar el número de entradas que crearían.
- Clase `Taquilla`: Incluye una variable `entradas` con el número de entradas disponibles. Esta clase se encarga del método `comprarEntradas`.
- Clase `Main`: La clase principal que crea las instancias de `Comprador` y `Taquilla` y ejecuta el proceso de compra en hilos separados.

## Ejercicio 2
- Clase `MostradorPedidos`: Implementa un mostrador para gestionar los pedidos de los clientes.
- Clase `OperarioAlmacen`: Encargado de preparar los pedidos cada cierto tiempo gracias a `Random` y `Thread.sleep`.
- Clase `RecepcionPedidos`: Encargado de enviar los pedidos con el método `recibirPedido`

## Ejercicio 3
- Clase `ClienteUDP`: Implementa un cliente UDP para enviar votos al servidor.
- Clase `ServidorUDP`: Implementa un servidor UDP que recibe votos y mantiene un conteo de los mismos.