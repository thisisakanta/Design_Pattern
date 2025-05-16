package tcpforward;

import util.SocketWrapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReadThreadServer implements Runnable {
    private Thread thr;
    private SocketWrapper socketWrapper;
    public HashMap<String, SocketWrapper> clientMap;
    public HashMap<String, SocketWrapper> adminMap;

    private StockManager  stockManager=new StockManager();
    private ArrayList<Stock> stocks=new ArrayList<>();
    private ArrayList<String> notLogin=new ArrayList<>();



    public ReadThreadServer(HashMap<String, SocketWrapper> clientMap, HashMap<String, SocketWrapper> adminMap, SocketWrapper socketWrapper, StockManager m, ArrayList<Stock> s, ArrayList<String> notLogin) {
        if(clientMap!=null)
            this.clientMap = clientMap;
        if(adminMap!=null)
            this.adminMap=adminMap;
        this.socketWrapper = socketWrapper;
        //this.stockManager=new StockManager();
        this.stockManager=m;
        this.stocks=s;
        this.notLogin=notLogin;
//        for (Stock temp:stocks
//        ) {
//            if(temp.getName().equals(temp.getName())){
//                temp.setCount(temp.getCount()+temp.getCount());
//                temp.setPrize(temp.getPrize()+temp.getPrize());
//                //temp.set(temp.getCount()+obj.getCount());
//            }
//        }

        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object o = socketWrapper.read();
                Stock j=null;
                boolean flag=false;
                if (o instanceof Stock) {
                   // System.out.println("yres");
                    Stock obj = (Stock) o;

                    for (Stock temp:stocks
                         ) {
                        if(temp.getName().equals(obj.getName())){
                            temp.setCount(temp.getCount()+obj.getCount());
                            temp.setPrize(temp.getPrize()+obj.getPrize());
                            j=temp;
                            flag=true;
                            //stockManager.notifi(temp);
                            //clientMap.get(temp.getName()).write("update");
                            break;
                            //System.out.println("yes");
                            //temp.set(temp.getCount()+obj.getCount());
                        }
                    }

                }
                if(o instanceof Person){
                    Person user=(Person) o;
                    String instruction=user.command;
                    String []p=instruction.split(" ");
                    if(p[0].equalsIgnoreCase("S")) {
                        stockManager.subscribe(p[1],user);
                    }
                    else if(p[0].equalsIgnoreCase("U")) {
                        stockManager.unsubscribe(p[1],user);
                    }
                    else if(p[0].equalsIgnoreCase("V")) {
                        socketWrapper.write(stockManager.view(user));
                    }



                }

                if(flag==true){
                    ArrayList<String> temp=stockManager.notifi(j);
                    for (String i:temp
                         ) {
                        //System.out.println(clientMap);
                        if(clientMap.containsKey(i)&&clientMap.get(i)!=null) {
                            clientMap.get(i).write("update");
                        }
                        else if(clientMap.containsKey(i)&&clientMap.get(i)==null){
                            notLogin.add(i);
                        }
                    }

                }

            }
        } catch (Exception e) {

            System.out.println(e);
        } finally {
            try {

                socketWrapper.closeConnection();
                for(Map.Entry<String,SocketWrapper> e:clientMap.entrySet()){
                    String key=e.getKey();
                    SocketWrapper p=e.getValue();
                   if(p==socketWrapper){
                       e.setValue(null);
                   }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}



