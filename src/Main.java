import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Declaration
        String firstName, lastName;
        double fine, ratePerBook;
        int totalBorrowers, days, booksBorrowed;

        System.out.println("Enter the total number of borrowers: \n");
        totalBorrowers = scanner.nextInt();
        scanner.nextLine();     // consumes the leftover-newline

        // create an array to store each person who borrowed a book
        Borrower[] libraryBorrowers = new Borrower[totalBorrowers];

        for (int i = 0; i < libraryBorrowers.length; i++) {
            // user input
            System.out.println("Enter first name: ");
            firstName = scanner.nextLine();

            System.out.println("Enter last name: ");
            lastName = scanner.nextLine();

            System.out.println("Enter the total number of days borrowed: ");
            days = scanner.nextInt();

            System.out.println("Enter total books borrowed: ");
            booksBorrowed = scanner.nextInt();

            System.out.println("Enter rate per book: ");
            ratePerBook = scanner.nextDouble();

            // creates a borrower object to store their details, the borrower object is stored in the array
            libraryBorrowers[i] = new Borrower(firstName, lastName, booksBorrowed, ratePerBook);

            libraryBorrowers[i].setFine(100.00);
            libraryBorrowers[i].calculateTotal(days);
        }

        sortBorrowers(libraryBorrowers);

        System.out.print("\n----- Receipt -----\n");

        for (int i = 0; i < libraryBorrowers.length; i++) {
            System.out.println(libraryBorrowers[i].getFirstName() + " " + libraryBorrowers[i].getLastName());
            System.out.println("Books borrowed: " + libraryBorrowers[i].getBooksBorrowed());
            System.out.println("Rate per book: R" + libraryBorrowers[i].getRatePerBook());
            System.out.println("Fine: R" + libraryBorrowers[i].getFine());
            System.out.println("Total fee: R" + libraryBorrowers[i].getTotal());
        }

    }

    // Bubble sort -> sort borrowers from the one with the highest total to the lowest total
    public static void sortBorrowers(Borrower[] libraryBorrowers) {
        Borrower temp;

        for (int j = 0; j < libraryBorrowers.length; j++) {
            for (int i = 0; i < libraryBorrowers.length - 1; i++) {
                if (libraryBorrowers[i].getTotal() < libraryBorrowers[j + 1].getTotal()) {
                    temp = libraryBorrowers[j];
                    libraryBorrowers[j] = libraryBorrowers[j + 1];
                    libraryBorrowers[j + 1] = temp;
                }
            }
        }
    }

}


