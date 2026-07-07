package library;

import java.util.Scanner;

public class Lms {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println(" LIBRARY MANAGEMENT SYSTEM ");
            System.out.println("==================================");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Register Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Save Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.addBook();
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    library.registerMember();
                    break;

                case 4:
                    library.viewMembers();
                    break;

                case 5:
                    library.issueBook();
                    break;

                case 6:
                    library.returnBook();
                    break;

                case 7:
                    library.saveBooks();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}