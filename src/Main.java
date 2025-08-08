
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // WILL USE TERNARY OPERATOR TO FAMILIARIZE OURSELF
        // Using String for the unit due to toUpperCase, take input and make it uppercase automatically
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit? (C of F):  ");
        unit = scanner.next().toUpperCase(); // this is an example of method chaining

        //TERNARY OPERATOR: (condition) ? true : false;
        //using ".equals()" because Strings has a built in method
        // if unit is "C" will use (temp - 32) * 5 / 9
        // if unit is "F" will use (temp * 5 / 9) + 32;
        newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 9 / 5) + 32;

        //printf to have better format
        // placeholder is %'
        // displaying a double is f
        // to display one digit .1
        // %s to display string which is unit
        System.out.printf("%.1f°%s", newTemp, unit);
        scanner.close();
    }
}