package library;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    public static void saveBooks(ArrayList<Book> books) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("books.txt"));

            for (Book b : books) {

                bw.write(
                    b.getBookId() + "," +
                    b.getTitle() + "," +
                    b.getAuthor() + "," +
                    b.isAvailable()
                );

                bw.newLine();
            }

            bw.close();

            System.out.println("Books Saved Successfully!");

        } catch (IOException e) {

            System.out.println("Error Saving Books!");
        }

    }

}