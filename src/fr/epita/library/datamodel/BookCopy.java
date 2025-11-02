package fr.epita.library.datamodel;

public class BookCopy {
    private String copyId;
    private String status;
    private Book book;

    public BookCopy(String copyId, String status, Book book) {
        this.copyId = copyId;
        this.status = status;
        this.book = book;
    }

    public String getCopyId() {
        return copyId;
    }

    public void setCopyId(String copyId) {
        this.copyId = copyId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }
}
