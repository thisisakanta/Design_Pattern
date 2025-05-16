package tcpforward;

import util.SocketWrapper;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;

public class Server {

    private ServerSocket serverSocket;
    public HashMap<String, SocketWrapper> clientMap=new HashMap<>();
    public HashMap<String, SocketWrapper> adminMap=new HashMap<>();

    private StockManager  stockManager=new StockManager();
    private ArrayList<Stock> stocks=new ArrayList<>();
    public ArrayList<String> notLogin=new ArrayList<>();
    void fileRead() throws IOException {
        String file="E:\\L3-T1\\SE\\JavaNetworking\\src\\tcpforward\\input.txt";
        try(BufferedReader br=new BufferedReader(new FileReader(file))){
            String line;
            while((line=br.readLine())!=null){
                String []p=line.split(" ");
                stocks.add(new Stock(p[0],Integer.parseInt(p[1]),  Float.parseFloat(p[2])));
            }
        }catch(IOException e){
            //System.out.println("yes");
            System.err.println(e.getMessage());
        }
    }


    Server() throws IOException {
        clientMap = new HashMap<>();
        //stocks.add(new Stock("P1",5,80));
        fileRead();
        try {
            serverSocket = new ServerSocket(33333);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                serve(clientSocket);
            }
        } catch (Exception e) {
            //System.out.println("yes i am in");
            System.out.println("Server starts:" + e);
        }
    }

    public void serve(Socket clientSocket) throws IOException, ClassNotFoundException {
        SocketWrapper socketWrapper = new SocketWrapper(clientSocket);
        String clientName=(String) socketWrapper.read();
        if(clientMap.containsKey(clientName)&&clientMap.get(clientName)==null&&notLogin.size()!=0){
            socketWrapper.write("update");
            notLogin.remove(clientName);
        }


        if(clientName.contains("admin")){adminMap.put(clientName,socketWrapper);}
        else {clientMap.put(clientName, socketWrapper);
            String temp=" ";
            for (Stock i:stocks
                 ) {
                temp+=i;

            }
        socketWrapper.write(temp);}
        new ReadThreadServer(clientMap,adminMap, socketWrapper,stockManager,stocks,notLogin);
        //stockManager.print();

    }


    public static void main(String args[]) throws IOException {
        new Server();
    }
}
