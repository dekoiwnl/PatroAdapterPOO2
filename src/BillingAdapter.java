
class BillingAdapter implements FacturaService {

    private LegacyBillingSystem legacySystem;
    public BillingAdapter(LegacyBillingSystem legacySystem) {
        this.legacySystem = legacySystem;
    }

    @Override
    public void emitirFactura(String cliente, double monto) {
        System.out.println("Adaptando datos para facturación...");

        String total = String.valueOf(monto);
        legacySystem.createBill(cliente, total);

        System.out.println("Factura generada exitosamente.");
    }
}