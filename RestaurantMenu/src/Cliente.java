public class Cliente extends Pessoa {
    public Cliente(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public void cadastro() {
        System.out.println("Nome cliente: " + getNome());
    }
}