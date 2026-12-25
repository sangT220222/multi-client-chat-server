import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.Writer;

public class Server {
    private static final int PORT = 5002;
    public static void main(String[] args){
        try (ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("Server listening on PORT " + PORT);
            // accept client connection with Socket - endpoints for 2 way communication
            while(true){
                try(Socket clientSocket = serverSocket.accept()){
                handleConnection(clientSocket);    
                }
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
            OutputStream rawOutput = clientSocket.getOutputStream();
            try(BufferedReader reader = new BufferedReader(new InputStreamReader(rawInput));
                Writer output = new BufferedWriter(new OutputStreamWriter(rawOutput)))
            {
                String message;
                output.write("Hello from the server!\n");
                output.flush();
                while((message = reader.readLine())!= null)
                {
                    System.out.println(message);
                    output.write("Server: " + message + "\n");
                    output.flush();
                }
                System.out.println("Client disconnected");
            }
       
        }catch(IOException error){
            System.out.println("Client error: " + error.getMessage());
        }
    }   
}
