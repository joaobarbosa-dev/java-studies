package modulo2.classes.exercicios.exercicio1;

public class Main {
    public static void main(String[]args) {

        Aluno joao = new Aluno();
        Aluno pedro = new Aluno();
        Aluno lucas = new Aluno();

        joao.nome = "João";
        joao.idade = 19;
        joao.matricula = 101;
        joao.nota = 8.5;

        pedro.nome = "Pedro";
        pedro.idade = 20;
        pedro.matricula = 102;
        pedro.nota = 7.0;

        lucas.nome = "Lucas";
        lucas.idade = 18;
        lucas.matricula = 103;
        lucas.nota = 9.0;

        System.out.println("===== ALUNOS =====");
        System.out.printf("%nMatrícula: %d%n",joao.matricula);
        System.out.printf("Nome: %s%n",joao.nome);
        System.out.printf("Idade: %d%n",joao.idade);
        System.out.printf("Nota: %.2f%n",joao.nota);

        System.out.printf("%nMatrícula: %d%n",pedro.matricula);
        System.out.printf("Nome: %s%n",pedro.nome);
        System.out.printf("Idade: %d%n",pedro.idade);
        System.out.printf("Nota: %.2f%n%n",pedro.nota);

        System.out.printf("%nMatrícula: %d%n",lucas.matricula);
        System.out.printf("Nome: %s%n",lucas.nome);
        System.out.printf("Idade: %d%n",lucas.idade);
        System.out.printf("Nota: %.2f%n",lucas.nota);

        pedro.nota = 9.5;

        System.out.println("===== NOTAS ATUALIZADAS =====");
        System.out.printf("%nJoão: %.2f%n",joao.nota);
        System.out.printf("Pedro: %.2f%n",pedro.nota);
        System.out.printf("Lucas: %.2f%n",lucas.nota);
    }
}
