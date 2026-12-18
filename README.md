# eSportsNav

Práctica de PMDM (2.º DAM): aplicación del equipo de eSports con **dos pantallas** y una única `MainActivity`.

- **Plantilla del equipo**: nombre del equipo, número de integrantes, `LazyColumn` con una tarjeta por jugador, mensaje si la plantilla está vacía, botón «Añadir jugador», eliminar (con confirmación) y editar.
- **Alta de jugador**: formulario con validación que indica qué campo corregir. *Guardar* añade el jugador y vuelve al listado; *Cancelar* o *Atrás* descartan los datos.

Técnicas: Navigation 3 (`NavDisplay`, `entryProvider`, pila `backStack` con rutas `sealed interface Ruta`), un único `EquipoViewModel` compartido con la lista observable, y pantallas que reciben datos y comunican acciones mediante lambdas.
