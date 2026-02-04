//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//Java swing
import javax.swing.*;
import java.awt.*;
import javax.swing.border.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter time: ");
        String time = myScanner.nextLine();

        System.out.print("Enter initial y-coordinate velocity: ");
        String y_velocity = myScanner.nextLine();

        System.out.print("Enter initial y-coordinate position: ");
        String y_position = myScanner.nextLine();

        System.out.print("Enter y-coordinate gravity: ");
        String y_gravity = myScanner.nextLine();

        System.out.print("Enter initial x-coordinate velocity: ");
        String x_velocity = myScanner.nextLine();

        System.out.print("Enter initial x-coordinate position: ");
        String x_position = myScanner.nextLine();

        System.out.print("Enter x-coordinate gravity: ");
        String x_gravity = myScanner.nextLine();

        double t = Double.parseDouble(time);
        double gy = Double.parseDouble(y_gravity);
        double vy = Double.parseDouble(y_velocity);
        double y = Double.parseDouble(y_position);
        double gx = Double.parseDouble(x_gravity);
        double vx = Double.parseDouble(x_velocity);
        double x = Double.parseDouble(x_position);

        double yc = y + vy * t + .5 * gy * t * t;
        double xc = x + vx * t + .5 * gx * t * t;

        System.out.println(String.format("Position (x,y): %.2f, %.2f", xc, yc));
    }
}
