package tcpforward;

import util.SocketWrapper;

import java.io.IOException;
import java.util.ArrayList;

public class ReadThreadClient implements Runnable {
    private Thread thr;
    private SocketWrapper socketWrapper;

    private Person user;

    public ReadThreadClient(SocketWrapper socketWrapper, Person user) {
        this.socketWrapper = socketWrapper;
        this.user=user;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                String o =(String) socketWrapper.read();
                //System.out.println(socketWrapper);
              //  System.out.println(o);
                //String obj = (String) o;
                if(o.equals("update")) {
                    //System.out.println("yes from client");
                    user.update();
                }
                else {
                    System.out.println(o);
                }

                    //System.out.println(obj.getFrom() + ", " + obj.getTo() + ", " + obj.getText());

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



