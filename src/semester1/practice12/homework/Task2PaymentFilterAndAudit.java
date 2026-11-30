package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;

abstract class Payment {
    private final String id;
    private final String shopName;
    private final double amount;

    protected Payment(String id, String shopName, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума платежу має бути більшою за 0");
        }

        this.id = Objects.requireNonNull(id);
        this.shopName = Objects.requireNonNull(shopName);
        this.amount = amount;
    }
    public String getId() {
        return id;
    }
    public String getShopName() {
        return shopName;
    }
    public double getAmount() {
        return amount;
    }
    public abstract double calculateFee();

    public double getNetAmount() {
        return amount - calculateFee();
    }
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Payment)) {
            return false;
        }
        Payment payment = (Payment) object;
        return id.equals(payment.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

class CardPayment extends Payment {
    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}

class TransferPayment extends Payment {
    public TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}

class PaymentProcessor {
    private final ArrayList<Payment> payments = new ArrayList<>();
    private final HashSet<String> blockedShops;
    private final double maxLimit;

    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment payment) {
        payments.add(Objects.requireNonNull(payment));
    }

    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public int cleanPayments() {
        int removed = 0;
        HashSet<String> seenIds = new HashSet<>();
        Iterator<Payment> iterator = payments.iterator();

        while (iterator.hasNext()) {
            Payment payment = iterator.next();

            if (!seenIds.add(payment.getId())) {
                System.out.printf(
                        Locale.US,
                        "  ❌ [ДУБЛІКАТ]      %s | %s (%.2f грн) — видалено!%n",
                        payment.getId(), payment.getShopName(), payment.getAmount()
                );
                iterator.remove();
                removed++;
            } else if (blockedShops.contains(payment.getShopName())) {
                System.out.printf(
                        Locale.US,
                        "  ❌ [ЧОРНИЙ СПИСОК] %s | %s (%.2f грн) — видалено!%n",
                        payment.getId(), payment.getShopName(), payment.getAmount()
                );
                iterator.remove();
                removed++;
            } else if (payment.getAmount() > maxLimit) {
                System.out.printf(
                        Locale.US,
                        "  ❌ [ПОНАД ЛІМІТ]   %s | %s (%.2f грн) — видалено!%n",
                        payment.getId(), payment.getShopName(), payment.getAmount()
                );
                iterator.remove();
                removed++;
            }
        }

        return removed;
    }

    public double getTotalGross() {
        double total = 0;
        for (Payment payment : payments) {
            total += payment.getAmount();
        }
        return total;
    }

    public double getTotalFees() {
        double total = 0;
        for (Payment payment : payments) {
            total += payment.calculateFee();
        }
        return total;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new HashSet<>();
        for (Payment payment : payments) {
            shops.add(payment.getShopName());
        }
        return shops;
    }
}

public class Task2PaymentFilterAndAudit {
    public static void main(String[] args) {
        String[] blockedShopNames = {"ScamShop", "FakeStore"};
        HashSet<String> blockedShops =
                new HashSet<>(Arrays.asList(blockedShopNames));

        PaymentProcessor processor = new PaymentProcessor(blockedShops, 20000.0);

        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new CardPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        System.out.println("================ 🛡️ БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР 🛡️ ================");
        System.out.printf(
                Locale.US,
                "Чорний список магазинів [%d]: %s%n",
                blockedShops.size(),
                Arrays.toString(blockedShopNames)
        );
        System.out.printf(
                Locale.US,
                "Ліміт одного платежу: %.2f грн | Вхідних платежів: %d%n",
                20000.0,
                processor.getPaymentsCopy().size()
        );

        System.out.println();
        System.out.println("--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        ArrayList<Payment> approvedPayments = processor.getPaymentsCopy();
        System.out.printf("%n--- Схвалені платежі (залишилось %d) ---%n", approvedPayments.size());

        LinkedHashSet<String> orderedShops = new LinkedHashSet<>();
        for (Payment payment : approvedPayments) {
            orderedShops.add(payment.getShopName());
            System.out.printf(
                    Locale.US,
                    "  ✅ %s | %-7s | Сума: %8.2f | Комісія: %6.2f | Нетто: %7.2f грн%n",
                    payment.getId(),
                    payment.getShopName(),
                    payment.getAmount(),
                    payment.calculateFee(),
                    payment.getNetAmount()
            );
        }

        double totalGross = processor.getTotalGross();
        double totalFees = processor.getTotalFees();

        System.out.println();
        System.out.println("--- Фінансовий підсумок ---");
        System.out.printf(
                Locale.US,
                "Видалено платежів: %d | Схвалено: %d%n",
                removed,
                approvedPayments.size()
        );
        System.out.printf(Locale.US, "Загальна сума (брутто): %.2f грн%n", totalGross);
        System.out.printf(Locale.US, "Загальна комісія:       %.2f грн%n", totalFees);
        System.out.printf(Locale.US, "Чиста сума (нетто):     %.2f грн%n", totalGross - totalFees);
        System.out.printf(
                "Унікальні магазини [%d]: %s%n",
                processor.getApprovedShops().size(),
                orderedShops
        );
        System.out.println("====================================================================");
    }
}