package com.codebreakers.elixir.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AlchemyShop {
    private List<Customer> todaysCustomers;
    private Cauldron cauldron;
    private CustomerGenerator customerGenerator;

    public AlchemyShop(Random random) {
        todaysCustomers = new ArrayList<>();
        cauldron = new Cauldron();
        customerGenerator = new CustomerGenerator(random);
    }

    public void openForDay(int day) {
        todaysCustomers.clear();
        todaysCustomers.addAll(customerGenerator.generateCustomers(day));
    }

    public boolean canServe(Customer customer, Player player) {
        return player.getInventory().hasPotion(customer.getRequestedPotion());
    }

    public boolean sellCustomer(Customer customer, Player player) {
        if (!todaysCustomers.contains(customer)) {
            return false;
        }
        if (!canServe(customer, player)) {
            return false;
        }
        player.getInventory().removePotion(customer.getRequestedPotion());
        player.earnGold(customer.getPayment());
        todaysCustomers.remove(customer);
        return true;
    }

    public void closeForDay() {
        todaysCustomers.clear();
    }

    public void restoreCustomers(List<Customer> customers) {
        todaysCustomers.clear();
        todaysCustomers.addAll(customers);
    }

    public List<Customer> getTodaysCustomers() {
        return todaysCustomers;
    }

    public Cauldron getCauldron() {
        return cauldron;
    }
}
