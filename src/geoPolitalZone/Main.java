
package geoPolitalZone;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StateZoneFinder finder = new StateZoneFinder();
            System.out.print("Enter a Nigerian state: ");
        String stateName = input.nextLine();

        try {
            GeoPoliticalZone zone = finder.findZone(stateName);

            System.out.println("Geopolitical Zone: " + zone);

        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid state name!");
        }

    }
}

