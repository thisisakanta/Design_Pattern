package tcpforward;

import util.SocketWrapper;

import java.io.IOException;
import java.util.Scanner;

public class WriteThreadClient implements Runnable {

    private Thread thr;
    private SocketWrapper socketWrapper;
    String name;

    Person user;
    public WriteThreadClient(SocketWrapper socketWrapper, String name, Person user) {
        this.socketWrapper = socketWrapper;
        this.name = name;
        this.user=user;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            Scanner input = new Scanner(System.in);
            while (true) {
                String instruction = input.nextLine();
                String []p=instruction.split(" ");
                user.setCommand(instruction);
                socketWrapper.write(user);
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                socketWrapper.closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}



