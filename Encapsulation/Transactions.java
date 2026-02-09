package Encapsulation;

import java.time.LocalTime;
import java.util.*;

class Transaction {
    double amount;
    String location;
    String ip;
    String deviceType;
    LocalTime time;

    public Transaction(double amount, String location, String ip, String deviceType, LocalTime time) {
        this.amount = amount;
        this.location = location;
        this.ip = ip;
        this.deviceType = deviceType;
        this.time = time;
    }
}

public class Transactions {
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        Random rand = new Random();

        // Simulate 10,000 transactions
        for (int i = 0; i < 10000; i++) {
            double amount = rand.nextInt(100000);
            String location = "Loc" + rand.nextInt(10);
            String ip = "192.168.0." + rand.nextInt(50);
            String device = rand.nextBoolean() ? "Mobile" : "Desktop";
            LocalTime time = LocalTime.of(rand.nextInt(24), rand.nextInt(60));
            transactions.add(new Transaction(amount, location, ip, device, time));
        }

        Map<String, List<LocalTime>> ipUsage = new HashMap<>();
        String lastLocation = "";
        String lastDevice = "";
        int fraudScore = 0;

        outerLoop:
        for (Transaction tx : transactions) {
            boolean alertTriggered = false;
            if (tx.amount > 50000 && !tx.location.equals(lastLocation)) {
                triggerAlert("FRAUD", tx);
                fraudScore += 5;
                alertTriggered = true;
            }
            ipUsage.putIfAbsent(tx.ip, new ArrayList<>());
            ipUsage.get(tx.ip).add(tx.time);

            int recentCount = 0;
            for (LocalTime t : ipUsage.get(tx.ip)) {
                if (Math.abs(t.toSecondOfDay() - tx.time.toSecondOfDay()) <= 600) {
                    recentCount++;
                }
            }
            if (recentCount > 5) {
                triggerAlert("SUSPICIOUS", tx);
                fraudScore += 3;
                alertTriggered = true;
            }

            if (!lastDevice.isEmpty() && !tx.deviceType.equals(lastDevice)) {
                triggerAlert("MEDIUM", tx);
                fraudScore += 2;
                alertTriggered = true;
            }
            if (tx.time.isAfter(LocalTime.of(1, 0)) && tx.time.isBefore(LocalTime.of(4, 0)) && tx.amount > 50000) {
                triggerAlert("HIGH", tx);
                fraudScore += 4;
                alertTriggered = true;
            }
            if (alertTriggered) {
                String level = fraudScore > 20 ? "CRITICAL" :
                               fraudScore > 10 ? "HIGH" :
                               fraudScore > 5 ? "MEDIUM" : "LOW";

                switch (level) {
                    case "CRITICAL":
                        System.out.println(" CRITICAL ALERT: Immediate action required.");
                        break outerLoop;
                    case "HIGH":
                        System.out.println("High alert triggered.");
                        break;
                    case "MEDIUM":
                        System.out.println("Medium alert logged.");
                        continue;
                    case "LOW":
                        System.out.println("Low alert noted.");
                        break;
                }
            }

            lastLocation = tx.location;
            lastDevice = tx.deviceType;
        }

        System.out.println("\nFinal Fraud Score: " + fraudScore);
    }

    static void triggerAlert(String type, Transaction tx) {
        System.out.printf("ALERT [%s] Amount: ₹%.2f, Location: %s, IP: %s, Device: %s, Time: %s%n",
                type, tx.amount, tx.location, tx.ip, tx.deviceType, tx.time);
    }
}

