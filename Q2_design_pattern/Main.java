
package Q2_design_pattern;

public class Main {
    public static void main(String[] args) {
        ServicoPagamento servico = new PagseguroAdapter();
        servico.pagar(100.0);

        // trocar fornecedor sem impactar o domínio:
        servico = new StripeAdapter();
        servico.pagar(250.0);
    }
}
