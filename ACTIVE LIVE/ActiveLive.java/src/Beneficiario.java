
public class Beneficiario extends Usuario {

    public Beneficiario(String nome, String telefone, String email,
                        String endereco) {

        super(nome, telefone, email, endereco);
    }

    public void registrarPedidoDeAjuda(String tipoAjuda) {
        System.out.println("Pedido de ajuda registrado!");
        System.out.println("Tipo de ajuda: " + tipoAjuda);
    }
}
