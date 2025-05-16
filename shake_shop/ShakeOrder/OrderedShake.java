package ShakeOrder;

import Shake.Shake;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class OrderedShake {
    private ArrayList<Shake> items=new ArrayList<Shake>();
    public void addShakes(Shake shake)
    {
        items.add(shake);
    }
    public double totalCost()
    {
        double cost=0;
        for (Shake s:items
             ) {
            cost+= s.getTotalPrize();

        }
        return cost;
    }

    @Override
    public String toString() {
        String info="";
        for (Shake s:items
             ) {
            info+=s;

        }
        return info;
    }
    public int orderListSize()
    {
        return items.size();
    }



}
