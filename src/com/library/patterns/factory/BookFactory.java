package com.library.patterns.factory;

import com.library.models.Book;

/**
 * La clase BookFactory implementa el patrón Factory Method.  Centraliza
 * la creación de objetos Book, permitiendo variar la configuración
 * (por ejemplo, el precio) según el tipo de libro.  De este modo,
 * las clases que usan libros no conocen los detalles de cómo se
 * construyen.
 */
public class BookFactory {
    private BookFactory() {
        // La clase no necesita instanciarse
    }

    /**
     * Crea un libro con un precio predeterminado en función del género.
     *
     * @param id     identificador único
     * @param title  título del libro
     * @param author autor
     * @param genre  género (FICCION, TECNICO, REVISTA, etc.)
     * @return nueva instancia de Book con un precio sugerido
     */
    public static Book createBook(int id, String title, String author, String genre) {
        double basePrice;
        String g = (genre == null) ? "OTRO" : genre.trim().toUpperCase();
        switch (g) {
            case "FICCION":
                basePrice = 50.0;
                break;
            case "TECNICO":
                basePrice = 80.0;
                break;
            case "REVISTA":
                basePrice = 20.0;
                break;
            default:
                basePrice = 30.0;
                break;
        }
        return new Book(id, title, author, g, basePrice);
    }
}