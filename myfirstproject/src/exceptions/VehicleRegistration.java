package exceptions;


import java.util.Scanner;

// Custom Exception 1
class InvalidLicenseNumberException extends Exception {
    InvalidLicenseNumberException(String message) {
        super(message);
    }
}

// Custom Exception 2
class InvalidAgeForRegistrationException extends Exception {
    InvalidAgeForRegistrationException(String message) {
        super(message);
    }
}

// Custom Exception 3
class DrivingTestNotQualifiedException extends Exception {
    DrivingTestNotQualifiedException(String message) {
        super(message);
    }
}

// Custom Exception 4
class InsufficientAmountException extends Exception {
    InsufficientAmountException(String message) {
        super(message);
    }
}

// Main Class
public class VehicleRegistration {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Customer Age: ");
            int customerAge = sc.nextInt();

            System.out.print("Enter License Number: ");
            String licenseNumber = sc.next();

            System.out.print("Are you qualified in driving test? (true/false): ");
            boolean isDriveTestQualified = sc.nextBoolean();

            System.out.print("Enter Registration Amount: ");
            double amount = sc.nextDouble();

            // Checking Age
            if (customerAge < 18) {
                throw new InvalidAgeForRegistrationException(
                    "Invalid Age! Age must be 18 or above."
                );
            }

            // Checking License Number
            if (licenseNumber.length() < 8) {
                throw new InvalidLicenseNumberException(
                    "Invalid License Number! Minimum 8 characters required."
                );
            }

            // Checking Driving Test
            if (!isDriveTestQualified) {
                throw new DrivingTestNotQualifiedException(
                    "Driving Test Not Qualified!"
                );
            }

            // Checking Amount
            if (amount < 1500) {
                throw new InsufficientAmountException(
                    "Insufficient Amount! Minimum amount is 1500."
                );
            }

            System.out.println("Registration Successful!");

        } catch (InvalidAgeForRegistrationException |
                 InvalidLicenseNumberException |
                 DrivingTestNotQualifiedException |
                 InsufficientAmountException e) {

            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct data.");
        }

        sc.close();
    }
}
