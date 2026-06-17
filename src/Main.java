import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int opc = 0;
       Catalogo catalogo = new Catalogo();
       while (opc != 12){
           System.out.println("==========SISTEMA DE CATÁLOGO DE FILMES==========");
           System.out.println("1 - Inserir Filme");
           System.out.println("2 - Buscar Filme");
           System.out.println("3 - Remover Filme");
           System.out.println("4 - Exibir Filmes em Ordem");
           System.out.println("5 - Exibir Filmes em Pré-ordem");
           System.out.println("6 - Exibir Filmes em Pós-ordem");
           System.out.println("7 - Mostrar Filme com Maior Código");
           System.out.println("8 - Mostrar Filme com Menor Código");
           System.out.println("9 - Mostrar Quantidade de Filmes");
           System.out.println("10 - Mostrar Altura da Árvore");
           System.out.println("11 - Exibir Filmes Acima de Determinada Nota");
           System.out.println("12 - Encerrar o Sistema");
           System.out.println("DIGITE A OPÇÃO DESEJADA: ");
           opc = scanner.nextInt();
           scanner.nextLine();

           switch (opc){
               case 1:
                   System.out.println("Digite o Codigo: ");
                   int codigo = scanner.nextInt();
                   scanner.nextLine();
                   System.out.println("Digite o Nome: ");
                   String nome = scanner.nextLine();
                   System.out.println("Digite o Genero: ");
                   String genero = scanner.nextLine();
                   System.out.println("Digite o Ano de Lançamento: ");
                   int anoDeLancamento = scanner.nextInt();
                   scanner.nextLine();
                   System.out.println("Digite a Nota: ");
                   double nota = scanner.nextDouble();
                   scanner.nextLine();
                   Filme filme = new Filme(codigo, nome, genero, anoDeLancamento,nota);
                   catalogo.inserirFilme(filme);
                   break;
               case 2:
                   System.out.println("Digite o Nome do Filme para Busca: ");
                   String nomeBusca = scanner.nextLine();
                   Filme filmeBuscado = catalogo.buscarFilme(nomeBusca);
                   if (filmeBuscado == null){
                       System.out.println("ERRO: Filme não Encontrado.");
                   }
                   else {
                       System.out.println(filmeBuscado);
                   }
                   break;
               case 3:
                    if (catalogo.estaVazio()){
                        System.out.println("ERRO: O Catalogo está Vazio.");
                    }
                    else {
                        System.out.println("Digite o Codigo do Filme que será removido: ");
                        int codRemover = scanner.nextInt();
                        scanner.nextLine();
                        catalogo = catalogo.removerFilme(codRemover);
                        System.out.println("Filme Removido com Sucesso");
                    }
                    break;
               case 4:
                   if (catalogo.estaVazio()){
                       System.out.println("ERRO: O Catalogo está Vazio.");
                   } else {
                       catalogo.exibirEmOrdem();
                   }
                   break;
               case 5:
                   if (catalogo.estaVazio()){
                       System.out.println("ERRO: O Catalogo está Vazio.");
                   } else {
                       catalogo.exibirEmPreOrdem();
                   }
                   break;
               case 6:
                   if (catalogo.estaVazio()){
                       System.out.println("ERRO: O Catalogo está Vazio.");
                   } else {
                       catalogo.exibirEmPosOrdem();
                   }
                   break;
               case 7:
                   Filme maiorCodigo = catalogo.maiorCodigo();
                   if (maiorCodigo != null){
                       System.out.println("FILME COM MAIOR CODIGO CADASTRADO");
                       System.out.println(maiorCodigo);
                   } else {
                       System.out.println("ERRO: O Catalogo está vazio");
                   }
                   break;
               case 8:
                   Filme menorCodigo = catalogo.menorCodigo();
                   if (menorCodigo != null){
                       System.out.println("FILME COM MENOR CODIGO CADASTRADO");
                       System.out.println(menorCodigo);
                   } else {
                       System.out.println("ERRO: O Catalogo está vazio");
                   }
                   break;
               case 9:
                   int qtdFilmes = catalogo.quantidadeFilmes();
                   System.out.println("Total de Filmes Cadastrados: " + qtdFilmes);
                   break;
               case 10:
                   int altura = catalogo.altura();
                   if (altura == -1){
                       System.out.println("O Catalogo esta vazio. Altura: -1");
                   } else System.out.println("A Altura da Árvore Catalogo é: " + altura);
                   break;
               case 11:
                   if (catalogo.estaVazio()){
                       System.out.println("ERRO: O Catalogo está vazio");
                   } else {
                       System.out.println("Digite a nota de corte: ");
                       double notaCorte = scanner.nextDouble();
                       scanner.nextLine();
                       catalogo.filmesAcimaDaNota(notaCorte);
                   }
                   break;
               case 12:
                   System.out.println("==========ENCERRANDO O SISTEMA==========");
                   break;
               default:
                   System.out.println("A Opção Digitada É Invalida. Retornando ao Menu");
                   break;
           }
       }
       scanner.close();
    }
}