
public class Main {
    public static void main(String[] args) {

        LegacyBillingSystem legacy = new LegacyBillingSystem();
        FacturaService facturaService = new BillingAdapter(legacy);
        Pedido pedido = new Pedido("Diego", 99999);

        pedido.validarPedido();
        pedido.finalizarPedido(facturaService);
    }
}