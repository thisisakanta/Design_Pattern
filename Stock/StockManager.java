package tcpforward;

import util.SocketWrapper;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class StockManager implements Serializable {
    private HashMap<String, ArrayList<Person>> persons;
    public StockManager(){
       persons=new HashMap<>();

   }
    public void  subscribe(String stockName,Person person) {
        //Stock temp=find(stockName);
        System.out.println("yes");
        if(persons.containsKey(stockName)) {
            persons.get(stockName).add(person);

        }
        else {
            ArrayList<Person> temp=new ArrayList<>();
            temp.add(person);
            persons.put(stockName,temp);
        }

    }
    public void  unsubscribe(String stockName,Person person) {
       if(persons.containsKey(stockName)){
           ArrayList<Person> temp=persons.get(stockName);
           Iterator<Person> iterator=temp.iterator();
           while(iterator.hasNext()){
               Person currentPerson=iterator.next();
               if(currentPerson.getName().equalsIgnoreCase(person.getName())){
                   iterator.remove();
                   break;
               }
           }

           if(temp.isEmpty()){
               persons.remove(stockName);
           }
       }

    }
    public ArrayList<String> notifi(Stock stock) throws IOException {
        //Stock temp=find(stockName);
        ArrayList<Person> temp=persons.get(stock.getName());
        ArrayList<String> temp2=new ArrayList<>();
        if(temp!=null){
            for (Person i:temp
                 ) {
               temp2.add(i.getName());

            }

        }
        return temp2;

    }

    public String  view(Person user) {
        String result=" ";
        for(Map.Entry<String,ArrayList<Person>> e:persons.entrySet()){
            String key=e.getKey();
            ArrayList<Person> p=e.getValue();
            for(Person temp:p){
                if(temp.getName().equalsIgnoreCase(user.getName())){
                   result+="YOU HAVE SUBSCRIBED FOR "+key;
                    break;
                }
            }
        }
        return result;

    }
    public void print(){
        for(Map.Entry<String,ArrayList<Person>> e:persons.entrySet()){
            String key=e.getKey();
            ArrayList<Person> p=e.getValue();
            for(Person temp:p){

                    System.out.println("YOU HAVE SUBSCRIBED FOR "+temp.getName()+key);
                    //break;

            }
        }
    }


}
