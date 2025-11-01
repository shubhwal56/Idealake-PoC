package com.shubh.models.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Lambda_Predicate {

    public static void main(String[] args) {

        /* Predicate
        *  functional interface that takes one argument of Type T and returns a boolean(true/false)
        * */
        Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println(isEmpty.test(""));
        System.out.println(isEmpty.test("Java"));

        /* Filtering Collections */
        List<Transaction> transactions = Arrays.asList(
                new Transaction("TXN001", "123456789012", 50000, "IN"),
                new Transaction("TXN002", "123456789013", 200000, "IN"),
                new Transaction("TXN003", "123456789014", 750000, "US"),
                new Transaction("TXN004", "123456789015", 120000, "IN"),
                new Transaction("TXN005", "123456789016", 300000, "UK")
        );

        // transaction >10000
        Predicate<Transaction> highValue = t -> t.getAmount() > 100000;

        // outside India
        Predicate<Transaction> foreignTxn = t -> !t.getCountry().equalsIgnoreCase("IN");

        // combined high-value and foreign
        Predicate<Transaction> suspiciousTxn = highValue.and(foreignTxn);

        // filter high value transaction
        List<Transaction> highValueTxns = transactions.stream()
                .filter(highValue)
                .collect(Collectors.toList());

        System.out.println("High-value transaction: ");
        highValueTxns.forEach(System.out::println);

        List<Transaction> suspicioustxn = transactions.stream()
                .filter(suspiciousTxn)
                .collect(Collectors.toList());
        System.out.println("Suspicious Transaction: ");
        suspicioustxn.forEach(System.out::println);
    }

    static class Transaction  {

       private String id;
       private String accountNumber;
       private double amount;
       private String country;

       public Transaction(String id, String accountNumber, double amount, String country){
           this.id = id;
           this.accountNumber = accountNumber;
           this.amount = amount;
           this.country = country;
       }

        public String getId() {
            return id;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public double getAmount() {
            return amount;
        }

        public String getCountry() {
            return country;
        }

        @Override
        public String toString() {
            return "Transaction{" +
                    "id='" + id + '\'' +
                    ", accountNumber='" + accountNumber + '\'' +
                    ", amount=" + amount +
                    ", country='" + country + '\'' +
                    '}';
        }
    }
}
