package fr.epita.library.datamodel;

public class EBook extends Book{
    private Double fileSizeMB;
    private Integer downloadLimit;

    public EBook(String isbn, String title, Integer publicationYear, String category, Double fileSizeMB, Integer downloadLimit) {
        super(isbn, title, publicationYear, category);
        this.fileSizeMB = fileSizeMB;
        this.downloadLimit = downloadLimit;
    }

    public Double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(Double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    public Integer getDownloadLimit() {
        return downloadLimit;
    }

    public void setDownloadLimit(Integer downloadLimit) {
        this.downloadLimit = downloadLimit;
    }
}
