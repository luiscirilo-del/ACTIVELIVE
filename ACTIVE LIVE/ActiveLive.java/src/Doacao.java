
import java.time.LocalDate;

public class Doacao {

    private String tipoDoacao;
    private int quantidade;
    private LocalDate dataDisponibilidade;
    private String status;
    private ProjetoSocial projeto;

    public Doacao(String tipoDoacao, int quantidade,
                  ProjetoSocial projeto) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }

        this.tipoDoacao = tipoDoacao;
        this.quantidade = quantidade;
        this.projeto = projeto;
        this.dataDisponibilidade = LocalDate.now();
        this.status = "Disponível";
    }

    public void reservarDoacao() {
        if (status.equalsIgnoreCase("Disponível")) {
            status = "Reservada";
            System.out.println("Doação reservada com sucesso!");
        } else {
            System.out.println("Esta doação não está disponível.");
        }
    }

    public void confirmarEntrega() {
        if (status.equalsIgnoreCase("Reservada")) {
            status = "Entregue";
            System.out.println("Entrega confirmada com sucesso!");
        } else {
            System.out.println("A doação precisa estar reservada.");
        }
    }

    public void consultarDoacao() {
        System.out.println("Tipo: " + tipoDoacao);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Data: " + dataDisponibilidade);
        System.out.println("Status: " + status);
        System.out.println("Projeto: " + projeto.getNomeProjeto());
    }

    public String getTipoDoacao() {
        return tipoDoacao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public LocalDate getDataDisponibilidade() {
        return dataDisponibilidade;
    }

    public String getStatus() {
        return status;
    }

    public ProjetoSocial getProjeto() {
        return projeto;
    }
}
