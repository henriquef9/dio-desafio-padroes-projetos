package dio.henriquef9.mini_e_commerce.service.pagamento;

import dio.henriquef9.mini_e_commerce.service.Pagamento;

public class PagamentoCartao implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento efetuado com sucesso via cartao no valor: " + valor);
    }

}
