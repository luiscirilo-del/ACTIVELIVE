
import java.util.ArrayList;
import java.util.Scanner;

public class ActiveLive {

    static Scanner entrada = new Scanner(System.in);

    static ArrayList<Usuario> usuarios = new ArrayList<>();
    static ArrayList<ProjetoSocial> projetos = new ArrayList<>();
    static ArrayList<SolicitacaoAjuda> solicitacoes = new ArrayList<>();
    static ArrayList<Doacao> doacoes = new ArrayList<>();
    static ArrayList<Avaliacao> avaliacoes = new ArrayList<>();

    public static void main(String[] args) {

        String opcao;

        do {
            System.out.println("\n========== ACTIVE LIFE ==========");
            System.out.println("1 - Cadastrar beneficiário");
            System.out.println("2 - Cadastrar voluntário");
            System.out.println("3 - Cadastrar projeto social");
            System.out.println("4 - Registrar solicitação de ajuda");
            System.out.println("5 - Cadastrar doação");
            System.out.println("6 - Listar cadastros");
            System.out.println("7 - Atualizar solicitação");
            System.out.println("8 - Avaliar solicitação concluída");
            System.out.println("9 - Reservar e entregar doação");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextLine();

            switch (opcao) {
                case "1":
                    cadastrarBeneficiario();
                    break;

                case "2":
                    cadastrarVoluntario();
                    break;

                case "3":
                    cadastrarProjeto();
                    break;

                case "4":
                    registrarSolicitacao();
                    break;

                case "5":
                    cadastrarDoacao();
                    break;

                case "6":
                    listarCadastros();
                    break;

                case "7":
                    atualizarSolicitacao();
                    break;

                case "8":
                    cadastrarAvaliacao();
                    break;

                case "9":
                    processarDoacao();
                    break;

                case "0":
                    System.out.println("Encerrando o ACTIVE LIFE...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (!opcao.equals("0"));

        entrada.close();
    }

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine();
    }

    static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine();

            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    static void cadastrarBeneficiario() {

        System.out.println("\n--- Cadastro de Beneficiário ---");

        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        String endereco = lerTexto("Endereço: ");

        Beneficiario beneficiario =
            new Beneficiario(nome, telefone, email, endereco);

        usuarios.add(beneficiario);

        System.out.println("Beneficiário cadastrado com sucesso!");
    }

    static void cadastrarVoluntario() {

        System.out.println("\n--- Cadastro de Voluntário ---");

        String nome = lerTexto("Nome: ");
        String telefone = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        String endereco = lerTexto("Endereço: ");
        String area = lerTexto("Área de interesse: ");
        String disponibilidade = lerTexto("Disponibilidade: ");
        String habilidades = lerTexto("Habilidades: ");

        Voluntario voluntario = new Voluntario(
            nome, telefone, email, endereco,
            area, disponibilidade, habilidades
        );

        usuarios.add(voluntario);

        System.out.println("Voluntário cadastrado com sucesso!");
    }

    static void cadastrarProjeto() {

        System.out.println("\n--- Cadastro de Projeto Social ---");

        String nome = lerTexto("Nome do projeto: ");
        String descricao = lerTexto("Descrição: ");
        String localidade = lerTexto("Localidade: ");
        String categoria = lerTexto("Categoria: ");

        ProjetoSocial projeto = new ProjetoSocial(
            nome, descricao, localidade, categoria
        );

        projetos.add(projeto);

        System.out.println("Projeto cadastrado com sucesso!");
    }

    static void registrarSolicitacao() {

        System.out.println("\n--- Solicitação de Ajuda ---");

        int indiceBeneficiario = escolherBeneficiario();

        if (indiceBeneficiario == -1) {
            return;
        }

        Beneficiario beneficiario =
            (Beneficiario) usuarios.get(indiceBeneficiario);

        String tipo = lerTexto("Tipo de ajuda: ");
        String descricao = lerTexto("Descrição: ");
        String localidade = lerTexto("Localidade: ");

        SolicitacaoAjuda solicitacao = new SolicitacaoAjuda(
            tipo, descricao, localidade, beneficiario
        );

        solicitacoes.add(solicitacao);

        if (!projetos.isEmpty()) {
            String resposta = lerTexto(
                "Deseja associar a um projeto? (s/n): "
            );

            if (resposta.equalsIgnoreCase("s")) {
                int indiceProjeto = escolherProjeto();

                if (indiceProjeto != -1) {
                    solicitacao.associarProjeto(
                        projetos.get(indiceProjeto)
                    );
                }
            }
        }

        System.out.println("Solicitação registrada com sucesso!");
    }

    static void cadastrarDoacao() {

        System.out.println("\n--- Cadastro de Doação ---");

        int indiceProjeto = escolherProjeto();

        if (indiceProjeto == -1) {
            return;
        }

        ProjetoSocial projeto = projetos.get(indiceProjeto);

        String tipo = lerTexto("Tipo de doação: ");
        int quantidade = lerInteiro("Quantidade: ");

        try {
            Doacao doacao = new Doacao(tipo, quantidade, projeto);
            doacoes.add(doacao);

            System.out.println("Doação cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void listarCadastros() {

        System.out.println("\n========== CADASTROS ==========");

        System.out.println("\n--- Usuários ---");

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        }

        for (Usuario usuario : usuarios) {

            usuario.consultarPerfil();

            if (usuario instanceof Voluntario) {
                Voluntario voluntario = (Voluntario) usuario;

                System.out.println("Tipo: Voluntário");
                System.out.println(
                    "Área: " + voluntario.getAreaInteresse()
                );
                System.out.println(
                    "Disponibilidade: " + voluntario.getDisponibilidade()
                );
                System.out.println(
                    "Habilidades: " + voluntario.getHabilidades()
                );

            } else if (usuario instanceof Beneficiario) {
                System.out.println("Tipo: Beneficiário");
            }

            System.out.println("-------------------------");
        }

        System.out.println("\n--- Projetos ---");

        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.");
        }

        for (ProjetoSocial projeto : projetos) {
            projeto.divulgarProjeto();
            System.out.println("-------------------------");
        }

        System.out.println("\n--- Solicitações ---");

        if (solicitacoes.isEmpty()) {
            System.out.println("Nenhuma solicitação cadastrada.");
        }

        for (SolicitacaoAjuda solicitacao : solicitacoes) {
            solicitacao.consultarAndamento();
            System.out.println("-------------------------");
        }

        System.out.println("\n--- Doações ---");

        if (doacoes.isEmpty()) {
            System.out.println("Nenhuma doação cadastrada.");
        }

        for (Doacao doacao : doacoes) {
            doacao.consultarDoacao();
            System.out.println("-------------------------");
        }

        System.out.println("\n--- Avaliações ---");

        if (avaliacoes.isEmpty()) {
            System.out.println("Nenhuma avaliação cadastrada.");
        }

        for (Avaliacao avaliacao : avaliacoes) {
            avaliacao.consultarAvaliacao();
            System.out.println("-------------------------");
        }
    }

    static void atualizarSolicitacao() {

        System.out.println("\n--- Atualizar Solicitação ---");

        int indice = escolherSolicitacao();

        if (indice == -1) {
            return;
        }

        System.out.println("Status disponíveis:");
        System.out.println("Pendente");
        System.out.println("Em andamento");
        System.out.println("Concluída");

        String novoStatus = lerTexto("Novo status: ");

        try {
            solicitacoes.get(indice).atualizarStatus(novoStatus);
            System.out.println("Status atualizado com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void cadastrarAvaliacao() {

        System.out.println("\n--- Avaliar Solicitação ---");

        int indice = escolherSolicitacao();

        if (indice == -1) {
            return;
        }

        SolicitacaoAjuda solicitacao = solicitacoes.get(indice);

        if (!solicitacao.estaConcluida()) {
            System.out.println(
                "A avaliação só pode ser feita após a conclusão."
            );
            return;
        }

        int nota = lerInteiro("Nota de 1 a 5: ");
        String comentario = lerTexto("Comentário: ");

        try {
            Avaliacao avaliacao = new Avaliacao(
                nota, comentario, solicitacao
            );

            avaliacoes.add(avaliacao);

            System.out.println("Avaliação cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void processarDoacao() {

        System.out.println("\n--- Reservar e Entregar Doação ---");

        if (doacoes.isEmpty()) {
            System.out.println("Não há doações cadastradas.");
            return;
        }

        for (int i = 0; i < doacoes.size(); i++) {
            Doacao doacao = doacoes.get(i);

            System.out.println(
                (i + 1) + " - " + doacao.getTipoDoacao()
                + " | Status: " + doacao.getStatus()
            );
        }

        int escolha = lerInteiro("Escolha a doação: ");

        if (escolha < 1 || escolha > doacoes.size()) {
            System.out.println("Número inválido.");
            return;
        }

        Doacao doacao = doacoes.get(escolha - 1);

        if (doacao.getStatus().equalsIgnoreCase("Disponível")) {
            doacao.reservarDoacao();

        } else if (doacao.getStatus().equalsIgnoreCase("Reservada")) {
            doacao.confirmarEntrega();

        } else {
            System.out.println("Essa doação já foi entregue.");
        }
    }

    static int escolherBeneficiario() {

        ArrayList<Integer> indices = new ArrayList<>();

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i) instanceof Beneficiario) {
                indices.add(i);
            }
        }

        if (indices.isEmpty()) {
            System.out.println("Nenhum beneficiário cadastrado.");
            return -1;
        }

        System.out.println("\nBeneficiários:");

        for (int i = 0; i < indices.size(); i++) {
            Usuario usuario = usuarios.get(indices.get(i));

            System.out.println(
                (i + 1) + " - " + usuario.getNome()
            );
        }

        int escolha = lerInteiro("Escolha o beneficiário: ");

        if (escolha < 1 || escolha > indices.size()) {
            System.out.println("Escolha inválida.");
            return -1;
        }

        return indices.get(escolha - 1);
    }

    static int escolherProjeto() {

        if (projetos.isEmpty()) {
            System.out.println("Nenhum projeto cadastrado.");
            return -1;
        }

        System.out.println("\nProjetos:");

        for (int i = 0; i < projetos.size(); i++) {
            System.out.println(
                (i + 1) + " - " + projetos.get(i).getNomeProjeto()
            );
        }

        int escolha = lerInteiro("Escolha o projeto: ");

        if (escolha < 1 || escolha > projetos.size()) {
            System.out.println("Escolha inválida.");
            return -1;
        }

        return escolha - 1;
    }

    static int escolherSolicitacao() {

        if (solicitacoes.isEmpty()) {
            System.out.println("Nenhuma solicitação cadastrada.");
            return -1;
        }

        System.out.println("\nSolicitações:");

        for (int i = 0; i < solicitacoes.size(); i++) {
            SolicitacaoAjuda solicitacao = solicitacoes.get(i);

            System.out.println(
                (i + 1) + " - "
                + solicitacao.getTipoAjuda()
                + " | Status: " + solicitacao.getStatus()
            );
        }

        int escolha = lerInteiro("Escolha a solicitação: ");

        if (escolha < 1 || escolha > solicitacoes.size()) {
            System.out.println("Escolha inválida.");
            return -1;
        }

        return escolha - 1;
    }
}
