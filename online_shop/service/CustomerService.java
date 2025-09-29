package vovchaaa93.online_shop.service;

import org.springframework.stereotype.Service;
import vovchaaa93.online_shop.entity.Customer;
import vovchaaa93.online_shop.exception.CustomerEmailExistException;
import vovchaaa93.online_shop.exception.CustomerNotFoundException;
import vovchaaa93.online_shop.exception.CustomerListNotFoundException;
import vovchaaa93.online_shop.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> findAllCustomers() {
        List<Customer> customers = customerRepository.findAll();
        if (customers.isEmpty()) {
            throw new CustomerListNotFoundException("Список покупателей пуст");
        }
        return customers;
    }

    public Customer findCustomersById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Не найден покупатель с id: " + id));
    }

    public Customer createNewCustomer(Customer customer) {
        if (customerRepository.findByEmail(customer.getEmail())) {
            throw new CustomerEmailExistException("Покупатель с email: " + customer.getEmail() + "уже существует");
        }
        Customer newCostumer = new Customer(
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getContactNumber()
        );
        return customerRepository.save(newCostumer);
    }

    public Customer updateCustomer (Long id, Customer customer) {
        Customer updatedCustomer = findCustomersById(id);
        updatedCustomer.setFirstName(customer.getFirstName());
        updatedCustomer.setLastName(customer.getLastName());
        updatedCustomer.setEmail(customer.getEmail());
        updatedCustomer.setContactNumber(customer.getContactNumber());
        return customerRepository.save(updatedCustomer);
    }

    public void deleteCustomer (Long id) {
        Customer customer = findCustomersById(id);
        customerRepository.delete(customer);
    }
}
