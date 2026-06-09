import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 150.00));
        produtos.add(new Produto("Monitor", 1200.00));
        produtos.add(new Produto("Mouse", 80.00));
        produtos.add(new Produto("Headset", 250.00));

        ListaUtil.ordenarExibir(produtos);
    }
}