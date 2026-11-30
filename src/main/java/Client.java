import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class Client {
    private String serverAddress;
    private int port;

    public Client(String serverAddress, int port) {
	this.serverAddress = serverAddress;
	this.port = port;
    }
    
    public void sendResult(MatchResult result) {
	try (Socket socket = new Socket(serverAddress, port)) {
	    socket.setSoTimeout(5000);

	    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

	    out.println(result.toCsv());
	    in.readLine();

	} catch (SocketTimeoutException e) {
	    System.err.println("Server timed out while sending result: " + e.getMessage());
	} catch (IOException e) {
	    System.err.println("Could not send result: " + e.getMessage());
	}
    }
}
