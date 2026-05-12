# Parcial Ciclo de vida de desarrollo de software segundo tercio


### Una importante empresa del sector de ventas ha decidido trabajar con un proveedor

de pagos externo llamado ECICredit por lo tanto, ha decidido contratarlo para que
sea el ingeniero de software que aplique este MVP de la primera versión.
El proceso de pago es el siguiente:
Un usuario ingresa la información necesaria de la compra, agregando los productos
de su interés, si los campos no cumplen con las restricciones la solicitud queda
declinada, por el contrario si pasa la primera validación el proceso lo deja aprobado
y guarda el Pago con toda la información necesaria y su estado.
El usuario una vez tiene registrado su pago puede consultarlo por el identificador del
usuario para que el pueda ver sus pagos acreditados.

### Criterios de Aceptación y Restricciones:

● Es Necesario pedirle al usuario la información del detalle del pago como los
artículos que está comprando junto a su valor unitario y la cantidad de ese
artículo y la fecha de compra.

● El valor total de la transacción es el valor de todos los artículos sumados, si
no coincide debe generar una excepción informativa al usuario.

● El usuario al finalizar el pago desea saber toda la información de la orden
relacionado con el monto total, su número de transacción, junto a la
respuesta obtenida, en caso de error, debe adjuntar a la data transaccional el
mensaje de respuesta de la solicitud y el estatus de declinado o aprobado.

● El usuario necesita ingresar las fechas en formato DD-MM-YYYY


La estructura del proyecto:
![image](https://github.com/user-attachments/assets/56a799a1-5b0b-429a-bc91-a20726eed527)
![image](https://github.com/user-attachments/assets/57dd8967-3dad-4e10-9c9c-8ab85935ac8f)

implementacion CD
![image](https://github.com/user-attachments/assets/40ff3c5c-451a-4199-a1da-90da2d5416ae)
![image](https://github.com/user-attachments/assets/763337b8-2745-496a-9a95-04b52fc4f70e)




recuperacion: 
![image](https://github.com/user-attachments/assets/567afd2b-d17b-43eb-bb9c-bfe8ad761686)

![image](https://github.com/user-attachments/assets/e892f97d-ae07-49b7-be1a-554f5aaf9ba3)

Para la parte de las pruebas se uso jacoco agregando el plugin y especificando un porcentaje minimo del 80% para cubrimiento, ademas se decidio excluir la clase main ya que probarla era un poco innecesario:

![image](https://github.com/user-attachments/assets/2467085d-52af-4ab6-a8cb-0ce81772c6d0)

Las pruebas se hicieron con JUnit y se organizaron de la siguiente forma:

![image](https://github.com/user-attachments/assets/d69b964c-0ff2-4981-b6be-a08ba1ed9647)

En total se hicieron 12 pruebas que alcanzaron para un porcentaje de cubrimiento del 100%:

![image](https://github.com/user-attachments/assets/08063179-a48c-4210-be56-b256f3a566f4)

![image](https://github.com/user-attachments/assets/be9e816e-92e4-409c-a6f0-8688adab6432)








