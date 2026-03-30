public class Terrestre extends Envio {

    public Terrestre(String cliente, String codigo, double peso, double distancia) {
        super(cliente, codigo, peso, distancia);
    }

    @Override
    public double calcularTarifa() {
        return (distancia * 1500) + (peso * 2000);
    }
}