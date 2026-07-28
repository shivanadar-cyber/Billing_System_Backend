package com.example.Billing.Service;

import com.example.Billing.Model.Customer;
import com.example.Billing.Repository.CustomerRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService{

    CustomerRepo repo;

    public CustomerServiceImpl(CustomerRepo repo){
        this.repo=repo;
    }

    @Override
    public Customer addCustomer(Customer customer) {

        if (repo.existsByMobileNumber(customer.getMobileNumber())) {
            throw new RuntimeException("Customer already exists");
        }

        return repo.save(customer);
    }

    @Override
    public List<Customer> getALlCustomer() {
        return repo.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = getCustomerById(id);

        existing.setCustomerName(customer.getCustomerName());
        existing.setMobileNumber(customer.getMobileNumber());
        existing.setEmail(customer.getEmail());
        existing.setAddress(customer.getAddress());

        return repo.save(existing);
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer = getCustomerById(id);

        repo.delete(customer);
    }

    @Override
    public Customer getByMobileNumber(String mobile) {
        return repo.findByMobileNumber(mobile)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public List<Customer> searchByName(String name) {
         return repo.findByCustomerNameContainingIgnoreCase(name);
    }
}
