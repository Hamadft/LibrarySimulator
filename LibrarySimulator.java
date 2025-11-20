//Hamad fahad altuwaijri id : 446106224
//Ramy fahad alsaab      id : 446101983
import java.util.Scanner;

public class LibrarySimulator {
	public static void main(String[] args) {

		Member userOne = new Member(101, "Hamad", 3);
		Member userTwo = new Member(102, "Ramy", 4);
		Member userThree = new Member(103, "Read", 5);
		Member currentUser = userOne;

		System.out.println("Welcome to the Library Simulator System ");
		System.out.println();
		int userChoice = -1;
		while (userChoice != 3) { // if the user chose 3 he will exit this loop
			System.out.println("====================================");
			System.out.println("Chose from the menu below:");
			System.out.println("Enter 1 to select a user account ");
			System.out.println("Enter 2 to login as admin ");
			System.out.println("Enter 3 to Exit ");
			System.out.print("your choice : ");
			Scanner sc = new Scanner(System.in);
			userChoice = sc.nextInt();
			int userAccountChoice = -1;
			switch (userChoice) {
				case 1:
					System.out.println("====================================");
					System.out.println("Select a user by id: ");
					System.out.println("Enter " + userOne.id() + " to select the user " + userOne.name() + " with id "
							+ userOne.id());
					System.out.println("Enter " + userTwo.id() + " to select the user " + userTwo.name() + " with id "
							+ userTwo.id());
					System.out.println("Enter " + userThree.id() + " to select the user " + userThree.name()
							+ " with id " + userThree.id());
					System.out.print("your choice : ");

					int userChoiceAccount = sc.nextInt();
					if (userChoiceAccount == userOne.id()) {
						currentUser = userOne;
					} else if (userChoiceAccount == userTwo.id()) {
						currentUser = userTwo;
					} else if (userChoiceAccount == userThree.id()) {
						currentUser = userThree;
					}
					//Reset session statics
					currentUser.reset();
					while (userAccountChoice != 5) {// if the user chose 5 he exit this loop
						System.out.println("====================================");
						System.out.println("Chose from the menu below:");
						System.out.println("Enter 1 to View Borrowed Books Count ");
						System.out.println("Enter 2 to Borow Book (fee 0.5 credit)");
						System.out.println("Enter 3 to Return Book");
						System.out.println("Enter 4 to View Session Summary");
						System.out.println("Enter 5 to Exit Main menu");
						System.out.print("your choice : ");
						userAccountChoice = sc.nextInt();

						switch (userAccountChoice) {
							case 1:
								currentUser.viewBorrowedCount();
								break;
							case 2:
								if (currentUser.borrowOne()) { // success when the user have less then 5 books
									System.out.println("====================================");
									System.out.println("Borrow book succeeded");
								} else {// fails when the user have more then 4 books
									System.out.println("====================================");
									System.out.println("Borrowing book failed (you have exceeded the limit)");
								}
								break;

							case 3:
								if (currentUser.returnOne()) {// success when the user have more then 0 books
									System.out.println("====================================");
									System.out.println("Return book succeeded");
								} else {// fails when the user have less than 1 books
									System.out.println("====================================");
									System.out.println("Return book failed (you do not have any books)");
								}
								break;
							case 4:
								// Session statistic
								currentUser.displayStatistics();
								break;
							case 5:// Exit from this loop
								System.out.println("====================================");
								System.out.println("Exiting to main menu ...");
								break;
						}
					}
					break;
				case 2:
					int adminChoice = -1;
					while (adminChoice != 3) {// if the user chose 3 he exit this loop
						System.out.println("====================================");
						System.out.println("Chose from the menu below:");
						System.out.println("Enter 1 to view total revenue");
						System.out.println("Enter 2 to view most frequnet operation");
						System.out.println("Enter 3 to exit to main menu");
						System.out.print("your choice : ");
						adminChoice = sc.nextInt();
						switch (adminChoice) {
							case 1:
								System.out.println("====================================");
								System.out.println("The total revenue is " + Member.TotalRevenue);
								break;
							case 2:
								if (Member.TotalReturns > Member.TotalBorrows) {
									System.out.println("====================================");
									System.out.println("The most commonly performed operation is return book");
								} else if (Member.TotalReturns < Member.TotalBorrows) {
									System.out.println("====================================");
									System.out.println("The most commonly performed operation is borrow book");
								} else {// If it equals
									System.out.println("====================================");
									System.out.println("Both");
								}
								break;
							case 3:// Exit from this loop
								System.out.println("====================================");
								System.out.println("Exiting to main menu ...");
								break;
						}
					}
					break;
				case 3:// Exit from this loop
					System.out.println("====================================");
					System.out.println("Exiting ... see you next time.");
					System.out.println("====================================");
					break;
			}
		}
	}
}