import java.io.IOException;
import java.net.Socket;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;


public class Client {
    private static final int PORT = 5002;
    private static final String HOST = "localhost";
    public static void main(String args[]){
        try(Socket socket = new Socket(HOST, PORT))
        {
            System.out.println("Connection with server established");
            InputStream serverInput = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            try(BufferedReader socketReader = new BufferedReader(new InputStreamReader(serverInput)); 
                //reading user's input in the cmd -> using InputStreamReader to convert bytes to char 
                BufferedReader keyboardReader = new BufferedReader(new InputStreamReader(System.in));
                Writer outputToServer = new BufferedWriter(new OutputStreamWriter(outputStream)))
            {   
                System.out.println(socketReader.readLine());
                String messageToSend;
                while( (messageToSend = keyboardReader.readLine() ) != null)
                {
                    outputToServer.write(messageToSend+"\n");
                    outputToServer.flush();
                    System.out.println(socketReader.readLine());
                }
                System.out.println("Disconnected from server!");
            }

        }catch(IOException error){
            System.out.println(error.getMessage());
        }   
    }
}
