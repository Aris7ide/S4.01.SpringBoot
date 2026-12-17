# Nivel 1
## Primera API Rest
Antes de empezar a desarrollar funcionalidades más avanzadas, nos aseguraremos de que la aplicación arranca correctamente y que responde como esperamos.

Lo comprobaremos de tres formas:

» Desde el navegador
» Con un cliente REST como Postman
» Mediante un test automatizado
Para ello, crearemos un endpoint de health check : un punto de entrada muy sencillo que devuelve una respuesta básica como "OK". Este patrón es habitual en sistemas reales para verificar que su aplicación es viva y funcional.

### Endpoint GET – health
Pasos a seguir
- Crea un package nuevo llamado controllers en tusrc/main/java/...
- Dentro de este package, crea una clase HealthController y anótala con@RestController
- Añade un método público, anotal con @GetMapping("/health")y haz que devuelva el texto OK
- Prueba desde el navegador
- Ejecuta la aplicación (mvn spring-boot:run o desde el IDE)
- Abre tu navegador favorito y ve a:http://localhost:9000/health
- Si ves el mensaje OK, todo está funcionando correctamente

### Prueba con Postman
Ahora haremos la misma prueba usando Postman , un cliente REST para realizar peticiones HTTP.

- Descarga e instala Postman
- Crea una nueva petición GETen el mismo endpoint
- Pulsa Send y comprueba que recibes el texto OKcomo respuesta.
#### Importante

Cuando hayas confirmado que todo funciona correctamente, haz un commit para no perder los cambios. Recuerda utilizar el formato de conventional commits y escribir un mensaje claro y en inglés.

#### Ejemplo de commit:

- feat: add basic health check endpoint
- Mejora: devolver JSON en vez de texto plano
- Hasta ahora devolvías simplemente uno Stringcon el texto OK. Aunque es funcional, en el mundo real es mucho más habitual que las APIs devuelvan objetos JSON estructurados .

#### El objetivo es que tu respuesta tenga este formato:

{
"status": "OK"
}

Esto facilita la integración con otros servicios, la monitorización, manteniendo una estructura coherente en toda la API.

### ¿Qué debes hacer?
Crea una nueva clase orecord con una propiedad llamada status. Jackson automáticamente la convertirá en JSON.
Modifica el tuyo controllerpara que devuelva una instancia de este objeto en lugar de un String.
Una vez que lo tengas, vuelve a probar tu endpoint y comprueba que recibes una respuesta JSON con status en "OK" y haz otro commit que explique lo que se ha hecho.

## Primer test básico del controlador
Ahora que ya tienes un endpoint que devuelve JSON, es un buen momento para añadir el primer test automático.

Haremos un test muy básico para comprobar que el endpoint /healthdevuelve una respuesta que contiene unstatus: OK.

Este tipo de test sirve para comprobar que el controlador responde correctamente a una petición HTTP , sin necesidad de levantar toda la aplicación. Es un test muy común en Spring Boot, conocido como test de la web layer.

A continuación tienes un ejemplo completo del test con comentarios para que entiendas cada paso.

// Indiquem que aquest test només carrega la capa web (controladors)
@WebMvcTest(HealthController.class)
class HealthControllerTest {

    // Injectem MockMvc, que ens permet simular peticions HTTP
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnOkStatus() throws Exception {
        // Simulem una petició GET a /health
        mockMvc.perform(get("/health"))
            // Verifiquem que el codi de resposta és 200 OK
            .andExpect(status().isOk())
            // Comprovem que la resposta JSON conté "status": "OK"
            .andExpect(jsonPath("$.status").value("OK"));
    }
}
Al importar get(), status()y jsonPath(), fíjate bien en que se importen de manera estática y de los paquetes correctos :

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;  
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;  
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

Ejecuta el test  desde IntelliJ o con Maven:  mvn test Si el test ocurre, significa que tu API ya puede ser comprobada automáticamente. 👉🏽 Haz un commit con un mensaje claro como: test: verify /health returns status OK

## Ejecutar tu API como.jar
Spring Boot genera un archivo .jarejecutable con todo lo necesario (incluyendo el servidor Tomcat) para que puedas ejecutar tu aplicación como si fuera un programa independiente .

### Pasos para empaquetar y ejecutar
Abre un terminal y colócate en la raíz del proyecto.
Ejecuta el siguiente pedido para generar el .jar:
mvn clean package
Si todo ha ido bien, encontrarás un archivo .jaren la carpeta target/. El archivo se llamará:
userapi-0.0.1-SNAPSHOT.jar
Ahora puedes ejecutar tu aplicación con:
java -jar target/userapi-0.0.1-SNAPSHOT.jar
Una vez arranque, vuelve al navegador o Postman y comprueba que tu endpoint /healthsigue funcionando en:
http://localhost:9000/health
✅ Haz una captura de pantalla de la terminal con la ejecución del  .jary guárdala en tu repositorio como evidencia del funcionamiento.

✅ Una vez hecha la captura, cierra el servidor pulsando  Ctrl + Cen la terminal.


### EXECUTION
- Lo primero que he hecho fue abrir el proyecto de Spring Boot con IntelliJ y subirlo a Git
- de ahi he creado el package controllers y la clase HealthController
- ahi he usado @RestController para decirle a Spring que esa clase existe y crea un bean
- @GetMapping para darle a una palabra /health un metodo.

- He creado el .jar con mvn compile package
- y lo he abierto con java -jar 
- comprobado que funcione

# NIVEL 2

### Gestionar una lista de usuarios en memoria
Ahora que ya tienes la aplicación en marcha y responde correctamente, es el momento de empezar a gestionar datos. En este nivel, crearás una funcionalidad básica para gestionar usuarios en memoria , sin base de datos , mediante una lista interna dentro del controladorUserController , que posteriormente refactorizaremos.

Este ejercicio te permite practicar cómo enviar y recibir datos en formato JSON , así como explorar diferentes formas de pasar información a través de un endpoint.

### Objetivos
- » Devolver una lista de objetos en formato JSON.
- » Recibir datos desde el cuerpo de la petición mediante @RequestBody.
- » Generar identificadores únicos con UUID.
- » Acceder a valores en la ruta de la URL mediante @PathVariable.
- » Realizar filtros con parámetros de consulta mediante @RequestParam.

### Execution
- he creado un Record User y una UserController con una lista de Users
- con @RestController y @GetMapping he creado un endpoint /users
- en http://localhost:9000/users funciona correctamente devolviendo una lista vacia []
- el @PostMapping tambièn funciona usando el @BodyRequest
- probado en Postman tambièn consigo hacer POST con diferentes users y con el GET los puedo llamar todos.
- tambièn me he asegurado con @Valid y @NotBlank y @Email que no se puedan mandar requests sin atributos.
- he usado el @GetMapping y el @PathVariable para filtrar por id
- HttpStatus.NOT_FOUND para que responda con un 404 si no lo encuentra
- he modificado el getUser() usando un @RequestParameter(required=false) 
- hechos todas las pruebas unitarias con @WebMvctest usando todas las herramientas de Spring

# Nivel 3
## 1. Convertimos el test actual en un test de integración (end-to-end)
   Antes de realizar la refactorización, adaptaremos el test que ya teníamos para convertirlo en un test de integración completo , que pruebe todas las partes del sistema en su conjunto: controlador, servicio y repositorio.

### ¿Por qué?
Porque queremos asegurarnos de que, una vez empezamos a mover y separar el código, todo sigue funcionando como antes . Si rompimos algo durante el proceso, el test nos avisará. Esto nos da confianza para refactorizar.

### ¿Qué hacer?
Elimina la anotación @WebMvcTest, que sólo cargaba la capa web.
Agregar @SpringBootTest, que carga toda la aplicación.
Agregar @AutoConfigureMockMvc, para continuar haciendo peticiones HTTP simuladas con MockMvc.
El objetivo de este test es asegurarnos de que la integración entre capas funciona correctamente, no cubrir todos los detalles.

## 2. El patrón repositorio
   Cuando hacemos aplicaciones con datos (como usuarios), necesitamos una manera de acceder a ellos y gestionarlos. Pero no queremos que el resto del sistema sepa cómo lo hacemos exactamente . Podemos estar trabajando con una lista en memoria, una base de datos, o leyendo de un archivo. Esto no debería cambiar la lógica de la aplicación .

Por eso utilizamos el patrón repositorio.
Un repositorio es una interfaz (como un contrato) que define cómo accedemos a los datos. La idea es separar completamente la lógica de negocio (el servicio) de la forma en que guardamos o leemos estos datos.

Así, cualquier capa que necesite acceder a usuarios (por ejemplo, el UserService) no sabrá ni le importa si los datos vienen de una lista, de una base de datos, o de una API externa. Sólo llamará a los métodos del repositorio.

### Cómo lo implementamos
- Primero crea la interfazUserRepository , que define los métodos básicos que cualquier repositorio de usuarios debe tener, por poner un ejemplo:

public interface UserRepository {  
User save(User user);  
List<User> findAll();  
Optional<User> findById(UUID id);  
List<User> searchByName(String name);  
boolean existsByEmail(String email);  
}

- Después realiza una implementación concreta de esta interfaz. Puesto que de momento no tenemos base de datos, utilizaremos una lista en memoria. Esta implementación se dirá InMemoryUserRepositoryy contendrá realmente el código que manipula la lista de usuarios.

- Por último, añade la anotación @Repositorya la clase . Esto indica a Spring que esta clase debe incluirse dentro de su contenedor de beans

🧠 Investiga què són els beans en Spring i com funciona la injecció de dependències.

🧪 Fes els tests de InMemoryUserRepository per assegurar-te que tot funciona correctament.
## 3. La capa de servicio (Service Layer)
   Ahora que ya tienes el repositorio separado, toca dar un paso muy importante: crear la capa de servicio , que será el lugar en el que vivirá la lógica de negocio de la aplicación.

### ¿Por qué es necesaria una capa de servicio?
Aunque el controlador puede realizar llamadas directamente al repositorio, no es buena práctica. El controlador debería encargarse sólo de recibir peticiones y devolver respuestas. La lógica de la aplicación , las reglas y los casos de uso deben vivir en un lugar central: el servicio .

### Esto te permitirá:

- Reutilizar la lógica desde otros canales (web, REST, CLI…).
- Tener tests unitarios más fáciles , porque puedes probar el servicio sin saber nada de la web ni de los datos.
- Aplicar reglas de negocio de forma clara y centralizada.
### ¿Qué debes hacer?
- Crea una interfazUserService y define los casos de uso que quieres que el sistema ofrezca: crear un usuario, buscar por nombre, obtener por id, etc.
- Crea una claseUserServiceImpl que implemente esta interfaz. Inyecta por constructor la interfaz del repositorio que ya tienes creado, pasa la lógica de que no sea de datos ni web (http) en cada uno de los métodos del servicio. Sin hacer ningún acceso directo a listas dentro del servicio sino que debe delegarse a través del repositorio: el servicio no debe saber cómo se guardan los datos, sólo que puede realizar ciertas operaciones.
- Marca la clase con@Service el fin de que Spring la detecte y podrá inyectar como bean a otras partes de la aplicación como el controller.
- Una vez hecho esto, podrás modificar el controlador para que deje de utilizar directamente el repositorio o la lista , y en su lugar, haga llamadas al servicio . de igual modo inyecta la interfaz el servicio al controlador.

🧪 Important! Fes passar els tests d’integració per assegurar-te que tot continua funcionant.

Ejemplo: Diagrama de secuencia de crear un usuario

Ejemplo: Diagrama de secuencia de crear un usuario

## 4. Test unitario del servicio — Con Mockito
   Una vez tenemos la lógica de negocio separada en la capa de servicio, podemos empezar a probarla de forma aislada , sin depender de la implementación real del repositorio (ni de lista en memoria, ni de base de datos). Para ello, utilizaremos Mockito , una librería que nos permite simular el comportamiento de las dependencias.

### Esto nos permitirá:

- Simular qué devuelve el repositorio ( when(...).thenReturn(...)).
- Comprobar que el servicio hace lo que toca frente a diferentes situaciones.
- Verificar que se han llamado los métodos esperados en el repositorio.
- El objetivo es realizar tests unitarios reales , centrados sólo en la lógica del servicio.

Caso de uso: crear un usuario con validación de correo único
Ahora que la lógica de negocio está bien separada, es el momento ideal para añadir una regla de negocio fundamental : evitar duplicados de correo electrónico.

Implementaremos esta funcionalidad siguiendo el enfoque de TDD (Test-Driven Development) , que consiste en escribir primero el test y después el código que le hace pasar.

¿Qué tendrá que hacer este método?
Cuando se quiera crear un usuario, el servicio deberá:

Comprobar si ya existe un usuario con ese correo .
Si ya existe → lanzar una excepción (puedes crear una clase como EmailAlreadyExistsException).
Si no existe → generar un UUID nuevo , añadirlo al usuario y guardarlo .
Escribe primero el test (TDD)
El primer paso será escribir un test unitario que compruebe esta regla de negocio. Gracias a Mockito, podemos simular el comportamiento del repositorio para crear distintas situaciones.

Ejemplo del test

// Indiquem a JUnit que utilitzi l’extensió de Mockito.
// Això permet que les anotacions @Mock i @InjectMocks funcionin.

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    // Simulem el repositori. Així no cal base de dades real.
    @Mock
    private UserRepository userRepository;

    // Creem una instància real de la classe a provar (UserServiceImpl).
    // Els mocks definits a dalt s’injectaran aquí automàticament.
    
    @InjectMocks
    private UserServiceImpl userService;


    // ERROR PATH
    // Volem comprovar què passa quan l’email ja existeix.
    @Test
    void createUser_shouldThrowExceptionWhenEmailAlreadyExists() {
        // GIVEN:
        // - El repositori retorna true quan comprovem si existeix l’email

        // WHEN:
        // - Intentem crear un usuari amb aquest email usant el Servei

        // THEN:
        // - Comprovar que es llança una excepció EmailAlreadyExistsException
        // - Verificar que NO s’ha cridat al mètode save() del repository
    }
}
#### Consejos prácticos
Declara el repositorio como @Mocke inyétalo al servicio con @InjectMocks.
Haz un primer test que espere la excepción si el email ya está registrado.
Haz un segundo test que compruebe que:
Se genera un UUID.
El usuario se guarda correctamente si el email no está repetido.

## Execution
- Cambiado los tests a @SpringBootTest
- Añadido @AutoConfigureMockMvc para seguir usando @Autowired
- He creato la interfaz UserRepository
- He creado la clase InMemoryUserRepository, encargada de dirigir la interfaz a una memoria interna
- He modificado UserController para que pueda connectarse directamente a UserRepository y a cualquier repo que la implemente de manera flexible
- La idea es que si mañana habrà otra manera de guardar datos se podrà implementar añadiendo un repository pero sin necesidad de tocar el UserController encargado de la comunicacion con HTTP
- Los tests no me funcionaban porque no le habia puesto @Repository al repositorio
- He creado el UserService como interfaz y implementada con UserServiceImpl
- He modificado el UserController para que llame a un UserService y he limpiado todo el codigo dejando toda la logica en UserServiceImpl
- Me falta meter el filtro por si el email ya existe.