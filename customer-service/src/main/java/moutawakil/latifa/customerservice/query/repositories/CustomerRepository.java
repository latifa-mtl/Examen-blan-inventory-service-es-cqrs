package moutawakil.latifa.customerservice.query.repositories;

import moutawakil.latifa.customerservice.query.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
