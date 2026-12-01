# Pruebas obligatorias de ReservaTalleres

Fecha: 1 de diciembre de 2026.

Responsable: Rafael Garcia.

Pruebas realizadas manualmente en el emulador Pixel 7, con las tres pantallas integradas.

| Prueba | Resultado esperado | Resultado |
|---|---|---|
| Primera pantalla con nombre vacío | Mostrar error | OK |
| Correo con formato incorrecto | Impedir continuar | OK |
| Teléfono vacío | Impedir continuar | OK |
| Datos personales correctos | Abrir segunda actividad | OK |
| No seleccionar taller | Impedir avanzar | OK |
| No seleccionar modalidad | Impedir avanzar | OK |
| Plazas fuera del rango | Mostrar error | OK |
| No aceptar condiciones | Impedir avanzar | OK |
| Reserva correctamente configurada | Abrir tercera actividad | OK |
| Consultar resumen | Mostrar datos de ambas actividades | OK |
| Volver a la segunda actividad | Conservar información | OK |
| Modificar datos y revisar | Mostrar valores actualizados | OK |
| Pulsar Enviar reserva | Mostrar Toast de confirmación | OK |
| Pulsar Limpiar | Restablecer controles correspondientes | OK |
| Cerrar la app y volver a abrirla | Los datos siguen guardados (SharedPreferences) | OK |

## Comprobaciones realizadas

- En plazas se probaron el campo vacío, 0 y 11. En los tres casos se mostró el error y se impidió avanzar.
- Se comprobó el resumen con los datos personales, las preferencias de comunicación y todos los datos de la reserva.
- Se modificaron la modalidad, las plazas, los servicios adicionales, la fecha y la hora. Al pulsar Anterior y volver con Continuar se conservaron los cambios.
- También se modificaron el teléfono y las preferencias de comunicación. Al revisar de nuevo, el resumen mostró los valores actualizados.
- Se comprobó Limpiar en ambas pantallas. Los campos y las selecciones se restablecieron; en la reserva, la fecha y la hora volvieron a las actuales del emulador.
- Se guardó otra reserva completa y se comprobó que los datos se conservaban al cerrar y volver a abrir la app.

No se detectaron fallos durante estas pruebas.
