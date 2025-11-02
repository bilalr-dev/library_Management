package fr.epita.library.datamodel;

public class BookAuthorAssignment {
    private String role;
    private Book book;
    private Author author;

    public BookAuthorAssignment(String role, Book book, Author author) {
        this.role = role;
        this.book = book;
        this.author = author;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
