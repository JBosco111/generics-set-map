import java.util.Collections;
import java.util.List;

public class ListaUtil {

    public static <T extends Comparable<? super T>> void ordenarExibir(List<T> lista) {

        Collections.sort(lista);

        System.out.println("Lista ordenada:");

        for (T item : lista) {
            System.out.println(item);
        }
    }
}