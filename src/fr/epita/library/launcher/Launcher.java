package fr.epita.library.launcher;

import fr.epita.library.datamodel.*;
import fr.epita.library.services.LibraryService;

import java.util.Calendar;
import java.util.Date;

public class Launcher {
    public static void main(String[] args) {
        //2 Members
        Member regularMember = new Member("Regular Member", "test@email.com");
        Member premiumMember = new Member("Premium Member", "premium@email.com");
        //3 Authors
        Author author1 = new Author("Alfred", "France");
        Author author2 = new Author("Francisco", "USA");
        Author author3 = new Author("Fernando", "Mexico");
        //3 Books
        PrintedBook printedBookHardCover = new PrintedBook(
                "01238320",
                "How to programm",
                2022,
                "Programming",
                390,
                "HARDCOVER"
        );
        PrintedBook printedBookPaperBack = new PrintedBook(
                "01238312",
                "Days of our life",
                2003,
                "Life",
                120,
                "PAPERBACK"
        );

        EBook eBook = new EBook(
                "01238320",
                "Half Life",
                2010,
                "General",
                12.5D,
                5
        );

        BookAuthorAssignment  bookAuthorAssignment = new BookAuthorAssignment(
                "AUTHOR",
                printedBookHardCover,
                author1);
        BookAuthorAssignment  bookAuthorAssignment2 = new BookAuthorAssignment(
                "AUTHOR",
                printedBookHardCover,
                author2
        );
        BookAuthorAssignment  bookAuthorAssignment3 = new BookAuthorAssignment(
                "AUTHOR",
                printedBookPaperBack,
                author1
        );
        BookAuthorAssignment  bookAuthorAssignment4 = new BookAuthorAssignment(
                "CO_AUTHOR",
                eBook,
                author3
        );

        //creating copies

        BookCopy bookCopy = new BookCopy("cp1","AVAILABLE",printedBookHardCover);
        BookCopy bookCopy1 = new BookCopy("cp2","LOST",printedBookHardCover);
        BookCopy bookCopy2 = new BookCopy("cp3","AVAILABLE",printedBookHardCover);
        BookCopy bookCopy3 = new BookCopy("cp4","BORROWED",printedBookHardCover);
        BookCopy bookCopy4 = new BookCopy("cp5","BORROWED",printedBookHardCover);

        BookCopy bookCopy5 = new BookCopy("cp6","LOST",printedBookPaperBack);
        BookCopy bookCopy6 = new BookCopy("cp7","AVAILABLE",printedBookPaperBack);
        BookCopy bookCopy7 = new BookCopy("cp8","AVAILABLE",printedBookPaperBack);
        BookCopy bookCopy8 = new BookCopy("cp9","BORROWED",printedBookPaperBack);
        BookCopy bookCopy9 = new BookCopy("cp10","BORROWED",printedBookPaperBack);

        BookCopy bookCopy10 = new BookCopy("cp11","BORROWED",eBook);
        BookCopy bookCopy11 = new BookCopy("cp12","BORROWED",eBook);
        BookCopy bookCopy12 = new BookCopy("cp13","AVAILABLE",eBook);
        BookCopy bookCopy13 = new BookCopy("cp14","AVAILABLE",eBook);
        BookCopy bookCopy14 = new BookCopy("cp15","LOST",eBook);

        //Borrow - Store BookLoan objects
        BookLoan loan1 = LibraryService.borrowBook(premiumMember, bookCopy, 28);
        BookLoan loan2 = LibraryService.borrowBook(premiumMember, bookCopy2, 14);
        BookLoan loan3 = LibraryService.borrowBook(regularMember, bookCopy12, 7);

        //Return - Test returning on time (no fine)
        // Borrow with 28 days, return immediately (will be before due date)
        Double fine1 = LibraryService.returnBook(loan1);
        System.out.println("=== Return Test 1: On Time ===");
        System.out.println("Member: " + loan1.getMember().getName());
        System.out.println("Book: " + loan1.getBookCopy().getBook().getTitle());
        System.out.println("Loan Date: " + loan1.getLoanDate());
        System.out.println("Due Date: " + loan1.getDueDate());
        System.out.println("Return Date: " + loan1.getReturnDate());
        System.out.println("Fine: " + fine1 + " (returned early, no fine)");
        System.out.println();

        //Return - Test returning late (with fine calculation)
        // Manually set due date to past to simulate late return
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        cal.add(Calendar.DAY_OF_YEAR, -5); // Set due date 5 days ago
        Date pastDueDate = cal.getTime();
        loan2.setDueDate(pastDueDate);
        Double fine2 = LibraryService.returnBook(loan2);
        System.out.println("=== Return Test 2: Late Return ===");
        System.out.println("Member: " + loan2.getMember().getName());
        System.out.println("Book: " + loan2.getBookCopy().getBook().getTitle());
        System.out.println("Loan Date: " + loan2.getLoanDate());
        System.out.println("Due Date: " + loan2.getDueDate() + " (set to past to simulate late return)");
        System.out.println("Return Date: " + loan2.getReturnDate());
        System.out.println("Fine: " + fine2 + " (late return, 1€ per day)");
        System.out.println();
        //Display all loan information
        System.out.println("=== All Loan Information ===");
        System.out.println("Loan 1:");
        System.out.println("  Member: " + loan1.getMember().getName());
        System.out.println("  Book: " + loan1.getBookCopy().getBook().getTitle());
        System.out.println("  Loan Date: " + loan1.getLoanDate());
        System.out.println("  Due Date: " + loan1.getDueDate());
        System.out.println("  Return Date: " + loan1.getReturnDate());
        System.out.println("  Fine: " + (loan1.getFine() != null ? loan1.getFine() : 0.0));
        System.out.println("  Status: " + loan1.getBookCopy().getStatus());
        System.out.println();

        System.out.println("Loan 2:");
        System.out.println("  Member: " + loan2.getMember().getName());
        System.out.println("  Book: " + loan2.getBookCopy().getBook().getTitle());
        System.out.println("  Loan Date: " + loan2.getLoanDate());
        System.out.println("  Due Date: " + loan2.getDueDate());
        System.out.println("  Return Date: " + loan2.getReturnDate());
        System.out.println("  Fine: " + (loan2.getFine() != null ? loan2.getFine() : 0.0));
        System.out.println("  Status: " + loan2.getBookCopy().getStatus());
        System.out.println();

        System.out.println("Loan 3:");
        System.out.println("  Member: " + loan3.getMember().getName());
        System.out.println("  Book: " + loan3.getBookCopy().getBook().getTitle());
        System.out.println("  Loan Date: " + loan3.getLoanDate());
        System.out.println("  Due Date: " + loan3.getDueDate());
        System.out.println("  Return Date: " + (loan3.getReturnDate() != null ? loan3.getReturnDate() : "Not returned yet"));
        System.out.println("  Fine: " + (loan3.getFine() != null ? loan3.getFine() : "Not calculated"));
        System.out.println("  Status: " + loan3.getBookCopy().getStatus());
        System.out.println();

        //Display book-author relationships (demonstrate many-to-many query)
        System.out.println("=== Book-Author Relationships (Many-to-Many) ===");
        System.out.println("Book: " + printedBookHardCover.getTitle());
        System.out.println("  Authors:");
        System.out.println("    - " + author1.getName() + " (" + bookAuthorAssignment.getRole() + ")");
        System.out.println("    - " + author2.getName() + " (" + bookAuthorAssignment2.getRole() + ")");
        System.out.println();

        System.out.println("Author: " + author1.getName() + " (wrote multiple books):");
        System.out.println("  - " + printedBookHardCover.getTitle() + " (" + bookAuthorAssignment.getRole() + ")");
        System.out.println("  - " + printedBookPaperBack.getTitle() + " (" + bookAuthorAssignment3.getRole() + ")");
        System.out.println();

        System.out.println("Book: " + eBook.getTitle());
        System.out.println("  Authors:");
        System.out.println("    - " + author3.getName() + " (" + bookAuthorAssignment4.getRole() + ")");
        System.out.println();



    }
}
