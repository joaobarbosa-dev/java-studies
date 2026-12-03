package modulo1.revisao;
import java.util.Scanner;

public class SistemaDeEstoque {

    static void exibirMenu() {
        System.out.println("===== SISTEMA DE ESTOQUE =====\n" +
                                "\n" +
                                "1 - Cadastrar produto\n" +
                                "2 - Listar produtos\n" +
                                "3 - Repor estoque\n" +
                                "4 - Realizar venda\n" +
                                "5 - Consultar produto\n" +
                                "6 - Exibir relatório\n" +
                                "0 - Sair");
    }

    static int cadastrarProduto(int[]codigoProduto, String[]nomeProduto, double[]precoUnitario, int[]quantidadeEstoque, int quantidadeCadastrada, Scanner input) {
        if (quantidadeCadastrada == codigoProduto.length) {
            System.out.println("Capacidade máxima atingida.");
            return quantidadeCadastrada;
        }

        System.out.println("Código: ");
        int codigo = input.nextInt();
        for (int i = 0; i < quantidadeCadastrada; i++) {
            if (codigo == codigoProduto[i]) {
                System.out.println("Código já cadastrado.");
                return quantidadeCadastrada;
            }
        }

        System.out.println("Nome: ");
        input.nextLine();
        String nome = input.nextLine();

        System.out.println("Preço unitário: ");
        double preco = input.nextDouble();
        if (preco <= 0) {
            System.out.println("Preço inválido.");
            return quantidadeCadastrada;
        }

        System.out.println("Quantidade: ");
        int quantidade = input.nextInt();
        if (quantidade < 0) {
            System.out.println("Quantidade inválida.");
            return quantidadeCadastrada;
        }

        codigoProduto[quantidadeCadastrada] = codigo;
        nomeProduto[quantidadeCadastrada] = nome;
        precoUnitario[quantidadeCadastrada] = preco;
        quantidadeEstoque[quantidadeCadastrada] = quantidade;

        System.out.println("Produto cadastrado com sucesso.");

        return quantidadeCadastrada + 1;
    }

    static void listarProduto(int quantidadeCadastrada,int[]codigoProduto, String[]nomeProduto, double[]precoUnitario, int[]quantidadeEstoque) {
        if (quantidadeCadastrada == 0) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (int i = 0; i < quantidadeCadastrada; i++) {
                System.out.printf("%d - %s - %.2f - Estoque: %d%n", codigoProduto[i], nomeProduto[i], precoUnitario[i], quantidadeEstoque[i]);
            }
        }
    }

    static void reporEstoque(int quantidadeCadastrada,int[]codigoProduto,int[]quantidadeEstoque, Scanner input) {
        System.out.print("Código: ");
        int codigo = input.nextInt();
        boolean codigoValido = false;
        boolean quantidadeValida = false;
        for (int i = 0; i < quantidadeCadastrada; i++) {
            if (codigo == codigoProduto[i]) {
                codigoValido = true;
                if (codigoValido) {
                    System.out.print("Quantidade: ");
                    int quantidade = input.nextInt();
                    if (quantidade > 0) {
                        quantidadeValida = true;
                        quantidadeEstoque[i] += quantidade;
                        System.out.printf("Estoque atualizado com sucesso.%nEstoque atual: %d", quantidadeEstoque[i]);
                    }
                }
            }
        }
        if (!codigoValido) {
            System.out.println("Código inválido.");
            return;
        }
        if (!quantidadeValida) {
            System.out.println("Quantidade inválida.");
        }
    }

    static void realizarVenda (int quantidadeCadastrada, int[]codigoProduto, int[]quantidadeEstoque, double[]precoUnitario ,int[]quantidadeVendidas, Scanner input) {
        System.out.print("Código: ");
        int codigo = input.nextInt();
        boolean codigoValido = false;
        boolean quantidadeValida = false;
        for (int i = 0; i < quantidadeCadastrada; i++) {
            if (codigo == codigoProduto[i]) {
                codigoValido = true;
                if (codigoValido) {
                    System.out.print("Quantidade: ");
                    int quantidade = input.nextInt();
                    if (quantidade <= quantidadeEstoque[i] && quantidade > 0) {
                        quantidadeValida = true;
                        quantidadeEstoque[i] -= quantidade;
                        quantidadeVendidas[i] += quantidade;
                        double faturamento = precoUnitario[i] * quantidade;
                        System.out.printf("Venda realizado com sucesso.%nValor total: R$ %.2f%nEstoque restante: %d%n",faturamento, quantidadeEstoque[i]);
                    }
                }
            }
        }
        if (!codigoValido) {
            System.out.println("Código inválido.");
            return;
        }
        if (!quantidadeValida) {
            System.out.println("Quantidade inválida.");
        }
    }

    static void consultarProduto(int quantidadeCadastrada,int[]codigoProduto, String[]nomeProduto, double[]precoUnitario, int[]quantidadeEstoque, int[]quantidadeVendidas, Scanner input) {
        System.out.print("Código: ");
        int codigo = input.nextInt();
        boolean codigoValido = false;
        for (int i = 0; i < quantidadeCadastrada; i++) {
            if (codigo == codigoProduto[i]) {
                codigoValido = true;
                double faturamento = precoUnitario[i] * quantidadeVendidas[i];
                System.out.printf("Código: %d%nProduto: %s%nPreço unitário: %.2f%nEstoque atual: %d%nUnidades vendidas: %d%nFaturamento do produto: %.2f%n",codigoProduto[i],nomeProduto[i],precoUnitario[i],quantidadeEstoque[i],quantidadeVendidas[i],faturamento);
            }
        }
        if (!codigoValido) {
            System.out.println("Produto não encontrado.");
        }
    }

    static void exibirRelatorio(int quantidadeCadastrada,int[]codigoProduto, String[]nomeProduto, double[]precoUnitario, int[]quantidadeEstoque, int[]quantidadeVendidas) {
        int quantidadeTotalEstoque = 0;
        int totalUnidadesVendidas = 0;
        double valorFinanceiroEstoque = 0;
        double faturamentoTotal = 0;
        int produtoMaisVendido = 0;
        int indiceProdutoMaisVendido = -1;
        if (quantidadeCadastrada == 0) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (int i = 0; i < quantidadeCadastrada; i++) {
                quantidadeTotalEstoque += quantidadeEstoque[i];
                totalUnidadesVendidas += quantidadeVendidas[i];
                valorFinanceiroEstoque += quantidadeEstoque[i] * precoUnitario[i];
                faturamentoTotal += quantidadeVendidas[i] * precoUnitario[i];
            }
            System.out.printf("Total de produtos cadastrados: %d%n" +
                    "Total de unidades em estoque: %d%n" +
                    "Total de unidades vendidas: %d%n" +
                    "Valor financeiro do estoque atual: %.2f%n" +
                    "Faturamento total: %.2f%n",quantidadeCadastrada, quantidadeTotalEstoque,totalUnidadesVendidas,valorFinanceiroEstoque,faturamentoTotal);
            if (totalUnidadesVendidas == 0) {
                System.out.println("Nenhuma unidade vendida.");
            } else {
                for (int i = 0; i < quantidadeCadastrada; i++) {
                    if (produtoMaisVendido < quantidadeVendidas[i]) {
                        produtoMaisVendido = quantidadeVendidas[i];
                        indiceProdutoMaisVendido = i;
                    }
                }
                double media = faturamentoTotal / totalUnidadesVendidas;
                System.out.printf("Produto mais vendido: %s%n" +
                        "Quantidade vendida do produto mais vendido: %d%n" +
                        "Média de faturamento por unidade vendida: %.2f%n",nomeProduto[indiceProdutoMaisVendido],quantidadeVendidas[indiceProdutoMaisVendido],media);
            }
        }
    }

    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);

        int[] codigoProduto = new int[5];
        String[] nomeProduto = new String[codigoProduto.length];
        double[] precoUnitario = new double[codigoProduto.length];
        int[] quantidadeEstoque = new int[codigoProduto.length];
        int[] quantidadeVendidas = new int[codigoProduto.length];
        int quantidadeCadastrada = 0;

        int opc;
        do {
            exibirMenu();
            System.out.print("Digite a opção que deseja: ");
            opc = input.nextInt();
            switch (opc) {
                case 1:
                    quantidadeCadastrada = cadastrarProduto(codigoProduto,nomeProduto,precoUnitario,quantidadeEstoque,quantidadeCadastrada,input);
                    break;
                case 2:
                    listarProduto(quantidadeCadastrada,codigoProduto,nomeProduto,precoUnitario,quantidadeEstoque);
                    break;
                case 3:
                    reporEstoque(quantidadeCadastrada,codigoProduto,quantidadeEstoque,input);
                    break;
                case 4:
                    realizarVenda(quantidadeCadastrada,codigoProduto,quantidadeEstoque,precoUnitario,quantidadeVendidas,input);
                    break;
                case 5:
                    consultarProduto(quantidadeCadastrada,codigoProduto,nomeProduto,precoUnitario,quantidadeEstoque,quantidadeVendidas,input);
                    break;
                case 6:
                    exibirRelatorio(quantidadeCadastrada,codigoProduto,nomeProduto,precoUnitario,quantidadeEstoque,quantidadeVendidas);
                    break;
                case 0:
                    System.out.println("Encerrando sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opc != 0);
        input.close();
    }
}
