package ShakeBuilderFactory;

import ShakeBuilder.*;

public class ShakeBuilderFactory {
    public static ShakeBuilder getShakeBuiler(String type)
    {
            switch(type)
            {
                case "CHOCOLATE":
                        return new ChocolateShake();
                case "COFFEE":
                    return new CoffeeShake();
                case "STRAWBERRY":
                    return new StrawberryShake();
                case "VANILLA" :
                    return new VanillaShake();
                case "ZERO":
                    return new ZeroShake();
                default:
                    throw new IllegalStateException("Unexpected value: " + type);
            }



    }
}
