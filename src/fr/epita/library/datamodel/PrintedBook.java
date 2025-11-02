package fr.epita.library.datamodel;

public class PrintedBook extends Book{
    private Integer pages;
    private String format;

    public PrintedBook(String isbn, String title, Integer publicationYear, String category, Integer pages, String format) {
        super(isbn, title, publicationYear, category);
        this.pages = pages;
        this.format = format;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}
