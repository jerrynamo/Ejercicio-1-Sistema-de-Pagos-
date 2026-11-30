package org.example;

public abstract class MetodoPago {
    private String titular;
    private double monto;

    public MetodoPago(String titular, double monto) {
        this.titular = titular;
        setMonto(monto);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        if(monto >0){
            this.monto = monto;
        }else {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }
    }

    public void mostrarResument(){
        System.out.println("Titular: " + titular);
        System.out.println("Monto: "+ String.format("%.2f",monto));
    }

    public abstract boolean procesarPago();

    public abstract String generarComprobante();

    public abstract String getTipoMetodo();

}
