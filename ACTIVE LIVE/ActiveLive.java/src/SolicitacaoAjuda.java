
import java.time.LocalDate;

public class SolicitacaoAjuda {

    private String tipoAjuda;
    private String descricao;
    private LocalDate dataSolicitacao;
    private String localidade;
    private String status;
    private Beneficiario beneficiario;
    private ProjetoSocial projeto;

    public SolicitacaoAjuda(String tipoAjuda, String descricao,
                            String localidade, Beneficiario beneficiario) {

        this.tipoAjuda = tipoAjuda;
        this.descricao = descricao;
        this.localidade = localidade;
        this.beneficiario = beneficiario;
        this.dataSolicitacao = LocalDate.now();
        this.status = "Pendente";
        this.projeto = null;
    }

    public void atualizarStatus(String novoStatus) {

        if (novoStatus == null) {
            throw new IllegalArgumentException("Status inválido.");
        }

        if (novoStatus.equalsIgnoreCase("Pendente")) {
            this.status = "Pendente";

        } else if (novoStatus.equalsIgnoreCase("Em andamento")) {
            this.status = "Em andamento";

        } else if (novoStatus.equalsIgnoreCase("Concluída")
                || novoStatus.equalsIgnoreCase("Concluida")) {
            this.status = "Concluída";

        } else {
            throw new IllegalArgumentException("Status inválido.");
        }
    }

    public void associarProjeto(ProjetoSocial projeto) {
        this.projeto = projeto;
    }

    public void consultarAndamento() {
        System.out.println("Tipo de ajuda: " + tipoAjuda);
        System.out.println("Descrição: " + descricao);
        System.out.println("Data: " + dataSolicitacao);
        System.out.println("Localidade: " + localidade);
        System.out.println("Status: " + status);
        System.out.println("Beneficiário: " + beneficiario.getNome());

        if (projeto != null) {
            System.out.println("Projeto: " + projeto.getNomeProjeto());
        } else {
            System.out.println("Projeto: Não associado");
        }
    }

    public boolean estaConcluida() {
        return status.equalsIgnoreCase("Concluída")
                || status.equalsIgnoreCase("Concluida");
    }

    public String getTipoAjuda() {
        return tipoAjuda;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getStatus() {
        return status;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public ProjetoSocial getProjeto() {
        return projeto;
    }
}
