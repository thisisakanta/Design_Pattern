package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public class ZeroShake implements ShakeBuilder {
    private Shake shake=new Shake("ZERO SHAKE");

    public void  setBaseShakePrice() {
        shake.addBasePrice(240);
    }
    public void setBaseIngredients()
    {
        shake.addBaseIngredient(Ingredient.SWEETENER);
        shake.addBaseIngredient(Ingredient.VANILLA_FLAVOUR);
        shake.addBaseIngredient(Ingredient.MILK);
        shake.addBaseIngredient(Ingredient.SUGAR_FREE_JELLO);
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

