import java.util.ArrayList;
import java.util.Scanner;

/**
 * Christopher Craig
 * August 9, 2026
 *
 * Program 1
 *
 * Builds an ArrayList of at least ten Strings, prints the collection with a
 * for-each loop, then lets the user request a single element by index.
 * The requested index is read in as a String and converted with
 * Integer.valueOf() (autoboxing), which is later auto-unboxed to a
 * primitive int when it is used to index into the ArrayList. Retrieval is
 * wrapped in a try/catch block so an invalid index reports
 * "Out of Bounds" instead of crashing the program.
 */
public class ArrayListElementViewer {

    public static void main(String[] args) {

        // Build the ArrayList with a minimum of 10 Strings
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Orange");
        colors.add("Yellow");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Indigo");
        colors.add("Violet");
        colors.add("Black");
        colors.add("White");
        colors.add("Gray");

        // Print the ArrayList using a for-each loop
        System.out.println("Color list:");
        for (String color : colors) {
            System.out.println(color);
        }

        Scanner input = new Scanner(System.in);
        System.out.print("\nEnter the index of the element you would like to see again (0-"
                + (colors.size() - 1) + "): ");
        String userInput = input.nextLine();

        // Autoboxing: Integer.valueOf() wraps the primitive result of
        // Integer.parseInt() into an Integer object
        Integer requestedIndex = Integer.valueOf(Integer.parseInt(userInput));

        try {
            // Auto-unboxing: the Integer object is automatically converted
            // back to a primitive int when used to index into the ArrayList
            String selected = colors.get(requestedIndex);
            System.out.println("Element at index " + requestedIndex + ": " + selected);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Exception thrown: Out of Bounds");
        }

        input.close();
    }
}
