package dio.henriquef9.mini_e_commerce.service.pagamento;

import dio.henriquef9.mini_e_commerce.service.Pagamento;

public class PagamentoPix implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado com sucesso via Pix no valor: " + valor);
    }
}
