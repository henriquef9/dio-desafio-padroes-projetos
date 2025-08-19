package dio.henriquef9.mini_e_commerce.service;

import dio.henriquef9.mini_e_commerce.model.Pedido;
import dio.henriquef9.mini_e_commerce.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public Iterable<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Pedido buscar(Long id) {
        return pedidoRepository.findById(id).get();
    }

    public void salvar(Pedido pedido) {
        pedidoRepository.save(pedido);
    }

    public void atualizar(Long id, Pedido pedido) {
        Optional<Pedido> pedidoOptional = pedidoRepository.findById(id);
        if (pedidoOptional.isPresent()) {
            Pedido pedidoAtual = pedidoOptional.get();
            pedidoAtual.setCliente(pedido.getCliente());
            pedidoAtual.setFormaPagamento(pedido.getFormaPagamento());
            pedidoAtual.setFrete(pedido.getFrete());
            pedidoAtual.setDesconto(pedido.getDesconto());
            pedidoAtual.setProdutos(pedido.getProdutos());
            pedidoAtual.setValorTotal(pedido.getValorTotal());

        }
    }

    public void remover(Long id) {
        pedidoRepository.deleteById(id);
    }

}
