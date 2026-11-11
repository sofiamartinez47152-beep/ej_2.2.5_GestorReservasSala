# Ejercicio 2.2.5 - Gestor Concurrente de Reservas de una Sala de Lectura
## Contexto del Problema
- Una biblioteca tiene una sala de lectura con diez lugares. Varios puestos de atención, simulados mediante hilos, reciben solicitudes al mismo tiempo. Si cada puesto controla su propia disponibilidad, se aceptan más reservas que lugares existentes.
## Objetivo
- Implementar un Singleton seguro ante concurrencia y proteger las operaciones sobre cupos compartidos.
### Requisitos funcionales:
* Administrar diez lugares para una misma franja horaria.
* Registrar reservas mediante un identificador de socio.
* Rechazar reservas duplicadas o solicitudes cuando no queden lugares.
* Cancelar reservas y recuperar el lugar correspondiente.
* Consultar las reservas activas y los lugares disponibles.
### Restricciones técnicas:
* La creación de la instancia Singleton debe ser segura ante solicitudes concurrentes.
* La comprobación de disponibilidad y el registro de la reserva deben constituir una operación atómica.
* Se deben simular al menos treinta solicitudes concurrentes de socios diferentes.
* Las reservas activas nunca deben superar diez y la disponibilidad nunca debe ser negativa.
* Cancelar una reserva inexistente no debe aumentar los lugares disponibles.
# Salida por Consola
<img width="1120" height="605" alt="image" src="https://github.com/user-attachments/assets/4e046276-6bd1-4d62-945b-a0c12b9604c2" />
<img width="1122" height="356" alt="image" src="https://github.com/user-attachments/assets/d2190083-597e-4a58-ba78-b2eae7e44949" />
