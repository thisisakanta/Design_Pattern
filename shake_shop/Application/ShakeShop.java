package Application;

import Director.Director;
import Ingredients.Ingredient;
import ShakeBuilder.ShakeBuilder;
import ShakeBuilderFactory.ShakeBuilderFactory;
import ShakeOrder.OrderedShake;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class ShakeShop {
    public static void main(String[] args) throws IOException {

        Director director=new Director();

       
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while(true) {
            System.out.println(" ENTER YOUR CHOICE::(o/e)\no--->FOR PLACING AN ORDER\ne---->FOR EXITING FROM THE ORDER ");
            System.out.println("======================)");
            String cmd = reader.readLine();
            if(cmd.equalsIgnoreCase("o")) {
                OrderedShake orderList=new OrderedShake();
                while (true) {
                    ArrayList<Ingredient> extraingredients = new ArrayList<>();
                    System.out.println("PLACING YOUR ORDER FOR SHAKE:::\n\t");
                    System.out.println("1--->CHOCHOLATE SHAKE:::\n\t");
                    System.out.println("2--->VANILLA SHAKE:::\n\t");
                    System.out.println("3--->STRAWBERRY SHAKE:::\n\t");
                    System.out.println("4--->ZERO SHAKE:::\n\t");
                    System.out.println("5--->COFFEE SHAKE:::\n");
                    System.out.println("e-->EXIT from the order");
                    System.out.println("\nENTER YOUR CHOICE:::");
                    String choice=reader.readLine();

                    String type = "";

                    if (choice.equalsIgnoreCase("e") && orderList.orderListSize() == 0) {
                        System.out.println("You must have order something\n");
                        continue;
                    }
                    else if (choice.equalsIgnoreCase("0")) {
                        System.out.println("Do you want to add anything to the existing order??");
                        continue;
                    }
                    else if(choice.equalsIgnoreCase("e"))
                    {
                        break;
                    }
                    else if (Integer.parseInt(choice) == 1) {
                        type = "CHOCOLATE";

                    } else if (Integer.parseInt(choice) == 2) {
                        type = "VANILLA";
                    } else if (Integer.parseInt(choice) == 3) {
                        type = "STRAWBERRY";
                    } else if (Integer.parseInt(choice) == 4) {
                        type = "ZERO";
                    } else if (Integer.parseInt(choice) == 5) {
                        type = "COFFEE";
                    }


                    ShakeBuilder builder = ShakeBuilderFactory.getShakeBuiler(type);

                   while(true) {
                    System.out.println("DO YOU WANT TO ADD ANYTHING EXTRA INGREDIENTS::");
                    System.out.println("1--->LACTOSE-FREE");
                    System.out.println("2--->CANDY");
                    System.out.println("3--->COOKIES");
                    int choice2 = Integer.parseInt(reader.readLine());
                    if (choice2 == 1) {
                        extraingredients.add(Ingredient.ALMOND_MILK);
                    } else if (choice2 == 2) {
                        extraingredients.add(Ingredient.CANDY);

                    } else if (choice2 == 3) {
                        extraingredients.add(Ingredient.COOKIES);

                    }
                    else if(choice2==4)
                    {
                        break;
                    }
                        else {
                        System.out.println("You cant undo the order??");
                    }
                }
                    director.constructShake(builder, extraingredients);
                    orderList.addShakes(builder.getShake());
                }
                System.out.println(orderList);
            }
        }
    }





}
