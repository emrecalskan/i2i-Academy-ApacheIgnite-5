package com.i2i.ignite;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.apache.ignite.client.IgniteClient;
import org.apache.ignite.sql.ResultSet;
import org.apache.ignite.sql.SqlRow;

public class Main {

    private static final String IGNITE_ADDRESS = "127.0.0.1:10800";

    public static void main(String[] args) {

        System.out.println("Apache Ignite baglantisi kuruluyor...");

        try (IgniteClient client = IgniteClient.builder()
                .addresses(IGNITE_ADDRESS)
                .build()) {

            System.out.println("Ignite baglantisi basarili.");

            createSubscriberTable(client);
            clearSubscriberTable(client);
            insertInitialSubscribers(client);
            simulateUsageUpdates(client);
            printFinalSubscribers(client);

        } catch (Exception exception) {
            System.err.println("Uygulama calisirken hata olustu.");
            exception.printStackTrace();
        }
    }

    private static void createSubscriberTable(IgniteClient client) {

        String createTableSql = """
                CREATE TABLE IF NOT EXISTS Subscriber (
                    customer_id VARCHAR PRIMARY KEY,
                    data_usage DOUBLE,
                    sms_usage INT,
                    call_usage INT
                )
                """;

        executeSql(client, createTableSql);

        System.out.println("Subscriber tablosu hazir.");
    }

    private static void clearSubscriberTable(IgniteClient client) {

        String deleteSql = "DELETE FROM Subscriber";

        executeSql(client, deleteSql);

        System.out.println("Subscriber tablosundaki eski kayitlar temizlendi.");
    }

    private static void insertInitialSubscribers(IgniteClient client) {

    List<Subscriber> subscribers = List.of(
            new Subscriber("CUST-001", 0.0, 0, 0),
            new Subscriber("CUST-002", 0.0, 0, 0),
            new Subscriber("CUST-003", 0.0, 0, 0),
            new Subscriber("CUST-004", 0.0, 0, 0),
            new Subscriber("CUST-005", 0.0, 0, 0)
    );

    String insertSql = """
            INSERT INTO Subscriber (
                customer_id,
                data_usage,
                sms_usage,
                call_usage
            )
            VALUES (?, ?, ?, ?)
            """;

    for (Subscriber subscriber : subscribers) {
        executeSql(
                client,
                insertSql,
                subscriber.getCustomerId(),
                subscriber.getDataUsage(),
                subscriber.getSmsUsage(),
                subscriber.getCallUsage()
        );

        System.out.println("Eklendi: " + subscriber.getCustomerId());
    }

    System.out.println("Toplam 5 abone basariyla eklendi.");
}

private static void simulateUsageUpdates(IgniteClient client) {

    Random random = new Random();

    List<Subscriber> subscribers = readSubscribers(client);

    String updateSql = """
            UPDATE Subscriber
            SET
                data_usage = ?,
                sms_usage = ?,
                call_usage = ?
            WHERE customer_id = ?
            """;

    for (Subscriber subscriber : subscribers) {

        double additionalDataUsage =
                Math.round((50 + random.nextDouble() * 950) * 100.0) / 100.0;

        int additionalSmsUsage = 1 + random.nextInt(50);
        int additionalCallUsage = 1 + random.nextInt(120);

        subscriber.addUsage(
                additionalDataUsage,
                additionalSmsUsage,
                additionalCallUsage
        );

        executeSql(
                client,
                updateSql,
                subscriber.getDataUsage(),
                subscriber.getSmsUsage(),
                subscriber.getCallUsage(),
                subscriber.getCustomerId()
        );

        System.out.println(
                subscriber.getCustomerId()
                        + " guncellendi: "
                        + additionalDataUsage + " MB, "
                        + additionalSmsUsage + " SMS, "
                        + additionalCallUsage + " dakika"
        );
    }

    System.out.println("Kullanim simulasyonu tamamlandi.");
}

private static void printFinalSubscribers(IgniteClient client) {

    List<Subscriber> subscribers = readSubscribers(client);

    System.out.println();
    System.out.println("Abonelerin final durumu:");
    System.out.println("--------------------------------------------");

    for (Subscriber subscriber : subscribers) {
        System.out.println(subscriber);
    }

    System.out.println("--------------------------------------------");
}
private static List<Subscriber> readSubscribers(IgniteClient client) {

    List<Subscriber> subscribers = new ArrayList<>();

    String selectSql = """
            SELECT
                customer_id,
                data_usage,
                sms_usage,
                call_usage
            FROM Subscriber
            ORDER BY customer_id
            """;

    try (ResultSet<SqlRow> resultSet =
                   client.sql().execute(null, selectSql)) {

        while (resultSet.hasNext()) {
            SqlRow row = resultSet.next();

            Subscriber subscriber = new Subscriber(
                    row.stringValue(0),
                    row.doubleValue(1),
                    row.intValue(2),
                    row.intValue(3)
            );

            subscribers.add(subscriber);
        }
    }

    return subscribers;
}
    private static void executeSql(
            IgniteClient client,
            String sql,
            Object... arguments
    ) {
        try (ResultSet<SqlRow> ignored =
                     client.sql().execute(null, sql, arguments)) {
         
        }
    }
}