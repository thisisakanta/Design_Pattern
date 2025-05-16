package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public interface ShakeBuilder {
    public void setBaseIngredients();
    public void setExtraIngredients(ArrayList<Ingredient> i);
    public void setBaseShakePrice();
    public Shake getShake();

}
