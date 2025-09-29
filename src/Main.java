import java.util.Scanner;
public class Main
{
public static void main(String[] args) {

    Scanner in = new Scanner(System.in);
    double celciusTemp = 0;
    double fahrenheitTemp = 0;
    String trash = "";
    boolean done = false;

    do{
        System.out.print("Please enter the temperature in Celcius:");
        if(in.hasNextDouble())
        {
            celciusTemp = in.nextDouble();
            fahrenheitTemp = (celciusTemp * 9/5) + 32;
            System.out.println("The temperature in Fahrenheit is: " + fahrenheitTemp);
    in.nextLine();
    done = true;
            if(fahrenheitTemp <= 32)
            {
                System.out.println("This is freezing point!!!");
            }
            else if (fahrenheitTemp >= 212)
            {
                System.out.println("This is boiling point!!!");
            }
            else;
        }
        else
        {
            trash = in.nextLine();
            System.out.println("You entered an invalid value. Please try again!");
        }
    }
    while (!done);
}
}
