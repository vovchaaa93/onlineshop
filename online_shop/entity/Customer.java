package vovchaaa93.online_shop.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "customers")
public class Customer {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank (message = "Требуется ввестси Имя")
    @Size (min = 2, max = 25, message = "Имя должно содержать от 2 до 25 символов")
    @Column (name = "first_name", nullable = false)
    private String firstName;

    @NotBlank (message = "Требуется ввести фамилию")
    @Size (min = 2, max = 25, message = "Фамилия должна содержать от 2 до 25 символов")
    @Column (name = "last_name", nullable = false)
    private String lastName;

    @NotBlank (message = "Требуется ввести email")
    @Email (message = "Email должен быть валидным")
    @Column (name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank (message = "Требуется ввести контактный номер")
    @Pattern (regexp = "^\\+?[0-9\\-\\s()]{10,}$", message = "Номер должен быть валидным")
    @Column (name = "contact_number", nullable = false)
    private String contactNumber;

    public Customer() {
    }

    public Customer(String firstName, String lastName, String email, String contactNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.contactNumber = contactNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }


}
