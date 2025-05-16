package Director;

import Ingredients.Ingredient;
import ShakeBuilder.ShakeBuilder;

import java.util.ArrayList;

public class Director {
        ShakeBuilder myshake;
        public void constructShake(ShakeBuilder myshake, ArrayList<Ingredient> extraIngredient)
        {
            this.myshake=myshake;
            myshake.setBaseIngredients();
            myshake.setBaseShakePrice();
            myshake.setExtraIngredients(extraIngredient);
        }
}
