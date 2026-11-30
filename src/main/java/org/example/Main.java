package org.example;

public class Main {
    public static void main(String[] args) {
        MetodoPago p1 = new PagoTarjeta("Juan Perez", 450, "1234" , "Pichincha");
        MetodoPago p2 = new PagoTarjeta("Ana Garcia", 6000, "5678", "Pacifico");
        MetodoPago p3 = new PagoEfectivo("Maria Lopez", 35.50,50);
        MetodoPago p4 = new PagoEfectivo("Carlos Ruiz", 80, 100);
        MetodoPago p5 = new PagoTransferencia("Pedro Sanchez", 8500, "123456", "Guayaquil");
        MetodoPago p6 = new PagoTransferencia("Laura Matinez", 120000, "789123", "Pichincha");

        System.out.println("=== PROCESANDO PAGOS ===");
        boolean r1 = mostrarPago(p1);
        boolean r2 = mostrarPago(p2);
        boolean r3 = mostrarPago(p3);
        boolean r4 = mostrarPago(p4);
        boolean r5 = mostrarPago(p5);
        boolean r6 = mostrarPago(p6);

        int aprobados = (r1 ? 1:0) + (r2 ? 1:0) + (r3? 1:0) + (r4? 1:0) + (r5? 1:0)+ (r6? 1:0);
        int rechazados = 6 - aprobados;

        double totalTarjeta = (r1? p1.getMonto() : 0) + (r2? p2.getMonto() : 0);
        double totalEfectivo = (r3? p3.getMonto(): 0 ) + (r4 ? p4.getMonto():0);
        double totalTransferencia = (r5? p5.getMonto() : 0) + (r6 ? p6.getMonto() : 0);

        double totalAprobado = totalEfectivo + totalTarjeta + totalTransferencia;

        double totalPagos = p1.getMonto() + p2.getMonto() + p3.getMonto() + p4.getMonto() + p5.getMonto() + p6.getMonto();

        double totalRechazado = totalPagos - totalAprobado;

        System.out.println("=== RESUMEN === ");
        System.out.println("Total de pagos: 6");
        System.out.println("Aprobados:"+aprobados );
        System.out.println("Rechazados. "+rechazados);
        System.out.println("Monto aprobado: "+ String.format("%.2f",totalAprobado));
        System.out.println("Monto rechazado: "+ String.format("%.2f",totalRechazado));
        System.out.println("Monto por tipo: ");

        System.out.println("Tarjeta: "+ String.format("%.2f",totalTarjeta));
        System.out.println("Efectivo: "+ String.format("%.2f",totalEfectivo));
        System.out.println("Transferencia: "+ String.format("%.2f",totalTransferencia));


    }

    public static boolean mostrarPago(MetodoPago pago){
        System.out.println("Tipo: "+pago.getTipoMetodo());
        pago.mostrarResument();

        boolean aprobado = pago.procesarPago();

        if(aprobado){
            System.out.println("Estado: APROBADO");
            System.out.println(pago.generarComprobante());
        }else {
            System.out.println("Estado: RECHAZADO");
        }
        System.out.println("-----------------");
        return aprobado;
    }


}
