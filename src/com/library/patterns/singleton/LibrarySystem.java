package com.library.patterns.singleton;

import com.library.models.Book;
import com.library.models.Customer;
import com.library.models.Order;
import com.library.patterns.strategy.DiscountStrategy;
import com.library.patterns.strategy.NoDiscountStrategy;
import com.library.patterns.strategy.MemberDiscountStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Clase Singleton que administra los datos del sistema de biblioteca.
 * Contiene las listas de usuarios, libros y pedidos.  Esta clase
 * encapsula la lógica de negocio básica, como registrar clientes o
 * libros, buscar elementos y crear pedidos.  Sólo puede existir una
 * instancia de LibrarySystem, accedida a través de getInstance().
 */
public class LibrarySystem {
    private static LibrarySystem instance;

    private final List<Book> books;
    private final List<Customer> customers;
    private final List<Order> orders;
    // Generadores de identificadores únicos
    private final AtomicInteger bookIdGenerator = new AtomicInteger(1);
    private final AtomicInteger customerIdGenerator = new AtomicInteger(1);
    private final AtomicInteger orderIdGenerator = new AtomicInteger(1);

    private LibrarySystem() {
        books = new ArrayList<>();
        customers = new ArrayList<>();
        orders = new ArrayList<>();
    }

    /**
     * Devuelve la única instancia del sistema.  Si aún no se ha
     * creado, la instancia se inicializa de forma perezosa.
     *
     * @return instancia de LibrarySystem
     */
    public static synchronized LibrarySystem getInstance() {
        if (instance == null) {
            instance = new LibrarySystem();
        }
        return instance;
    }

    /**
     * Registra un nuevo libro y devuelve el objeto creado.  Se
     * asigna un identificador incremental único.
     */
    public Book registerBook(String title, String author, String genre, double price) {
        int id = bookIdGenerator.getAndIncrement();
        // Si el precio es menor o igual a cero, se utiliza la fábrica para
        // calcular un precio base según el género.  De esta manera se
        // ejemplifica el uso del patrón Factory Method dentro del
        // sistema sin exponer la lógica de creación a las clases que
        // invocan registerBook().
        Book book;
        // Sanitizar entradas básicas
        String t = (title == null) ? "" : title.trim();
        String a = (author == null) ? "" : author.trim();
        double p = price;
        try {
            if (p <= 0) {
                book = com.library.patterns.factory.BookFactory.createBook(id, t, a, genre);
            } else {
                book = new Book(id, t, a, genre, p);
            }
        } catch (IllegalArgumentException ex) {
            // Propagar una excepción con contexto para que la capa superior la maneje
            throw new IllegalArgumentException("Failed to create book: " + ex.getMessage(), ex);
        }
        books.add(book);
        return book;
    }

    /**
     * Registra un nuevo cliente y devuelve el objeto creado.
     */
    public Customer registerCustomer(String name, String email, String membershipLevel) {
        int id = customerIdGenerator.getAndIncrement();
        Customer customer = new Customer(id, name, email, membershipLevel);
        customers.add(customer);
        return customer;
    }

    /**
     * Crea un nuevo pedido para un cliente.  Se determina la
     * estrategia de descuento en función del nivel de membresía.
     */
    public Order createOrder(Customer customer) {
        int id = orderIdGenerator.getAndIncrement();
        DiscountStrategy strategy;
        // Aplica un 10 % de descuento a miembros Premium
        if ("PREMIUM".equalsIgnoreCase(customer.getMembershipLevel())) {
            strategy = new MemberDiscountStrategy(0.10);
        } else {
            strategy = new NoDiscountStrategy();
        }
        Order order = new Order(id, customer, strategy);
        orders.add(order);
        return order;
    }

    /**
     * Devuelve todas las instancias de libros.
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Devuelve todos los clientes registrados.
     */
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    /**
     * Devuelve todos los pedidos realizados.
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    /**
     * Busca un libro por su identificador.
     */
    public Optional<Book> findBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    /**
     * Filtra los libros por género utilizando programación funcional.
     */
    public List<Book> findBooksByGenre(String genre) {
        return books.stream()
                    .filter(b -> b.getGenre().equalsIgnoreCase(genre))
                    .collect(Collectors.toList());
    }

    /**
     * Busca libros cuyo título contenga una cadena de búsqueda
     */
    public List<Book> searchBooksByTitle(String query) {
        return books.stream()
                    .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
    }
}