package org.example;

public class PagoEfectivo extends MetodoPago{
    private double montoRecibido;

    public PagoEfectivo(String titular, double monto, double montoRecibido) {
        super(titular, monto);
        setMontoRecibido(montoRecibido);
    }

    public double getMontoRecibido() {
        return montoRecibido;
    }

    public void setMontoRecibido(double montoRecibido) {
        if(montoRecibido >= getMonto()){
            this.montoRecibido = montoRecibido;
        }else{
            throw new IllegalArgumentException("El dinero recibido es incificiente");
        }
    }

    public double calcularCambio(){
        return getMontoRecibido() - getMonto();
    }

    @Override
    public boolean procesarPago() {
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Recibido: "+ getMontoRecibido() + " - Cambio: $"+calcularCambio();
    }

    @Override
    public String getTipoMetodo() {
        return "Efectivo";
    }
}
