package Shake;
import Ingredients.Ingredient;
import java.util.ArrayList;
public class Shake {

       private ArrayList<Ingredient> baseIngredients;
       private double basePrice=0;
       private String type="";
        private ArrayList<Ingredient> extraIngredients;
        public Shake(String type)
        {
                baseIngredients=new ArrayList<>();
                extraIngredients=new ArrayList<>();
                this.type=type;
        }

        public  ArrayList<Ingredient> getBaseIngredients(){
                return baseIngredients;
        }
        public ArrayList<Ingredient> getExtraIngredients(){
                return extraIngredients;
        }
        public void setType(String type){this.type=type;}
        public double getBaseShakePrice(){return basePrice;}
        public void addBaseIngredient(Ingredient i){baseIngredients.add(i);}
        public void addExtraIngredients(ArrayList<Ingredient> i){extraIngredients=i;}
        public void addBasePrice(double price){this.basePrice=price;}
        public double getTotalPrize()
        {
            double result=basePrice;
            System.out.println(basePrice);
            for (Ingredient i:extraIngredients) {
                result+=i.getPrice();
            }
            return result;
        }

    @Override
    public String toString() {
            Boolean lactoseFree=false;

        String info="";
        for (Ingredient i:extraIngredients
             ) {
            if(i.getIngredients().equalsIgnoreCase("Almond milk"))
            {
                lactoseFree=true;
            }

        }
        info+=type+"\n";
        info+="BASE INGREDIENTS::"+"\n\t";
        for(Ingredient i:baseIngredients
             ) {
            if(lactoseFree==true && i.getIngredients().equalsIgnoreCase("Milk"))
            {
                continue;
            }
            info+=i.getIngredients()+",";

        }
        info+="\n";
        info+="ADDED INGREDIENTS::"+"\n\t";
        for (Ingredient i:extraIngredients) {
            info+=i+"--->PRICE------>"+i.getPrice()+"\n";
        }
        info+="\n"+"TOAL PRIZE::"+getTotalPrize();
        return info;
    }
}


