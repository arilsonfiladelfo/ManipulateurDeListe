import java.util.List;

public class ManipuladorDeLista {

    private List<Integer> listaInteiros;

    public List getListaInteiros() {
        return listaInteiros;
    }

    public void setListaInteiros(List listaInteiros) {
        this.listaInteiros = listaInteiros;
    }

    public ManipuladorDeLista(List listaInteiros) {
        this.listaInteiros = listaInteiros;
    }

    public void adicionarElemento(int elemento) {
        this.listaInteiros.add(elemento);
    }

    public boolean removerElemento(int elemento) {
        return listaInteiros.remove(Integer.valueOf(elemento));
    }

    public int encontrarMaior() {
        int maior = listaInteiros.get(0);
        for (int i = 1; i < listaInteiros.size(); i++) {
            int comparar = listaInteiros.get(i);
            if (maior < comparar) {
                maior = comparar;
            }
        }
        return maior;
    }

    public int encontrarMenor() {
        int menor = listaInteiros.get(0);
        for (int i = 1; i < listaInteiros.size(); i++) {
            int comparar = listaInteiros.get(i);
            if (comparar < menor) {
                menor = comparar;
            }
        }
        return menor;
    }

    public double calcularMedia() {
        if (listaInteiros.isEmpty()) return 0.0;
        int somaTotal = 0;
        for (int i = 0; i < listaInteiros.size(); i++) {
            somaTotal += listaInteiros.get(i);
        }
        return (double) somaTotal / listaInteiros.size();
    }

    public void mostrarLista() {
        System.out.println(getListaInteiros());
    }

    public boolean verificarListaVazia(){
        return getListaInteiros().isEmpty();
    }
}
