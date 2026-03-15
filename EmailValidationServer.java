import java.io.*;
import java.net.*;

public class EmailValidationServer {
    private static final int PORT = 9000;

    public static void main(String[] args) {
        //cria um Socket para escutra conexões na PORT 9000
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor rodando na porta " + PORT);

            while (true) {
                // Aguarda e aceita uma conexão de um cliente
                //retornando->socket para comunicação
                Socket clientSocket = serverSocket.accept();
                System.out.println("Conexão estabelecida com: " + clientSocket.getInetAddress());

                // Cria uma nova thread para cada conexão
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Erro ao processar a conexão com o cliente: " + e.getMessage());
        }
    }
}
