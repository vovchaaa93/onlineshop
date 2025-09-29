package vovchaaa93.online_shop.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vovchaaa93.online_shop.dto.CustomerDTO;
import vovchaaa93.online_shop.entity.Customer;
import vovchaaa93.online_shop.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping ("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final ObjectMapper objectMapper;

    public CustomerController(CustomerService customerService, ObjectMapper objectMapper) {
        this.customerService = customerService;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllCustomers () {
        List<Customer> customers = customerService.findAllCustomers();
        List<CustomerDTO> customerDTOS = customers.stream()
                .map(customer -> objectMapper.convertValue(customer, CustomerDTO.class))
                .toList();
        return ResponseEntity.ok(customerDTOS);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById (@PathVariable Long id) {
        Customer customer = customerService.findCustomersById(id);
        CustomerDTO customerDTO = objectMapper.convertValue(customer, CustomerDTO.class);
        return ResponseEntity.ok(customerDTO);
    }

    @PostMapping
    public ResponseEntity<CustomerDTO> createCustomer (@RequestBody Customer customer) {
        Customer newCustomer = customerService.createNewCustomer(customer);
        CustomerDTO customerDTO = objectMapper.convertValue(newCustomer, CustomerDTO.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerDTO);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<CustomerDTO> updatedCustomer (@PathVariable Long id, @RequestBody Customer customer) {
        Customer updatedCustomer = customerService.updateCustomer(id, customer);
        CustomerDTO customerDTO = objectMapper.convertValue(updatedCustomer, CustomerDTO.class);
        return ResponseEntity.ok(customerDTO);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteCustomer (@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
