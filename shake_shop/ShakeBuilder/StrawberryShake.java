package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public class StrawberryShake implements ShakeBuilder {
    private Shake shake=new Shake("STRAWBERRY SHAKE");

    public void  setBaseShakePrice() {
        shake.addBasePrice(200);
    }
    public void setBaseIngredients()
    {
        shake.addBaseIngredient(Ingredient.STRAWBERRY_SYRUP);
        shake.addBaseIngredient(Ingredient.STRAWBERRY_ICE_CREAM);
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
