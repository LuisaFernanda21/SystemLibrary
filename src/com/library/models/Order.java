package com.library.models;

import com.library.patterns.strategy.DiscountStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * La clase Order representa un pedido o transacción realizada por un
 * cliente.  Contiene una lista de libros asociados y utiliza una
 * estrategia de descuento para calcular el precio final.  El uso de la
 * interfaz DiscountStrategy implementa el patrón Strategy para
 * desacoplar el cálculo del descuento de la clase.
 */
public class Order {
    private final int id;
    private final Customer customer;
    private final LocalDateTime dateTime;
    private final List<Book> books;
    private DiscountStrategy discountStrategy;

    public Order(int id, Customer customer, DiscountStrategy discountStrategy) {
        this.id = id;
        this.customer = Objects.requireNonNull(customer);
        this.dateTime = LocalDateTime.now();
        this.books = new ArrayList<>();
        this.discountStrategy = Objects.requireNonNull(discountStrategy);
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public List<Book> getBooks() {
        return books;
    }

    public DiscountStrategy getDiscountStrategy() {
        return discountStrategy;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = Objects.requireNonNull(discountStrategy);
    }

    /**
     * Agrega un libro al pedido.
     *
     * @param book libro a agregar
     */
    public void addBook(Book book) {
        books.add(book);
    }

    /**
     * Calcula el valor total sin descuentos.
     *
     * @return suma de los precios de todos los libros
     */
    public double getSubtotal() {
        return books.stream()
                    .mapToDouble(Book::getPrice)
                    .sum();
    }

    /**
     * Aplica la estrategia de descuento para calcular el valor final del pedido.
     *
     * @return monto total luego de aplicar el descuento
     */
    public double getTotal() {
        return discountStrategy.applyDiscount(getSubtotal());
    }

    @Override
    public String toString() {
        String bookTitles = books.stream()
                                 .map(Book::getTitle)
                                 .collect(Collectors.joining(", "));
        return "Order{" +
               "id=" + id +
               ", customer=" + customer.getName() +
               ", dateTime=" + dateTime +
               ", books=[" + bookTitles + ']' +
               ", subtotal=" + String.format("%.2f", getSubtotal()) +
               ", total=" + String.format("%.2f", getTotal()) +
               '}';
    }
}