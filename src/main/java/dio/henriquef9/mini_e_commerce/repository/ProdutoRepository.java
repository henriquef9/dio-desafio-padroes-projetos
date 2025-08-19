package dio.henriquef9.mini_e_commerce.repository;

import dio.henriquef9.mini_e_commerce.model.Produto;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends CrudRepository<Produto, Long> {
}
