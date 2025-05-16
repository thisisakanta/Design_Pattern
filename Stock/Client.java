package tcpforward;

import util.SocketWrapper;

import java.util.Scanner;

public class Client {

    private Person user;

    public Client(String serverAddress, int serverPort) {
        try {
            System.out.print("Enter name of the client: ");
            Scanner scanner = new Scanner(System.in);
            String clientName = scanner.nextLine();
            SocketWrapper socketWrapper = new SocketWrapper(serverAddress, serverPort);
            socketWrapper.write(clientName);
            user=new Person(clientName,"");
            new ReadThreadClient(socketWrapper,user);
            new WriteThreadClient(socketWrapper, clientName,user);
        } catch (Exception e) {
            //System.out.println("yes");
            System.out.println(e);
        }
    }

    public static void main(String args[]) {
        String serverAddress = "127.0.0.1";
        int serverPort = 33333;
        new Client(serverAddress, serverPort);
    }
}


