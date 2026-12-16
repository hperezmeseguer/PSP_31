import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class inspectorHTTP {
    
    public static void main(String[] args){
        
        // Crea el cliente HTTP que hace las peticiones
        HttpClient cliente = HttpClient.newHttpClient();

        Scanner teclado = new Scanner(System.in);

        System.out.println("Dame una URL: ");

        String url = teclado.nextLine();


        try {

            // Crea una petición GET con un tiempo máximo de 4s
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url)).timeout(Duration.ofSeconds(4))
                    .GET().build();

            // Envía la petición y recibe la respuesta como String
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            // Obtiene el código de estado de la respuesta
            int codigo = respuesta.statusCode();

            System.out.println("Código de estado: " + codigo);

            // Comprueba si el código es éxito, redirección, error del cliente o error del servidor
            if (codigo >= 200 && codigo < 300) {

                System.out.println("Estado: Exito");

            } else if (codigo >= 300 && codigo < 400) {

                System.out.println("Estado: Redireccion");

            } else if (codigo >= 400 && codigo < 500) {

                System.out.println("Estado: Error del cliente");

            } else if (codigo >= 500 && codigo < 600) {

                System.out.println("Estado: Error del servidor");
            }

            // Muestra el número de caracteres de la respuesta
            System.out.println("Número de caracteres: " + respuesta.body().length());

            // Comprueba si el código de estado es 200
            if (codigo == 200){

                // Indica el nombre y la ruta del fichero donde se guarda el HTML
                Path fichero = Path.of("pagina.html");

                //Guarda el HTML recibido en el fichero
                Files.writeString(fichero, respuesta.body());

                System.out.println("HTML guardado en el fichero 'pagina.html'");
            }

        // Captura el error cuando se agota el tiempo de espera
        } catch (HttpTimeoutException e){

            System.out.println("Error: el servidor tarda mucho. Tiempo agotado");
        
        // Captura los errores de conexión
        } catch (IOException e){

            System.out.println("Error: no se pudo conectar con el servidor");
        
        // Captura el error cuando se interrumpe la petición
        } catch (InterruptedException e){

            System.out.println("Error: peticion interrumpida");

         // Captura el error cuando la URL no tiene un formato válido
        } catch (IllegalArgumentException e){

            System.out.println("Error: URL no válida");
        }

        teclado.close();
    }
}
