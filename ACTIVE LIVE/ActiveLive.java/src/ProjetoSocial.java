
public class ProjetoSocial {

    private String nomeProjeto;
    private String descricao;
    private String localidade;
    private String categoria;
    private String status;

    public ProjetoSocial(String nomeProjeto, String descricao,
                         String localidade, String categoria) {

        this.nomeProjeto = nomeProjeto;
        this.descricao = descricao;
        this.localidade = localidade;
        this.categoria = categoria;
        this.status = "Ativo";
    }

    public void divulgarProjeto() {
        System.out.println("Projeto: " + nomeProjeto);
        System.out.println("Descrição: " + descricao);
        System.out.println("Localidade: " + localidade);
        System.out.println("Categoria: " + categoria);
        System.out.println("Status: " + status);
    }

    public void atualizarStatus(String novoStatus) {
        if (novoStatus == null || novoStatus.trim().isEmpty()) {
            System.out.println("Status inválido.");
            return;
        }

        this.status = novoStatus;
    }

    public String getNomeProjeto() {
        return nomeProjeto;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getStatus() {
        return status;
    }
}
