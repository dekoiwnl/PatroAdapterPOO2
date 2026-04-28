class Pedido {

    private String cliente;
    private double monto;
    private boolean validado;

    public Pedido(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
        this.validado = false;
    }

    public void validarPedido() {
        System.out.println("Validando pedido...");
        validado = true;
        System.out.println("Pedido validado correctamente.");
    }

    public void finalizarPedido(FacturaService facturaService) {
        if (validado) {
            System.out.println("Finalizando pedido...");
            facturaService.emitirFactura(cliente, monto);
        } else {
            System.out.println("Error: pedido no validado.");
        }
    }
}