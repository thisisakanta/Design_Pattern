package tcpforward;

import java.io.Serializable;
import java.util.ArrayList;


public class Person  implements Serializable {
    public String name;
    public String command;

    public Person(String name,String command) {
        this.name = name;
        this.command=command;
    }
    public void setCommand(String c){
        this.command=c;
    }
    public String getName(){return name;}
   // public void setCommad()
    public String getCommand(String s){
        return this.command;
    }

    public void update() {
        System.out.println("A change has been made into your subscribed channel "+this.name);
    }
}

