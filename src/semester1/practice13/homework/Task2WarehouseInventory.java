package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();

        Product laptop = new Product("SKU-1", "Ноутбук Lenovo", 28000.0);
        Product mouse = new Product("SKU-2", "Мишка Logitech", 1200.0);
        Product keyboard = new Product("SKU-3", "Клавіатура Keychron", 3500.0);
        Product cable = new Product("SKU-4", "Кабель USB-C", 250.0);

        warehouse.addProduct(laptop, 3);
        warehouse.addProduct(mouse, 5);
        warehouse.addProduct(keyboard, 2);
        warehouse.addProduct(cable, 4);

        HashMap<String, Product> products = new HashMap<>();
        products.put(laptop.getSku(), laptop);
        products.put(mouse.getSku(), mouse);
        products.put(keyboard.getSku(), keyboard);
        products.put(cable.getSku(), cable);

        System.out.println("================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.printf(Locale.US, "Початкова вартість складу (%d позиції): %.2f грн%n",
                warehouse.getStockCopy().size(), warehouse.getTotalInventoryValue());

        System.out.println("\n--- Операції руху товарів ---");

        warehouse.restock("SKU-2", 3);
        System.out.printf("  ➕ Поповнення SKU-2 (+3 шт.) -> залишок: %d%n",
                warehouse.getStockCopy().getOrDefault("SKU-2", 0));

        warehouse.sell("SKU-1", 1);
        System.out.printf("  ✅ Продаж SKU-1 (-1 шт.)     -> залишок: %d%n",
                warehouse.getStockCopy().getOrDefault("SKU-1", 0));

        warehouse.sell("SKU-3", 2);
        System.out.printf("  ✅ Продаж SKU-3 (-2 шт.)     -> залишок: %d%n",
                warehouse.getStockCopy().getOrDefault("SKU-3", 0));

        if (!warehouse.sell("SKU-4", 10)) {
            System.out.printf("  ⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише %d шт.!%n",
                    warehouse.getStockCopy().getOrDefault("SKU-4", 0));
        }

        warehouse.sell("SKU-4", 4);
        System.out.printf("  ✅ Продаж SKU-4 (-4 шт.)     -> залишок: %d%n",
                warehouse.getStockCopy().getOrDefault("SKU-4", 0));

        List<String> outOfStockSkus = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            if (entry.getValue() == 0) {
                outOfStockSkus.add(entry.getKey());
            }
        }
        Collections.sort(outOfStockSkus);

        System.out.println("\n--- Очищення нульових залишків через Iterator ---");
        int removed = warehouse.removeOutOfStock();
        System.out.printf("  🗑️ Видалено позицій із залишком 0: %d (%s)%n",
                removed, String.join(", ", outOfStockSkus));

        HashMap<String, Integer> remaining = warehouse.getStockCopy();
        System.out.printf("  • Активних позицій залишилось: %d%n", remaining.size());

        for (Map.Entry<String, Integer> entry : new TreeMap<>(remaining).entrySet()) {
            Product product = products.get(entry.getKey());
            printInventoryLine(product, entry.getValue());
        }

        System.out.printf(Locale.US, "  💰 Підсумкова вартість складу: %.2f грн%n",
                warehouse.getTotalInventoryValue());
        System.out.println("==============================================================");
    }

    private static void printInventoryLine(Product product, int quantity) {
        System.out.printf(Locale.US, "  • %s (%s): %d шт. x %.2f = %.2f грн%n",
                product.getSku(), product.getName(), quantity,
                product.getPrice(), product.getPrice() * quantity);
    }
}

class Product {
    private final String sku;
    private final String name;
    private final double price;

    public Product(String sku, String name, double price) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("Артикул не може бути порожнім");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Ціна має бути більшою за нуль");
        }

        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (" + sku + ", " + price + " грн)";
    }
}

class Warehouse {
    private final HashMap<String, Product> catalog = new HashMap<>();
    private final HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product product, int initialQty) {
        if (product == null || initialQty < 0 || catalog.containsKey(product.getSku())) {
            return false;
        }
        catalog.put(product.getSku(), product);
        stock.put(product.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) {
            return false;
        }
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        int currentStock = stock.getOrDefault(sku, 0);
        if (qty <= 0 || currentStock < qty) {
            return false;
        }
        stock.put(sku, currentStock - qty);
        return true;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> iterator = stock.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            Product product = catalog.get(entry.getKey());
            if (product != null) {
                total += product.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}