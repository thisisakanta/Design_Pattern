import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        Passenger p=null;
        while (true) {
            String input = scn.nextLine();
            String[] inputArray = input.split(" ");

            //System.out.println(inputArray[0]);
            if(inputArray[0].equals("login"))
            {
                String temp=inputArray[1];

                if(temp.charAt(0)=='c')
                {
                    p=new CrewMate();
                    p.login();

                }
                else if(temp.charAt(0)=='i') {
                    p = new Imposter((Passenger) new CrewMate());
                    p.login();
                }

                else {
                    System.out.println("invalid login");
                }
            }
            else if(inputArray[0].equals("repair")&&p!=null)
            {
                p.repair();
            }
            else if(inputArray[0].equals("work")&&p!=null)
            {
                p.work();
            }
            else if(inputArray[0].equals("logout")&&p!=null)
            {
                p.logout();
                p=null;

            }
            else
            {
                System.out.println("invalid command");
            }

        }
    }
}
