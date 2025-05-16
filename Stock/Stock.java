package tcpforward;

import java.io.Serializable;

public class Stock implements Serializable {
    private int count;
    private float prize;
    private String name;
    public Stock(String s,int c,float p){
        this.prize=p;
        //System.out.println(this.prize);
        this.count=c;
        this.name=s;
    }
    int getCount(){return  count;}
    float getPrize(){return  prize;}
    String getName(){return name;}
    void setCount(int count){this.count=count;}
    void setPrize(float prize){this.prize=prize;}
    void setName(String name){this.name=name;}
    public String toString(){
        return this.name+" "+this.count+" "+this.prize+"\n";
    }

}
