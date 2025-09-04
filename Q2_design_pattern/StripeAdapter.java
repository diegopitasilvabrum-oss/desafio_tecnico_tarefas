
package Q2_design_pattern;

public class StripeAdapter implements ServicoPagamento {
    private final StripeSDK sdk = new StripeSDK();
    @Override
    public void pagar(double valor) {
        sdk.charge(valor);
    }
}
