public class TarifaPremium extends Tarifa {

    private static final double MATRICULA = 20.0;

    public TarifaPremium(String socio, double precioMes) {
        super(socio, precioMes);
    }

    @Override
    public double precioCuota(int meses) {
        double precio = meses * getPrecioMes();
        if (meses >= 12 {
            precio = precio * 0.9;
        }
        return precio;
    }

}
