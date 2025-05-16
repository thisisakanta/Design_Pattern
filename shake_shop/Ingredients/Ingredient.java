package Ingredients;

public enum Ingredient {
    CHOCOLATE_SYRUP("Chocolate syrup"),
    MILK("milk"),
    SUGAR("Sugar"),
    STRAWBERRY_SYRUP("Straberry syrup"),
    STRAWBERRY_ICE_CREAM("Strawberry ice cream"),
    VANILLA_FLAVOUR("Vanilla flavoring"),
    JELLO("jello"),
    SUGAR_FREE_JELLO("Sugar free jello"),
    SWEETENER("Sweetener"),
    CHOCOLATE_ICE_CREAM("Chocolate ice cream"),
    COFFEE("Coffee"),
    ALMOND_MILK("Almond milk",60),
    CANDY("Candy",50),
    COOKIES("Cookies",40)
    ;
    private final String i;
    private double price=0;

    Ingredient(String s) {
        this.i=s;
    }
    Ingredient(String s,double price){this.i=s;
    this.price=price;}

    public String getIngredients() {
        return i;
    }
    public double getPrice(){return price;}
}
