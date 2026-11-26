
import java.util.ArrayList;

public class Voluntario extends Usuario {

    private String areaInteresse;
    private String disponibilidade;
    private String habilidades;
    private ArrayList<String> acoes;

    public Voluntario(String nome, String telefone, String email,
                      String endereco, String areaInteresse,
                      String disponibilidade, String habilidades) {

        super(nome, telefone, email, endereco);

        this.areaInteresse = areaInteresse;
        this.disponibilidade = disponibilidade;
        this.habilidades = habilidades;
        this.acoes = new ArrayList<>();
    }

    public void cadastrarDisponibilidade(String disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public void inscreverEmAcao(String acao) {
        if (acao != null && !acao.trim().isEmpty()) {
            acoes.add(acao);
            System.out.println("Voluntário inscrito na ação!");
        }
    }

    public void consultarAcoes() {
        if (acoes.isEmpty()) {
            System.out.println("Nenhuma ação cadastrada.");
            return;
        }

        for (String acao : acoes) {
            System.out.println("- " + acao);
        }
    }

    public String getAreaInteresse() {
        return areaInteresse;
    }

    public String getDisponibilidade() {
        return disponibilidade;
    }

    public String getHabilidades() {
        return habilidades;
    }
}
