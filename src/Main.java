public class Main {

    public static void main(String[] args) {


        String[] cargos = {"Ingeniero", "Arquitecta", "Obrero"};

        GestionService sistema = new GestionService();

        Trabajador t1 = new Trabajador(1, "Carlos", cargos[0], 95);
        Trabajador t2 = new Trabajador(2, "Tomas", cargos[1], 88);
        Trabajador t3 = new Trabajador(3, "Eric", cargos[2], 33);

        sistema.agregarTrabajador(t1);
        sistema.agregarTrabajador(t2);
        sistema.agregarTrabajador(t3);

        Proyecto p1 = new Proyecto("Metro Bogotá", 50);

        p1.agregarTrabajador(t1);
        p1.agregarTrabajador(t2);

        sistema.agregarProyecto(p1);

        System.out.println("Asignaciones");
        sistema.mostrarAsignaciones();

        System.out.println("\nMejores trabajadores");
        sistema.mejoresTrabajadores(80);

        System.out.println("\nOrdenados por desempeño");
        sistema.ordenarDesempeno();


        Mostrar<Trabajador> mostrar = new Mostrar<>();
        System.out.println("\nUsando clase genérica:");
        mostrar.imprimir(sistema.getTrabajadores());
    }
}