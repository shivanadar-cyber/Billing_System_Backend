package com.example.Billing.Controller;

import com.example.Billing.Model.Customer;
import com.example.Billing.Repository.CustomerRepo;
import com.example.Billing.Service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff/customers")
@CrossOrigin("*")
public class CustomerController {

    CustomerRepo repo;
    CustomerService service;
    public CustomerController(CustomerService service){
        this.service=service;
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {

        return service.addCustomer(customer);
    }

    @GetMapping
    public List<Customer>getALlCustomer(){
        return service.getALlCustomer();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {

        return service.getCustomerById(id);
    }
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id,
                                   @RequestBody Customer customer) {

        return service.updateCustomer(id, customer);

    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {

        service.deleteCustomer(id);

        return "Customer Deleted Successfully";
    }

    @GetMapping("/mobile/{mobile}")
    public Customer getByMobileNumber(@PathVariable String mobile) {

        return service.getByMobileNumber(mobile);

    }

    @GetMapping("/search")
    public List<Customer> searchByName(@RequestParam String name) {

        return service.searchByName(name);

    }

}
