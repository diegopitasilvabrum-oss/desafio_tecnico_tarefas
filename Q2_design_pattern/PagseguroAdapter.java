
package Q2_design_pattern;

public class PayPalAdapter implements ServicoPagamento {
    private final PayPalAPI api = new PayPalAPI();
    @Override
    public void pagar(double valor) {
        api.makePayment(valor);
    }
}
