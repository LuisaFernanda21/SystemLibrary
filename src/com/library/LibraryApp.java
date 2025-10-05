package com.library;

import com.library.models.Book;
import com.library.models.Customer;
import com.library.models.Order;
import com.library.patterns.singleton.LibrarySystem;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Clase principal que contiene el método main.  Proporciona una
 * interfaz de línea de comandos para interactuar con el sistema de
 * biblioteca.  Se valida toda entrada del usuario utilizando
 * bloques try–catch, mostrando mensajes de error amigables y
 * evitando que la aplicación termine abruptamente.  También se
 * demuestran operaciones funcionales con streams para filtrar y
 * buscar elementos.
 */
public class LibraryApp {
    public static void main(String[] args) {
        LibrarySystem system = LibrarySystem.getInstance();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        System.out.println("Bienvenido al sistema de Biblioteca Digital");
        while (!exit) {
            printMenu();
            System.out.print("Seleccione una opción: ");
            try {
                int option = Integer.parseInt(scanner.nextLine());
                switch (option) {
                    case 1:
                        registerBook(system, scanner);
                        break;
                    case 2:
                        registerCustomer(system, scanner);
                        break;
                    case 3:
                        createOrder(system, scanner);
                        break;
                    case 4:
                        listBooks(system);
                        break;
                    case 5:
                        searchBooksByGenre(system, scanner);
                        break;
                    case 6:
                        searchBooksByTitle(system, scanner);
                        break;
                    case 7:
                        listOrders(system);
                        break;
                    case 8:
                        System.out.println("Saliendo del programa. ¡Hasta pronto!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException ex) {
                // Captura de error si el usuario no ingresa un número.
                System.out.println("Entrada no válida. Debe ingresar un número.");
            }
            System.out.println();
        }
        scanner.close();
    }

    /**
     * Imprime el menú principal.
     */
    private static void printMenu() {
        System.out.println("\nMenú principal");
        System.out.println("1. Registrar nuevo libro");
        System.out.println("2. Registrar nuevo cliente");
        System.out.println("3. Crear pedido");
        System.out.println("4. Listar libros disponibles");
        System.out.println("5. Buscar libros por género");
        System.out.println("6. Buscar libros por título");
        System.out.println("7. Listar pedidos realizados");
        System.out.println("8. Salir");
    }

    /**
     * Permite registrar un nuevo libro en el sistema.  Solicita al
     * usuario información básica y utiliza la fábrica interna del
     * sistema para asignar un precio predeterminado si el usuario no
     * especifica un valor positivo.
     */
    private static void registerBook(LibrarySystem system, Scanner scanner) {
        try {
            System.out.print("Título: ");
            String title = scanner.nextLine();
            System.out.print("Autor: ");
            String author = scanner.nextLine();
            System.out.print("Género (Ficcion/Tecnico/Revista/Otro): ");
            String genre = scanner.nextLine();
            System.out.print("Precio (ingrese 0 para usar precio predeterminado): ");
            double price;
            try {
                price = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Precio inválido, se utilizará precio predeterminado.");
                price = 0;
            }
            Book book = system.registerBook(title.trim(), author.trim(), genre.trim(), price);
            System.out.println("Libro registrado: " + book);
        } catch (Exception e) {
            System.out.println("Se produjo un error al registrar el libro: " + e.getMessage());
        }
    }

    /**
     * Registra un nuevo cliente.  Se solicita el nivel de membresía,
     * lo que más adelante condicionará el uso de la estrategia de
     * descuento.
     */
    private static void registerCustomer(LibrarySystem system, Scanner scanner) {
        try {
            System.out.print("Nombre: ");
            String name = scanner.nextLine();
            System.out.print("Correo electrónico: ");
            String email = scanner.nextLine();
            System.out.print("Nivel de membresía (ESTANDAR/PREMIUM): ");
            String membership = scanner.nextLine();
            Customer customer = system.registerCustomer(name.trim(), email.trim(), membership.trim());
            System.out.println("Cliente registrado: " + customer);
        } catch (Exception e) {
            System.out.println("Se produjo un error al registrar el cliente: " + e.getMessage());
        }
    }

    /**
     * Crea un nuevo pedido para un cliente existente y permite
     * seleccionar los libros que formarán parte del mismo.  Se
     * valida que el cliente y los libros existan, mostrando mensajes
     * informativos cuando se introducen identificadores no válidos.
     */
    private static void createOrder(LibrarySystem system, Scanner scanner) {
        List<Customer> customers = system.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No hay clientes registrados. Primero cree un cliente.");
            return;
        }
        System.out.println("Clientes disponibles:");
        customers.forEach(c -> System.out.println(c.getId() + ": " + c.getName() + " (" + c.getMembershipLevel() + ")"));
        Customer selectedCustomer = null;
        while (selectedCustomer == null) {
            System.out.print("Ingrese el ID del cliente: ");
            String input = scanner.nextLine();
            try {
                int customerId = Integer.parseInt(input);
                selectedCustomer = customers.stream()
                                             .filter(c -> c.getId() == customerId)
                                             .findFirst()
                                             .orElse(null);
                if (selectedCustomer == null) {
                    System.out.println("Cliente no encontrado. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("ID inválido. Debe ser un número.");
            }
        }
        Order order = system.createOrder(selectedCustomer);
        // Agregar libros al pedido
        List<Book> availableBooks = system.getAllBooks();
        if (availableBooks.isEmpty()) {
            System.out.println("No hay libros disponibles. Primero registre libros.");
            return;
        }
        System.out.println("Libros disponibles:");
        availableBooks.forEach(b -> System.out.println(b.getId() + ": " + b.getTitle() + " - " + b.getGenre() + " ($" + b.getPrice() + ")"));
        boolean adding = true;
        while (adding) {
            System.out.print("Ingrese el ID del libro a añadir (0 para terminar): ");
            String input = scanner.nextLine();
            try {
                int bookId = Integer.parseInt(input);
                if (bookId == 0) {
                    if (order.getBooks().isEmpty()) {
                        System.out.println("No ha añadido ningún libro al pedido. Debe añadir al menos uno.");
                        continue;
                    }
                    adding = false;
                } else {
                    Optional<Book> bookOpt = system.findBookById(bookId);
                    if (bookOpt.isPresent()) {
                        order.addBook(bookOpt.get());
                        System.out.println("Libro añadido: " + bookOpt.get().getTitle());
                    } else {
                        System.out.println("Libro no encontrado.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número.");
            }
        }
        System.out.println("Pedido creado exitosamente: " + order);
    }

    /**
     * Lista todos los libros registrados en el sistema.
     */
    private static void listBooks(LibrarySystem system) {
        List<Book> books = system.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            System.out.println("Listado de libros:");
            books.forEach(System.out::println);
        }
    }

    /**
     * Solicita un género y utiliza programación funcional para filtrar
     * libros que pertenezcan a dicho género.
     */
    private static void searchBooksByGenre(LibrarySystem system, Scanner scanner) {
        System.out.print("Ingrese género a buscar: ");
        String genre = scanner.nextLine();
        List<Book> results = system.findBooksByGenre(genre.trim());
        if (results.isEmpty()) {
            System.out.println("No se encontraron libros del género especificado.");
        } else {
            System.out.println("Libros encontrados:");
            results.forEach(System.out::println);
        }
    }

    /**
     * Solicita un texto y filtra libros cuyo título contenga dicho
     * texto, ignorando mayúsculas/minúsculas.
     */
    private static void searchBooksByTitle(LibrarySystem system, Scanner scanner) {
        System.out.print("Ingrese texto de búsqueda en el título: ");
        String query = scanner.nextLine();
        List<Book> results = system.searchBooksByTitle(query.trim());
        if (results.isEmpty()) {
            System.out.println("No se encontraron libros que coincidan con la búsqueda.");
        } else {
            System.out.println("Libros encontrados:");
            results.forEach(System.out::println);
        }
    }

    /**
     * Lista todos los pedidos realizados.
     */
    private static void listOrders(LibrarySystem system) {
        List<Order> orders = system.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
        } else {
            System.out.println("Pedidos realizados:");
            orders.forEach(System.out::println);
        }
    }
}