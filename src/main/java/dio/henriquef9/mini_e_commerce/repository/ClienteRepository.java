package dio.henriquef9.mini_e_commerce.repository;

import dio.henriquef9.mini_e_commerce.model.Cliente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends CrudRepository<Cliente, Long> {
}
