import java.util.ArrayList;
import java.util.List;

public class Proyecto {

    private String nombre;
    private double presupuesto;

    private List<Trabajador> trabajadores;

    public Proyecto(String nombre, double presupuesto) {
        this.nombre = nombre;
        this.presupuesto = presupuesto;
        this.trabajadores = new ArrayList<>();
    }

    public void agregarTrabajador(Trabajador t) {

        boolean existe = trabajadores.stream()
                .anyMatch(tr -> tr.getId() == t.getId());

        if (!existe) {
            trabajadores.add(t);
        }
        else{System.out.println("TRABAJADOR DUPLICADO");
        }
    }

    public void mostrarTrabajadores() {
        trabajadores.forEach(System.out::println);
    }

    public String getNombre() { return nombre; }

    public List<Trabajador> getTrabajadores() {
        return trabajadores;
    }
}