package com.example.Billing.Service;

import com.example.Billing.Model.Customer;
import java.util.List;

public interface CustomerService {

    Customer addCustomer(Customer custommer);

    List<Customer> getALlCustomer();

    Customer getCustomerById(Long id);

    Customer updateCustomer(Long id,Customer customer);

    void deleteCustomer(Long id);

    Customer getByMobileNumber(String mobile);

    List<Customer> searchByName(String name);
}
