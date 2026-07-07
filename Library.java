package library;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();
    ArrayList<Borrow> borrows = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // Add Book with Exception
    public void addBook() {

        try {

            System.out.print("Enter Book ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            for (Book b : books) {
                if (b.getBookId() == id) {
                    throw new BookAlreadyExistsException("Book already exists with ID: " + id);
                }
            }

            System.out.print("Enter Book Title : ");
            String title = sc.nextLine();

            System.out.print("Enter Author Name : ");
            String author = sc.nextLine();

            books.add(new Book(id, title, author));

            System.out.println("Book Added Successfully!");

        } catch (BookAlreadyExistsException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // View Books
    public void viewBooks() {
        for (Book b : books) {
            b.displayBook();
        }
    }

    // Register Member
    public void registerMember() {

        System.out.print("Enter Member ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();

        members.add(new Member(id, name, phone));

        System.out.println("Member Added!");
    }

    // View Members
    public void viewMembers() {
        for (Member m : members) {
            m.displayMember();
        }
    }

    // Issue Book
    public void issueBook() {

        System.out.print("Enter Book ID : ");
        int bookId = sc.nextInt();

        System.out.print("Enter Member ID : ");
        int memberId = sc.nextInt();

        for (Book b : books) {
            if (b.getBookId() == bookId && b.isAvailable()) {

                b.setAvailable(false);
                borrows.add(new Borrow(bookId, memberId));

                System.out.println("Book Issued!");
                return;
            }
        }

        System.out.println("Book Not Available!");
    }

    // Return Book
    public void returnBook() {

        System.out.print("Enter Book ID : ");
        int bookId = sc.nextInt();

        Borrow target = null;

        for (Borrow br : borrows) {
            if (br.getBookId() == bookId) {
                target = br;
                break;
            }
        }

        if (target == null) {
            System.out.println("Borrow Record Not Found!");
            return;
        }

        for (Book b : books) {
            if (b.getBookId() == bookId) {
                b.setAvailable(true);
                break;
            }
        }

        borrows.remove(target);

        System.out.println("Book Returned!");
    }

    // Save Books
    public void saveBooks() {
        FileManager.saveBooks(books);
    }
}