package dio.henriquef9.mini_e_commerce.repository;

import dio.henriquef9.mini_e_commerce.model.Pedido;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends CrudRepository<Pedido, Long> {



}
