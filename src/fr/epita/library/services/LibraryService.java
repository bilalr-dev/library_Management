package fr.epita.library.services;

import fr.epita.library.datamodel.*;

import java.time.LocalDate;
import java.time.Year;
import java.util.Calendar;
import java.util.Date;

public class LibraryService {
    public static BookLoan borrowBook(Member member, BookCopy bookCopy, int daysToReturn){
        //Get current date:
        Date loanDate = new Date();
        //Calculate due date
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(loanDate);
        calendar.add(Calendar.DAY_OF_YEAR, daysToReturn);
        Date dueDate = calendar.getTime();

        //Create BookLoan:
        BookLoan bookLoan = new BookLoan(member, bookCopy, loanDate, dueDate);
        //Update book status:
        bookCopy.setStatus("BORROWED");
        return bookLoan;
    }
    public static Double returnBook(BookLoan loan){
        // Set returnDate to current date
        Date returnDate = new Date();
        loan.setReturnDate(returnDate);

        Double fine = calculateFine(loan);
        loan.setFine(fine);

        // Update bookCopy status to "AVAILABLE"
        loan.getBookCopy().setStatus("AVAILABLE");

        // Return the fine amount
        return fine;
    }

    public static Double calculateFine(BookLoan loan){
        // Returns 0 if not returned or returned on time
        if (loan.getReturnDate() == null || !loan.getReturnDate().after(loan.getDueDate())) {
            return 0.0;
        }
        // Returns (returnDate - dueDate) * 1.0 if late
        long diffInMillis = loan.getReturnDate().getTime() - loan.getDueDate().getTime();
        long diffInDays = diffInMillis / (1000 * 60 * 60 * 24);
        return diffInDays * 1.0;
    }
}
