package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public class CoffeeShake implements ShakeBuilder {
    private Shake shake=new Shake("COFFEE SHAKE");

    public void  setBaseShakePrice() {
        shake.addBasePrice(250);
    }
    public void setBaseIngredients()
    {
        shake.addBaseIngredient(Ingredient.JELLO);
        shake.addBaseIngredient(Ingredient.COFFEE);
        shake.addBaseIngredient(Ingredient.MILK);
        shake.addBaseIngredient(Ingredient.SUGAR);
    }
    public void setExtraIngredients(ArrayList<Ingredient> i)
    {
        shake.addExtraIngredients(i);
    }
    public Shake getShake()
    {
        return this.shake;
    }


}
