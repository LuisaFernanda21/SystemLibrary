package com.library.models;

/**
 * La clase Book representa un libro dentro de la biblioteca.  Un libro
 * contiene un identificador único, un título, un autor, un género y un
 * precio.  Esta clase es utilizada por la clase Order y se crea a través
 * del patrón Factory para desacoplar la lógica de instanciación.
 */
public class Book {
    private final int id;
    private String title;
    private String author;
    private String genre;
    private double price;

    /**
     * Crea un nuevo libro.
     *
     * @param id     identificador único del libro
     * @param title  título del libro
     * @param author autor del libro
     * @param genre  género o categoría del libro
     * @param price  precio en una moneda cualquiera
     */
    public Book(int id, String title, String author, String genre, double price) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title must not be null or empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("author must not be null or empty");
        }
        if (genre == null || genre.trim().isEmpty()) {
            genre = "OTRO";
        }
        if (price < 0) {
            throw new IllegalArgumentException("price must be non-negative");
        }

        this.id = id;
        this.title = title.trim();
        this.author = author.trim();
        this.genre = genre.trim();
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title must not be null or empty");
        }
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("author must not be null or empty");
        }
        this.author = author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            this.genre = "OTRO";
            return;
        }
        this.genre = genre.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price must be non-negative");
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{" +
               "id=" + id +
               ", title='" + title + '\'' +
               ", author='" + author + '\'' +
               ", genre='" + genre + '\'' +
               ", price=" + price +
               '}';
    }
}