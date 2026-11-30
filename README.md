# ReservaTalleres

Práctica 3 de Desarrollo de Aplicaciones Móviles. App Android en Java para que los alumnos
de una academia puedan reservar plaza en un taller.

## Integrantes

- Said Velásquez
- Javier Jiménez
- Rafa García

## Cómo guardamos los datos

Elegimos la **opción A: SharedPreferences**. Cada pantalla guarda sus datos al pasar a la
siguiente y el resumen los lee todos, así que se mantienen aunque se cierre la app.

## Pantallas

| Pantalla | Clase | Layout | Hecha por |
|---|---|---|---|
| 1. Datos personales | `MainActivity` | `activity_main.xml` | Said |
| 2. Configuración de la reserva | `ReservaActivity` | `activity_reserva.xml` | Javier |
| 3. Resumen y envío | `ResumenActivity` | `activity_resumen.xml` | Rafa |

Said creó el proyecto base y los recursos comunes (colores y lista de talleres).
Rafa se encargó también de las pruebas finales con la app completa.

## Cómo probarla

Abrir la carpeta en Android Studio, esperar a que sincronice Gradle y ejecutar en un emulador.
