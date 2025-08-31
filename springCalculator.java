import java.util.Scanner; // Allows us to take input from user
import java.util.InputMismatchException; // Used for error handling

public class springCalculator {
    public static class Welcome {
        int oneOrZero;
        Scanner input;

        public Welcome(Scanner input) {
            this.input = input; 
        }

        // Boolean displayWelcome() used in the main method in order to go forward with calculator or not
        public boolean displayWelcome() {
            System.out.print("WELCOME TO THE SPRING WEIGHT CALCULATOR (0 TO QUIT, 1 TO PROCEED): ");
            oneOrZero = input.nextInt();
            if (oneOrZero == 1) {
                return true;
            } else {
                System.out.print("GOODBYE!");
                return false;
            }
        }
    }

    public static class Input {
        double D = 0.0;
        double d = 0.0;
        int N = 0;
        boolean bool = true;
        Scanner input;

        public Input(Scanner input) {
            this.input = input; 
        }
        
        // Error handling. accounts for negative scalar, out of bounds, if integer N is inputted as a decimal, and string inputs
        public <T> T getValidInput(String intake, Class<T> type, Double... bounds) {
            while (true) {
                try {
                    System.out.print(intake);
                    if (type == Double.class) {
                        double value = input.nextDouble();
                        if (value < 0) {
                            System.out.print("ENTER A POSITIVE INPUT\n");
                        } else if (bounds.length == 2 && (value < bounds[0] || value > bounds[1])) {
                            System.out.print("INPUT MUST BE WITHIN BOUNDS\n");
                        } else {
                            // Since method is generic, cannot return value with (int) or (double), need to return T
                            return type.cast(value); 
                        }
                    } else if (type == Integer.class) {
                        double tempN = input.nextDouble(); 
                        if (tempN < 0) {
                            System.out.print("N SHOULD BE A POSITIVE INTEGER\n");
                        } else if (tempN % 1 != 0) {
                            System.out.print("N SHOULD BE AN INTEGER\n");
                        } else {
                            int value = (int) tempN;
                            if (bounds.length == 2 && (value >= bounds[0] && value <= bounds[1])) {
                                // Since method is generic, cannot return value with (int) or (double), need to return T
                                return type.cast(value); 
                            } else {
                                System.out.print("INPUT MUST BE WITHIN BOUNDS\n");
                            }
                        }
                    }
                // String input taken into account via InputMismatchException e error. All other errors are handled above
                } catch (InputMismatchException e) {
                    System.out.print("ENTER A VALID INPUT\n");
                    input.next(); 
                }
            }
        }

        // Retaining modularity by calling the getValidInput three times inside another method, instead of calling it three times in the main method
        public void getInputs() {
            D = getValidInput("Enter coil diameter D (m): ", Double.class, 0.25, 1.3);
            d = getValidInput("Enter wire diameter d (m): ", Double.class, 0.05, 2.0);
            N = getValidInput("Enter number of turns N: ", Integer.class, 1.0, 15.0);
        }
    }

    public static class Calculation {
        final double g = 9.81;
        double m = 0.0;
        double w = 0.0;

        // D, d and N passed into doCalculation() method as parameters and processes the simple calculation
        public void doCalculation(double D, double d, int N) {
            m = (N + 2) * D * (d * d);
            w = m * g;
        }
    }
    
    public static class Output {
        public void displayOutput(double w) {
            // Operations for truncation for 2 decimal places
            w *= 100;
            w = (int) w;
            w /= 100;
            System.out.print("Weight: " + w + " kgm/s^2\n");
            System.out.print("GOODBYE!\n");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 

        // Main menu
        Welcome welcomeUser = new Welcome(scanner);

        if (welcomeUser.displayWelcome()) {
            // Getting input D,d and N from user
            Input processInput = new Input(scanner);
            processInput.getInputs();

            // Implement mass equation by passing D,d and N input as parameters into doCalculation() method
            Calculation processCalculation = new Calculation();
            processCalculation.doCalculation(processInput.D, processInput.d, processInput.N);

            // Displaying output after successfully completing calculation
            Output getOutput = new Output();
            getOutput.displayOutput(processCalculation.w);
        }
        scanner.close(); 
    }
}
