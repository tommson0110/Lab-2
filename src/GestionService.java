import java.util.*;
import java.util.stream.Collectors;
import java.util.Arrays;

public class GestionService {

    private List<Trabajador> trabajadores;
    private List<Proyecto> proyectos;

    public GestionService() {
        trabajadores = new ArrayList<>();
        proyectos = new ArrayList<>();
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

    public void agregarProyecto(Proyecto p) {

        boolean existe = proyectos.stream()
                .anyMatch(pr -> pr.getNombre().equals(p.getNombre()));

        if (!existe) {
            proyectos.add(p);
        }
        else{System.out.println("PROYECTO DUPLICADO");
        }
    }

    public void mostrarAsignaciones() {

        proyectos.forEach(p -> {
            System.out.println("\nProyecto: " + p.getNombre());
            p.mostrarTrabajadores();
        });
    }

    public void mejoresTrabajadores(double minimo) {

        List<Trabajador> mejores = trabajadores.stream()
                .filter(t -> t.getDesempeno() >= minimo)
                .collect(Collectors.toList());

        if (mejores.isEmpty()) {
            System.out.println("No hay resultados.");
        } else {
            mejores.forEach(System.out::println);
        }
    }

    public void ordenarDesempeno() {

        List<Trabajador> ordenados = trabajadores.stream()
                .sorted((a, b) -> Double.compare(b.getDesempeno(), a.getDesempeno()))
                .collect(Collectors.toList());

        ordenados.forEach(System.out::println);
    }
    public List<Trabajador> getTrabajadores() {
        return trabajadores;
    }
}