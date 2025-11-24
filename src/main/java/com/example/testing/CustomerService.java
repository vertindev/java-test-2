package com.example.testing;

import java.util.regex.Pattern;

public class CustomerService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[\\w-.]+@[a-zA-Z]+\\.[a-zA-Z]{2,}$");

    public boolean registerCustomer(Customer customer) {
        if (customer.getAge() < 18 || customer.getAge() > 99) {
            return false;
        }
        if (!EMAIL_PATTERN.matcher(customer.getEmail()).matches()) {
            return false;
        }
        return true;
    }

    public boolean updateCustomer(Customer customer, String newName, String newEmail, int newAge) {
        if (!customer.isActive()) {
            return false;
        }
        customer.setName(newName);
        customer.setEmail(newEmail);
        customer.setAge(newAge);
        return true;
    }

    public boolean deleteCustomer(Customer customer) {
        if (!customer.isActive()) {
            return false;
        }
        return true;
    }
}

