package tcpforward;

import util.SocketWrapper;

import java.io.IOException;
import java.util.Scanner;

public class WriteThreadStockEditor implements Runnable {

    private Thread thr;
    private SocketWrapper socketWrapper;
    String name;

    public WriteThreadStockEditor(SocketWrapper socketWrapper, String name) {
        this.socketWrapper = socketWrapper;
        this.name = name;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            Scanner input = new Scanner(System.in);
            while (true) {

                String instruction = input.nextLine();
                String []p=instruction.split(" ");
                Stock temp = null;
                if(p[0].equals("I")) {
                    //System.out.println("yes");
                   temp=new Stock(p[1],0,Float.parseFloat(p[2]));
                }
                else if(p[0].equals("D")){
                     temp=new Stock(p[1],0,-1*Float.parseFloat(p[2]));//as it is for decreamenting;
                }
                else if(p[0].equals("C"))
                {
                    temp=new Stock(p[1],Integer.parseInt(p[2]),0);
                }
                socketWrapper.write(temp);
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



