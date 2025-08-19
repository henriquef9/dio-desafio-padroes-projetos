package dio.henriquef9.mini_e_commerce.model;

import dio.henriquef9.mini_e_commerce.service.Pagamento;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoBoleto;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoCartao;
import dio.henriquef9.mini_e_commerce.service.pagamento.PagamentoPix;

public enum FormaPagamento {
    PIX {
        @Override
        public Pagamento getInstancia(){
            return new PagamentoPix();
        }
    },
    CARTAO {
        @Override
        public Pagamento getInstancia(){
            return new PagamentoCartao();
        }
    },
    BOLETO {
        @Override
        public Pagamento getInstancia(){
            return new PagamentoBoleto();
        }
    };

    public abstract Pagamento getInstancia();
}
