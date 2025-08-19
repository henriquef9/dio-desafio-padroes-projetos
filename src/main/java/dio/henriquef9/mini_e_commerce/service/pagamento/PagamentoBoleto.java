package dio.henriquef9.mini_e_commerce.service.pagamento;

import dio.henriquef9.mini_e_commerce.service.Pagamento;

public class PagamentoBoleto implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado com sucesso via Boleto no valor: " + valor);
    }
}
