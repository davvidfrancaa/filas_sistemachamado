import java.util.LinkedList;
import java.util.List;

public class SistemaDeChamado {

    private final List<Chamado> fila = new LinkedList<>();

    public void adicionar(Chamado chamado) {

        int pos = 0;

        while (pos < fila.size()
                && fila.get(pos).getPrioridade() >= chamado.getPrioridade()) {
            pos++;
        }

        fila.add(pos, chamado);
    }

    public Chamado proximo() {
        return fila.isEmpty() ? null : fila.remove(0);
    }

    public Chamado consultarOProximo() {
        return fila.isEmpty() ? null : fila.get(0);
    }

    public long tamanho() {
        return fila.size();
    }
}