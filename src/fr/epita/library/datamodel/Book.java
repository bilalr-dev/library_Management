package fr.epita.library.datamodel;

public class Book {
    private String isbn;
    private String title;
    private Integer publicationYear;
    private String category;

    protected Book(String isbn, String title, Integer publicationYear, String category) {
        this.isbn = isbn;
        this.title = title;
        this.publicationYear = publicationYear;
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
