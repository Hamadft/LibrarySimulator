//Hamad fahad altuwaijri id : 446106224
//Ramy fahad alsaab      id : 446101983
public class Member {

    private int id;

    public int id() {
        return id;
    }

    private String name;

    public String name() {
        return name;
    }

    private int borrowedCount;
    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    public static double TotalRevenue = 0;
    public static int TotalViewBorrowed = 0;
    public static int TotalBorrows = 0;
    public static int TotalReturns = 0;


    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
        this.numViewBorrowed = 0;
        this.numBorrows = 0;
        this.numReturns = 0;
        this.sessionFees = 0;
    }

    private boolean canBorrow() {
        if (borrowedCount < 5) {
            return true;
        } else {
            return false;
        }
    }

    private boolean canReturn() {
        if (borrowedCount > 0) {
            return true;
        } else {
            return false;
        }
    }

    public void viewBorrowedCount() {
        System.out.println("====================================");
        System.out.println("Your have " + borrowedCount + " borrwed Books");
        numViewBorrowed++;
    }

    public boolean borrowOne() {
        if (canBorrow()) { // Check if the user have less then 5 books
            numBorrows++;
            borrowedCount++;
            TotalRevenue += 0.5;
            sessionFees += 0.5;
            TotalBorrows++;
            return true;
        } else {// if the user have more then 4 books
            return false;
        }
    }

    public boolean returnOne() {
        if (canReturn()) {// Check if the user have more then 0 books
            borrowedCount--;
            numReturns++;
            TotalReturns++;
            return true;
        } else {// if the user have less than 1 books
            return false;
        }

    }

    public void displayStatistics() {
        System.out.println("====================================");
        System.out.println("Number of books borrowed : " + numBorrows);
        System.out.println("Number of books returned : " + numReturns);
        System.out.println("Total fees : " + sessionFees);
    }

    public void reset() {
        sessionFees = 0;
        numBorrows = 0;
        numReturns = 0;
    }
}