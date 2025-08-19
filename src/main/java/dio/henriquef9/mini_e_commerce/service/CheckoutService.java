package dio.henriquef9.mini_e_commerce.service;

import dio.henriquef9.mini_e_commerce.model.Pedido;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoBoleto;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoCartao;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoPix;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    @Autowired
    private PedidoService pedidoService;

    public boolean checkout(Pedido pedido) {

        Pagamento pagamento = pedido.getFormaPagamento().getInstancia();

        if(pagamento == null) {
            return false;
        }

        //Efetuar pagamento
        pagamento.pagar(pedido.getValorTotal());

        pedidoService.salvar(pedido);

        return true;

    }

}
