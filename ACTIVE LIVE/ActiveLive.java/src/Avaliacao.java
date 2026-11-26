
import java.time.LocalDate;

public class Avaliacao {

    private int nota;
    private String comentario;
    private LocalDate data;
    private SolicitacaoAjuda solicitacao;

    public Avaliacao(int nota, String comentario,
                     SolicitacaoAjuda solicitacao) {

        if (nota < 1 || nota > 5) {
            throw new IllegalArgumentException(
                "A nota deve estar entre 1 e 5."
            );
        }

        if (solicitacao == null || !solicitacao.estaConcluida()) {
            throw new IllegalArgumentException(
                "A solicitação precisa estar concluída."
            );
        }

        this.nota = nota;
        this.comentario = comentario;
        this.solicitacao = solicitacao;
        this.data = LocalDate.now();
    }

    public void editarComentario(String novoComentario) {
        this.comentario = novoComentario;
    }

    public void consultarAvaliacao() {
        System.out.println("Nota: " + nota);
        System.out.println("Comentário: " + comentario);
        System.out.println("Data: " + data);
        System.out.println(
            "Solicitação: " + solicitacao.getTipoAjuda()
        );
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public LocalDate getData() {
        return data;
    }

    public SolicitacaoAjuda getSolicitacao() {
        return solicitacao;
    }
}
