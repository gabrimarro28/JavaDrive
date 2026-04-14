public class Coche extends Vehiculo {
    private String tipo; // "Pequeño", "Familiar", "Deportivo"
    private int numPlazas;

    public Coche(String matricula, String marca, String modelo, String tipo, int numPlazas) {
        super(matricula, marca, modelo);
        this.tipo = tipo;
        this.numPlazas = numPlazas;
    }

    @Override
    public String obtenerDetalles() {
        return "Coche " + tipo + ", Plazas: " + numPlazas;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNumPlazas() {
        return numPlazas;
    }

    public void setNumPlazas(int numPlazas) {
        this.numPlazas = numPlazas;
    }
}