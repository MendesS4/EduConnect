package ui;

import model.*;
import repository.*;
import service.*;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private final AlunoRepository alunoRepo = new AlunoRepository();
    private final ProfessorRepository professorRepo = new ProfessorRepository();
    private final CursoRepository cursoRepo = new CursoRepository();
    private final TurmaRepository turmaRepo = new TurmaRepository();

    private final CadastroService cadastroService = new CadastroService(alunoRepo, professorRepo, cursoRepo);
    private final TurmaService turmaService = new TurmaService(turmaRepo);
    private final AvaliacaoService avaliacaoService = new AvaliacaoService();
    private final RelatorioService relatorioService = new RelatorioService();
    private final AutenticadorService authService = new AutenticadorService();

    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opc;
        do {
            exibirMenu();
            opc = lerInt("Escolha: ");
            switch (opc) {
                case 1 -> cadastrarAluno();
                case 2 -> cadastrarProfessor();
                case 3 -> cadastrarCurso();
                case 4 -> criarTurma();
                case 5 -> associarAlunoTurma();
                case 6 -> registrarAvaliacao();
                case 7 -> gerarRelatorios();
                case 8 -> testarAutenticacao();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opc != 0);
    }

    private void exibirMenu() {
        System.out.println("\n=== SGE EduConnect ===");
        System.out.println("1. Cadastrar Aluno");
        System.out.println("2. Cadastrar Professor");
        System.out.println("3. Cadastrar Curso");
        System.out.println("4. Criar Turma");
        System.out.println("5. Associar/Remover Aluno em Turma");
        System.out.println("6. Registrar Avaliação");
        System.out.println("7. Gerar Relatórios");
        System.out.println("8. Testar Autenticação");
        System.out.println("0. Sair");
    }

    private void cadastrarAluno() {
        String id = ler("ID do aluno: ");
        String nome = ler("Nome: ");
        String login = ler("Login: ");
        String senha = ler("Senha: ");
        String matricula = ler("Matrícula: ");
        listarCursos();
        String idCurso = ler("ID do curso (ou vazio para nenhum): ");
        Curso curso = idCurso.isBlank() ? null : cursoRepo.getById(idCurso);
        Aluno a = cadastroService.cadastrarAluno(id, nome, login, senha, matricula, curso);
        System.out.println("Aluno cadastrado: " + a.gerarRelatorio());
    }

    private void cadastrarProfessor() {
        String id = ler("ID do professor: ");
        String nome = ler("Nome: ");
        String login = ler("Login: ");
        String senha = ler("Senha: ");
        String especialidade = ler("Especialidade: ");
        String registro = ler("Registro: ");
        Professor p = cadastroService.cadastrarProfessor(id, nome, login, senha, especialidade, registro);
        System.out.println("Professor cadastrado: " + p.gerarRelatorio());
    }

    private void cadastrarCurso() {
        System.out.println("1. Presencial  |  2. EAD");
        int tipo = lerInt("Tipo: ");
        String id = ler("ID do curso: ");
        String nome = ler("Nome: ");
        String codigo = ler("Código: ");
        int carga = lerInt("Carga horária: ");
        Curso c;
        if (tipo == 1) {
            String sala = ler("Sala de aula: ");
            c = cadastroService.cadastrarCursoPresencial(id, nome, codigo, carga, sala);
        } else {
            String plataforma = ler("Plataforma virtual: ");
            c = cadastroService.cadastrarCursoEAD(id, nome, codigo, carga, plataforma);
        }
        System.out.println("Curso cadastrado: " + c.detalharCurso());
    }

    private void criarTurma() {
        String id = ler("ID da turma: ");
        String codigo = ler("Código da turma: ");
        listarProfessores();
        String idProf = ler("ID do professor: ");
        listarCursos();
        String idCurso = ler("ID do curso: ");

        Professor p = professorRepo.getByRegistro(idProf);
        Curso c = cursoRepo.getByCodigo(idCurso);
        if (p == null || c == null) {
            System.out.println("Professor ou Curso inválido.");
            return;
        }
        Turma t = turmaService.criarTurma(id, codigo, p, c);
        System.out.println("Turma criada: " + t.resumo());
    }

    private void associarAlunoTurma() {
        listarTurmas();
        String idTurma = ler("ID da turma: ");
        Turma turma = turmaRepo.getByCodigo(idTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }
        System.out.println("1. Adicionar  |  2. Remover");
        int op = lerInt("Ação: ");
        listarAlunos();
        String matricula = ler("Matrícula do aluno: ");
        Aluno aluno = alunoRepo.getByMatricula(matricula);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        boolean ok = (op == 1) ? turmaService.associarAluno(turma, aluno) : turmaService.removerAluno(turma, aluno);
        System.out.println(ok ? "Operação concluída." : "Operação falhou.");
        System.out.println(turma.resumo());
    }

    private void registrarAvaliacao() {
        listarTurmas();
        String idTurma = ler("ID da turma: ");
        Turma turma = turmaRepo.getById(idTurma);
        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }
        listarAlunos();
        String idAluno = ler("ID do aluno: ");
        Aluno aluno = alunoRepo.getById(idAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        String desc = ler("Descrição da avaliação: ");
        Avaliacao av = avaliacaoService.registrarAvaliacao(desc, aluno, turma);
        double nota = lerDouble("Nota (0–10): ");
        if (avaliacaoService.atribuirNota(av, nota)) {
            System.out.println("Avaliação registrada com nota.");
        } else {
            System.out.println("Nota inválida. Avaliação registrada sem nota.");
        }
    }

    private void gerarRelatorios() {
        System.out.println("Relatórios disponíveis:");
        System.out.println("1. Alunos");
        System.out.println("2. Professores");
        System.out.println("3. Cursos");
        System.out.println("4. Turmas");
        System.out.println("5. Sequência (misto)");
        int op = lerInt("Escolha: ");
        switch (op) {
            case 1 -> alunoRepo.listAll().forEach(relatorioService::imprimirRelatorioAluno);
            case 2 -> professorRepo.listAll().forEach(relatorioService::imprimirRelatorioProfessor);
            case 3 -> cursoRepo.listAll().forEach(relatorioService::imprimirRelatorioCurso);
            case 4 -> turmaRepo.listAll().forEach(relatorioService::imprimirResumoTurma);
            case 5 -> {
                List<Object> itens = new java.util.ArrayList<>();
                itens.addAll(alunoRepo.listAll());
                itens.addAll(professorRepo.listAll());
                itens.addAll(cursoRepo.listAll());
                itens.addAll(turmaRepo.listAll());
                relatorioService.imprimirRelatoriosEmSequencia(itens);
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    private void testarAutenticacao() {
        System.out.println("Teste rápido: informe login/senha de um usuário (Aluno/Professor/Administrador).");
        String tipo = ler("Tipo (A/P/ADM): ").trim().toUpperCase();
        Usuario u = null;
        switch (tipo) {
            case "A" -> {
                listarAlunos();
                u = alunoRepo.getById(ler("ID do aluno: "));
            }
            case "P" -> {
                listarProfessores();
                u = professorRepo.getById(ler("ID do professor: "));
            }
            case "ADM" -> {
                // Admin fictício para teste
                u = new Administrador("Admin", "admin", "123", "TOTAL");
            }
            default -> System.out.println("Tipo inválido.");
        }
        if (u == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }
        String login = ler("Login: ");
        String senha = ler("Senha: ");
        boolean ok = authService.login(u, login, senha);
        System.out.println(ok ? "Autenticado com sucesso." : "Falha na autenticação.");
    }

    // Helpers de listagem
    private void listarAlunos() {
        System.out.println("Alunos:");
        alunoRepo.listAll().forEach(a -> System.out.println("- Matricula: " + a.getMatricula() + " (repo ID não exibido) | Nome: " + a.getNome()));
        // Observação: usamos ID próprio do repositório; para simplificar, peça o ID repositório que você cadastrou.
    }

    private void listarProfessores() {
        System.out.println("Professores:");
        professorRepo.listAll().forEach(p -> System.out.println("- Nome: " + p.getNome() + " | Registro: " + p.getRegistro()));
    }

    private void listarCursos() {
        System.out.println("Cursos:");
        cursoRepo.listAll().forEach(c -> System.out.println("- " + c.detalharCurso()));
    }

    private void listarTurmas() {
        System.out.println("Turmas:");
        turmaRepo.listAll().forEach(t -> System.out.println("- " + t.resumo()));
    }

    // I/O helpers
    private String ler(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private int lerInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Número inválido. Tente novamente.");
            }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                return Double.parseDouble(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        }
    }
}
