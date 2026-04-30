public class Trabajador {

    private int id;
    private String nombre;
    private String cargo;
    private double desempeno;

    public Trabajador(int id, String nombre, String cargo, double desempeno) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
        this.desempeno = desempeno;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCargo() { return cargo; }
    public double getDesempeno() { return desempeno; }

    @Override
    public String toString() {
        return nombre + " - " + cargo + " | desempeño: " + desempeno;
    }
}

