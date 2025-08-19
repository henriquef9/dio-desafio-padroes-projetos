package dio.henriquef9.mini_e_commerce.controller;

import dio.henriquef9.mini_e_commerce.model.Pedido;
import dio.henriquef9.mini_e_commerce.model.dto.DTOCliente;
import dio.henriquef9.mini_e_commerce.model.dto.DTOPedidoResponse;
import dio.henriquef9.mini_e_commerce.repository.PedidoRepository;
import dio.henriquef9.mini_e_commerce.service.CheckoutService;
import dio.henriquef9.mini_e_commerce.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("checkout")
public class CheckoutController {

    @Autowired
    private CheckoutService checkoutService;

    @PostMapping
    public ResponseEntity<DTOPedidoResponse> checkout(@RequestBody Pedido pedido) {
        var pago = checkoutService.checkout(pedido);
        String message = pago == true ? "Pedido pago com sucesso" : "Pagamento falhou";
        DTOCliente dtoCliente = new DTOCliente(pedido.getCliente().getNome(), pedido.getCliente().getCpf());
        DTOPedidoResponse dtoPedidoResponse = new DTOPedidoResponse(
                pedido.getId(),
                dtoCliente,
                pedido.getProdutos(),
                pedido.getFormaPagamento(),
                pedido.getFrete(),
                pedido.getValorTotal(),
                pedido.getDesconto(),
                message
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(dtoPedidoResponse);
    }

}
