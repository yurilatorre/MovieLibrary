# Alumna : Yuriani Zaray Latorre Osman
# Grupo : E193
# Materia : Apps Moviles

# MovieLibrary

Desde la Aplicación de Android Studio cree una aplicacion que sirve para llevar un registro
personal de películas y series que he visto, estoy viendo o quiero ver.

## Tecnologías

- Kotlin
- Room (base de datos local)
- LiveData y ViewModel
- Navigation Component y Safe Args
- ViewBinding

## Estructura del proyecto

El proyecto está organizado en capas siguiendo MVVM:

- model: la clase Movie con los datos de cada película
- db: la base de datos con Room (Entity, DAO, Database)
- repository: MovieRepository que conecta el ViewModel con Room
- viewmodel: MovieViewModel que maneja la lógica
- ui: los tres fragments (lista, detalle, editar)

## Funcionalidades

- Ver la lista de películas y series
- Agregar, editar y eliminar
- Marcar como Vista, En curso o Pendiente
- Diferenciar entre Película y Serie

## Reflexión

### ViewModel
Es el que guarda los datos que la pantalla necesita. Si rotas el
celular los datos no se pierden porque el ViewModel sigue vivo.

### LiveData
Cuando los datos cambian en la base de datos, la pantalla se
actualiza sola. No toca hacerlo manualmente.

### Repository
Es el intermediario. El ViewModel le pide los datos al Repository
y este va a buscarlos a Room. Así el ViewModel no toca la base
de datos directamente.

### Navigation Component, NavController y Safe Args
Navigation Component maneja las pantallas con un archivo
nav_graph.xml. NavController navega entre ellas. Primero pasé
los datos con Bundle manual y luego migré a Safe Args que es
más seguro porque verifica los tipos de datos.

### Room
- Entity: es la tabla de películas
- DAO: tiene los métodos para leer, guardar, editar y borrar
- Database: la clase que une todo y crea la base de datos

## Autor

Nombre: Tu nombre
Materia: Desarrollo de Aplicaciones Móviles