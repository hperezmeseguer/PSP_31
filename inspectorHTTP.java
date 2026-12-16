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

        HttpClient cliente = HttpClient.newHttpClient();

        Scanner teclado = new Scanner(System.in);

        System.out.println("Dame una URL: ");

        String url = teclado.nextLine();


        try {

            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url)).timeout(Duration.ofSeconds(4))
                    .GET().build();

            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());


            int codigo = respuesta.statusCode();

            System.out.println("Código de estado: " + codigo);

            
            if (codigo >= 200 && codigo < 300) {

                System.out.println("Estado: Exito");

            } else if (codigo >= 300 && codigo < 400) {

                System.out.println("Estado: Redireccion");

            } else if (codigo >= 400 && codigo < 500) {

                System.out.println("Estado: Error del cliente");

            } else if (codigo >= 500 && codigo < 600) {

                System.out.println("Estado: Error del servidor");
            }


            System.out.println("Número de caracteres: " + respuesta.body().length());

            if (codigo == 200){

                Path fichero = Path.of("pagina.html");

                Files.writeString(fichero, respuesta.body());

                System.out.println("HTML guardado en el fichero 'pagina.html'");
            }


        } catch (HttpTimeoutException e){

            System.out.println("Error: el servidor tarda mucho. Tiempo agotado");

        } catch (IOException e){

            System.out.println("Error: no se pudo conectar con el servidor");

        } catch (InterruptedException e){

            System.out.println("Error: peticion interrumpida");

        } catch (IllegalArgumentException e){

            System.out.println("Error: URL no válida");
        }

        teclado.close();
    }
}
