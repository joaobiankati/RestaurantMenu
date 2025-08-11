import java.util.ArrayList;
import java.util.List;

public class Pedido implements Interface{
    private static int nextid = 1;
    private int id;
    private int mesa;
    private List<Item> itens = new ArrayList<>();
    private boolean finalizado = false;

    public Pedido(int mesa){
        this.id = nextid++;
        this.mesa = mesa;
    }

    public int getId(){
        return id;
    }

    public boolean foiFinalizado() {
        return finalizado;
    }

    @Override
    public void adicionarItem(Item item) {
        if (!finalizado) itens.add(item);
    }
    public void adicionarItem(String nome, double preco) {
        adicionarItem(new Item(nome, preco));
    }

    @Override
    public double calcularTotal() {
        return itens.stream().mapToDouble(Item::getPreco).sum();
    }

    public void finalizar() {
        finalizado = true;
    }

    @Override
    public String toString() {
        return "Pedido #" + id + " | Mesa " + mesa + " | Total: R$" + calcularTotal();
    }


}