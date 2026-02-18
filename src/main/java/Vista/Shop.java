/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vista;

/**
 *
 * @author Joao Henrique
 */

import java.util.ArrayList;
import model.Product;
import model.Sale;
import model.Amount;
import model.Employee;
import model.Client;
import java.util.Scanner;

public class Shop {
private Amount cash = new Amount(100.00);
    private ArrayList<Product> inventory;
    private int numberProducts;
    private ArrayList<Sale> sales;

    final static double TAX_RATE = 1.04;

    public Shop() {
        inventory = new ArrayList<>();
        sales = new ArrayList<>();
    }

    public static void main(String[] args) {
        initSession();

        Shop shop = new Shop();
        shop.loadInventory();

        Scanner scanner = new Scanner(System.in);
        int opcion;
        boolean exit = false;

        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Ver total del dinero");
            System.out.println("9) Eliminar producto del inventario");
            System.out.println("10) Salir programa");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;

                case 8:
                    shop.showTotalAmount();
                    break;
                case 9:
                    shop.removeProduct();
                    break;

                case 10:
                    exit = true;
                    break;
            }
        } while (!exit);
    }

    public static void initSession() {
        Scanner scanner = new Scanner(System.in);
        boolean logable = false;
        while (!logable) {
            System.out.print("User ID: ");
            int employeeld = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            System.out.print("Nombre: ");
            String name = scanner.nextLine();

            Employee user = new Employee(name);

            logable = user.login(employeeld, password);
            if (logable) {
                System.out.println("Se ha iniciado la sesion correctamente.");
            } else {
                System.err.println("Error. Se ha iniciado la sesion incorrectamente.");
            }
        }
    }

    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        addProduct(new Product("Manzana", 10.00, true, 10));
        addProduct(new Product("Pera", 20.00, true, 20));
        addProduct(new Product("Hamburguesa", 30.00, true, 30));
        addProduct(new Product("Fresa", 5.00, true, 20));
    }

    /**
     * show current total cash
     */
    private void showCash() {
        System.out.println("Dinero actual: " + cash);
    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        boolean comprove = true;

        for (Product product : inventory) {
            if (product != null && product.getName().equalsIgnoreCase(name)) {
                comprove = false;
            }
        }
        if (comprove) {
            addProduct(new Product(name, wholesalerPrice, true, stock));
        } else {
            System.out.println("El product ya existe");
        }
    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            stock += product.getStock();
            product.setStock(stock);
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);

        if (product != null) {
            product.expire();
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getPublicPrice());

        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.toString());
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name

        ArrayList<Product> products = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente");
        String clientName = sc.nextLine();
        Client client = new Client(clientName);

        // sale product until input name is not 0
        Amount totalAmount = new Amount(0.0);
        String productName = "";
        while (!productName.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            productName = sc.nextLine();

            if (productName.equals("0")) {
                break;
            }
            Product product = findProduct(productName);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                totalAmount.setValue(totalAmount.getValue() + product.getPublicPrice());
                product.setStock(product.getStock() - 1);

                products.add(product);

                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto a\u00f1adido con éxito");
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }

        // show cost total
        totalAmount.setValue(totalAmount.getValue() * TAX_RATE);
        cash.setValue(cash.getValue() + totalAmount.getValue());

        boolean payable = client.pay(totalAmount);

        if (payable) {
            sales.add(new Sale(client, products, cash));
            System.out.println("Venta realizada con exito, total: " + cash.toString());
        } else {
            sales.add(new Sale(client, products, cash));
            System.out.println("Cliente debe: " + (client.getBALANCE() - totalAmount.getValue()));
        }
    }

    /**
     * show all sales
     */
    private void showSales() {
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                System.out.println("===========================");
                System.out.println(sale.getClient().getName());
                System.out.println("===========================");

                ArrayList<Product> products = sale.getProducts();
                for (Product product : products) {
                    System.out.println(product.getName());
                }
                System.out.println("===========================");
            }
        }
    }

    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {
        inventory.add(product);
    }

    public void showTotalAmount() {
        Amount totalAmount = new Amount(0.0);
        System.out.println("Total del dinero:");
        for (Sale sale : sales) {
            if (sale != null) {
                totalAmount.setValue(totalAmount.getValue() + sale.getAmount().getValue());
            }
        }
        System.out.println(totalAmount.toString());
    }

    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (Product product : inventory) {
            if (product != null && product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public void removeProduct() {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        boolean comprove = false;

        Product removeProduct = null;

        for (Product product : inventory) {
            if (product != null && product.getName().equalsIgnoreCase(name)) {
                comprove = true;
                removeProduct = product;
                break;
            }
        }
        if (comprove) {
            inventory.remove(removeProduct);
        } else {
            System.err.println("Error. El product no existe");
        }
    }
}