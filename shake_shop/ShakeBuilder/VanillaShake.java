package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public class VanillaShake implements ShakeBuilder {
    private Shake shake=new Shake("VANILLA SHAKE");

    public void  setBaseShakePrice() {
        shake.addBasePrice(190);
    }
    public void setBaseIngredients()
    {
        shake.addBaseIngredient(Ingredient.JELLO);
        shake.addBaseIngredient(Ingredient.VANILLA_FLAVOUR);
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
