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