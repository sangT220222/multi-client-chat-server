import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 5002;
    public static void main(String[] args){
        try (ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("Server listening on PORT " + PORT);
            // accept client connection with Socket - endpoints for 2 way communication
            try(Socket clientSocket = serverSocket.accept()){
                handleConnection(clientSocket);                   
            }

        }catch(IOException error)
        {
            System.out.println("Server error: " + error.getMessage());
        }
    }
    private static  void handleConnection(Socket clientSocket)
    {
        try{
            System.out.println("Client accepted");
            // get Raw input message
            InputStream rawInput = clientSocket.getInputStream();
            //as getInputStream gets raw bytes, we wrap the stream for text to convert bytes to chars using InputStreamReader
            // BufferedReader helps read characters, lines, arrays efficiently
            try(BufferedReader reader = new BufferedReader(new InputStreamReader(rawInput)))
            {
                String message;
                while((message = reader.readLine())!= null)
                {
                    System.out.println(message);
                }
                System.out.println("Client disconnected");
            }
       
        }catch(IOException error){
            System.out.println("Client error: " + error.getMessage());
        }
    }   
}
