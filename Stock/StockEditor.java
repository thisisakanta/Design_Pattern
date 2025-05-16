package tcpforward;

//package tcpforward;

import util.SocketWrapper;

import java.util.Scanner;

public class StockEditor
{
    public StockEditor(String serverAddress, int serverPort) {
        try {
            System.out.print("Enter name of the Admin: ");
            Scanner scanner = new Scanner(System.in);
            String adminName = scanner.nextLine();
            SocketWrapper socketWrapper = new SocketWrapper(serverAddress, serverPort);
            socketWrapper.write(adminName);
            //new ReadThreadClient(socketWrapper);
            new WriteThreadStockEditor(socketWrapper, adminName);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String args[]) {
        String serverAddress = "127.0.0.1";
        int serverPort = 33333;
        new StockEditor(serverAddress, serverPort);
    }
}


