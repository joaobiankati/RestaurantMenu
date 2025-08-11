import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<Integer, Pedido> pedidos = new HashMap<>();
    private static double totalArrecadado = 0.0;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== RESTAURANTE ===");
            System.out.println("1 – Novo pedido");
            System.out.println("2 – Adicionar item");
            System.out.println("3 – Finalizar pedido");
            System.out.println("4 – Relatório diário");
            System.out.println("0 – Sair");
            System.out.print("Opção: ");
            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 0:
                    System.out.println("Encerrando o sistema...");
                    sc.close();
                    return;

                case 1:
                    System.out.print("Mesa (número): ");
                    int mesa = Integer.parseInt(sc.nextLine());
                    Pedido novo = new Pedido(mesa);
                    pedidos.put(novo.getId(), novo);
                    System.out.println("Pedido criado com ID: " + novo.getId());
                    break;

                case 2:
                    System.out.print("ID do pedido: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Pedido p = pedidos.get(id);
                    if (p == null || p.foiFinalizado()) {
                        System.out.println("Pedido não encontrado ou já finalizado.");
                        break;
                    }
                    System.out.print("Nome do item: ");
                    String nomeItem = sc.nextLine();
                    System.out.print("Preço do item: ");
                    double precoItem = Double.parseDouble(sc.nextLine());
                    p.adicionarItem(nomeItem, precoItem);
                    System.out.println("Item adicionado ao pedido.");
                    break;

                case 3:
                    System.out.print("ID do pedido: ");
                    int idPedido = Integer.parseInt(sc.nextLine());
                    Pedido pedido = pedidos.get(idPedido);
                    if (pedido == null || pedido.foiFinalizado()) {
                        System.out.println("Pedido inválido ou já finalizado.");
                        break;
                    }
                    double total = pedido.calcularTotal();
                    pedido.finalizar();
                    totalArrecadado += total;
                    System.out.println("Pedido finalizado. Total a pagar: R$" + total);
                    break;

                case 4:
                    System.out.println("=== RELATÓRIO DIÁRIO ===");
                    for (Pedido ped : pedidos.values()) {
                        System.out.println(ped);
                    }
                    System.out.println("Total arrecadado: R$" + totalArrecadado);
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }
}
