package dio.henriquef9.mini_e_commerce.model.dto;

import dio.henriquef9.mini_e_commerce.model.FormaPagamento;
import dio.henriquef9.mini_e_commerce.model.Frete;
import dio.henriquef9.mini_e_commerce.model.Produto;

import java.util.List;

public record DTOPedidoResponse(
        Long id,
        DTOCliente cliente,
        List<Produto> produtos,
        FormaPagamento formaPagamento,
        Frete frete,
        Double valorTotal,
        Double desconto,
        String message
) {
}
