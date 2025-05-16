package ShakeBuilder;

import Ingredients.Ingredient;
import Shake.Shake;

import java.util.ArrayList;

public class ChocolateShake implements ShakeBuilder {
        private Shake shake=new Shake("CHOCOLATE SHAKE");

        public void  setBaseShakePrice() {
            shake.addBasePrice(230);
        }
        public void setBaseIngredients()
        {
            shake.addBaseIngredient(Ingredient.CHOCOLATE_SYRUP);
            shake.addBaseIngredient(Ingredient.CHOCOLATE_ICE_CREAM);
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
