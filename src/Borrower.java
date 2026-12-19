public class Borrower {

    // Declaration
    // 'private' ensures that the field can't be read or changed by other classes directly
    private String firstName, lastName;
    private int booksBorrowed;
    private double ratePerBook, fine, total;

    // Default Constructor
    public Borrower() {
    }

    // Overloaded Constructor
    public Borrower(String firstName, String lastName, int booksBorrowed, double ratePerBook) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.booksBorrowed = booksBorrowed;
        this.ratePerBook = ratePerBook;
    }

    // Setter
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBooksBorrowed(int booksBorrowed) {
        this.booksBorrowed = booksBorrowed;
    }

    public void setRatePerBook(double ratePerBook) {
        this.ratePerBook = ratePerBook;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    // Getter
    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public int getBooksBorrowed() {
        return booksBorrowed;
    }

    public double getRatePerBook() {
        return ratePerBook;
    }

    public double getFine() {
        return fine;
    }

    public double getTotal() {
        return total;
    }

    // Method to calculate total
    public void calculateTotal(int days) {
        this.total = booksBorrowed * ratePerBook;

        if (days <= 5) {
        } else if (days == 6 && days <= 10) {
            this.total = this.total + fine + this.total * 0.15;
        } else if (days > 10) {
            this.total = this.total + fine + this.total * 0.25;
        }
    }


}
