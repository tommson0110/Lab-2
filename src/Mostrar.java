import java.util.List;

public class Mostrar<T> implements Imprimible<T> {

    @Override
    public void imprimir(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }
}