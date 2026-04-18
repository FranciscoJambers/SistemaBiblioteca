import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Livro livro1 = new Livro(1, "Dom Casmurro", "Machado de Assis", 2);
        Livro livro2 = new Livro(2, "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1);

        Aluno aluno1 = new Aluno(1, "Ana", "3A");
        Aluno aluno2 = new Aluno(2, "Bruno", "2B");

        sistema.cadastrarLivro(livro1);
        sistema.cadastrarLivro(livro2);
        sistema.cadastrarAluno(aluno1);
        sistema.cadastrarAluno(aluno2);

        sistema.registrarEmprestimo(new Emprestimo(1, livro1, aluno1, LocalDate.now()));
        sistema.registrarEmprestimo(new Emprestimo(2, livro2, aluno2, LocalDate.now()));

        System.out.println("=== LIVROS EMPRESTADOS NO MOMENTO ===");
        for (Livro livro : sistema.listarLivrosEmprestadosNoMomento()) {
            System.out.println(livro);
        }

        System.out.println("\n=== ALUNOS COM LIVROS EM ABERTO ===");
        for (Aluno aluno : sistema.listarAlunosComEmprestimosEmAberto()) {
            System.out.println(aluno);
        }

        sistema.registrarDevolucao(1, LocalDate.now());

        System.out.println("\n=== EMPRÉSTIMOS EM ABERTO APÓS DEVOLUÇÃO ===");
        for (Emprestimo emprestimo : sistema.listarEmprestimosAbertos()) {
            System.out.println(emprestimo);
        }
    }
}
