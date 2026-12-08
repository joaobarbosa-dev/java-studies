package modulo2.classes.exercicios.exercicio2;

public class Main {
    public static void main(String[]args) {

        Funcionario funcionario1 = new Funcionario();
        Funcionario funcionario2 = new Funcionario();
        Funcionario funcionario3 = new Funcionario();

        funcionario1.matricula = 101;
        funcionario1.nome = "Carlos";
        funcionario1.cargo = "Desenvolvedor";
        funcionario1.salario = 4000.0;
        funcionario1.ativo = true;

        funcionario2.matricula = 102;
        funcionario2.nome = "Rafael";
        funcionario2.cargo = "Analista";
        funcionario2.salario = 3500.0;
        funcionario2.ativo = true;

        funcionario3.matricula = 103;
        funcionario3.nome = "Bruno";
        funcionario3.cargo = "Designer";
        funcionario3.salario = 3000.0;
        funcionario3.ativo = false;

        int quantidadeAtivo = 0;
        String ativo1 = "";
        String ativo2 = "";
        String ativo3 = "";
        if (funcionario1.ativo) {
            ativo1 = "Ativo";
            quantidadeAtivo++;
        } else {
            ativo1 = "Inativo";
        }
        if (funcionario2.ativo) {
            ativo2 = "Ativo";
            quantidadeAtivo++;
        } else {
            ativo2 = "Inativo";
        }
        if (funcionario3.ativo) {
            ativo3 = "Ativo";
            quantidadeAtivo++;
        } else {
            ativo3 = "Inativo";
        }

        System.out.printf("===== FUNCIONÁRIOS =====%n" +

                                "%nMatrícula: %d%n" +
                                "Nome: %s%n" +
                                "Cargo: %s%n" +
                                "Salário: R$ %.2f%n" +
                                "Status: %s%n" +

                                "%nMatrícula: %d%n" +
                                "Nome: %s%n" +
                                "Cargo: %s%n" +
                                "Salário: R$ %.2f%n" +
                                "Status: %s%n" +

                                "%nMatrícula: %d%n" +
                                "Nome: %s%n" +
                                "Cargo: %s%n" +
                                "Salário: R$ %.2f%n" +
                                "Status: %s%n",
                funcionario1.matricula,funcionario1.nome,funcionario1.cargo,funcionario1.salario,ativo1,
                funcionario2.matricula,funcionario2.nome,funcionario2.cargo,funcionario2.salario,ativo2,
                funcionario3.matricula,funcionario3.nome,funcionario3.cargo,funcionario3.salario,ativo3);

        double total = 0;
        if (funcionario1.ativo) {
            total += funcionario1.salario;
            funcionario1.salario += funcionario1.salario * 0.10;
        }
        if (funcionario2.ativo) {
            total += funcionario2.salario;
            funcionario2.salario += funcionario2.salario * 0.10;
        }
        if (funcionario3.ativo) {
            total += funcionario3.salario;
            funcionario3.salario += funcionario3.salario * 0.10;
        }

        System.out.printf("%n===== RELATÓRIO SALARIAL =====%n" +
                            "%nCusto salarial inicial: R$ %.2f%n",total);

        System.out.printf("%n===== SALÁRIOS ATUALIZADOS =====%n" +
                            "%s: R$ %.2f%n" +
                            "%s: R$ %.2f%n" +
                            "%s: R$ %.2f%n",
                funcionario1.nome, funcionario1.salario,
                funcionario2.nome,funcionario2.salario,
                funcionario3.nome,funcionario3.salario);

        double maiorSalario = 0;
        String funcionario = "";
        if (funcionario1.ativo && funcionario1.salario > maiorSalario) {
            maiorSalario = funcionario1.salario;
            funcionario = funcionario1.nome;
        }
        if (funcionario2.ativo && funcionario2.salario > maiorSalario) {
            maiorSalario = funcionario2.salario;
            funcionario = funcionario2.nome;
        }
        if (funcionario3.ativo && funcionario3.salario > maiorSalario) {
            maiorSalario = funcionario3.salario;
            funcionario = funcionario3.nome;
        }

        double custoSalarial = 0;
        if (funcionario1.ativo) {
            custoSalarial += funcionario1.salario;
        }
        if (funcionario2.ativo) {
            custoSalarial += funcionario2.salario;
        }
        if (funcionario3.ativo) {
            custoSalarial += funcionario3.salario;
        }

        if (quantidadeAtivo == 0) {
            System.out.println("Nenhum funcionário ativo.\n" +
                    "Novo custo salarial: R$ 0.00");
        } else {
            System.out.printf("%nFuncionário ativo com maior salário: %s%n" +
                    "Maior salário: R$ %.2f%n" +
                    "Novo custo salarial: R$ %.2f%n",funcionario,maiorSalario,custoSalarial);
        }
    }
}
