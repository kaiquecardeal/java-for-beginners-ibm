import java.util.Scanner;

public class FinalProject {



    public static void main(String[] args) {

        //Tarefa 1: Matriz de Strings de Itens
        //Crie uma matriz de string com os itens que você deseja comprar no supermercado. Deve ter no min. 10 e max 25
        String[][] itens = {"Arroz", "Feijão", "Macarrão", "Carne", "Frango", "Leite", "Pão", "Ovos", "Manteiga", "Queijo",
                "Tomate", "Cebola", "Alface", "Cenoura", "Batata", "Banana", "Maçã", "Laranja", "Uva", "Abacaxi" };
        //Tarefa 2: Matriz de float de preço unitário
        //Crie uma matriz de float com o preço unitário dos itens, que corresponda ás posições na matriz de itens. A matriz de float deve ter o mesmo tamanho que a matriz de string.
        float[][] precos = {5.99, 4.49, 3.29, 15.99, 12.49, 2.99, 1.99, 6.49, 7.99, 8.49,
                2.79, 1.49, 1.99, 0.99, 1.29, 0.59, 0.79, 0.89, 2.19, 3.49};
        //Tarefa 3: Importar e criar um objeto Scanner
        Scanner scanner = new Scanner(System.in);

        //Tarefa 4: Criar um loop infinito
        //Crie um loop infinito que seja executado pelo tempo que o usuário desejar. O loop deve sair quando o usuário digitar "sair".(ignore maiúsculas e minúsculas)
        while (true) {
            System.out.println("Digite o nome do item que você deseja comprar (ou 'sair' para encerrar): ");
            String itemDesejado = scanner.nextLine();
            int indiceItem = -1;
            String nomeItemEscolhido = null;

            if (itemDesejado.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando o programa. Obrigado por usar nosso sistema de compras!");
            } //Tarefa 5: Crie um loop infinito interno para compras.
            //Crie um loop infinito que dure enquanto o usuário desejar adicionar itens ao carrinho. O loop deve sair quando o usuário digitar "finalizar" (ignore maiúsculas e minúsculas).
            else if (itemDesejado.equalsIgnoreCase("encerrar")) {
                System.out.println("Finalizando a compra. Obrigado por usar nosso sistema de compras!");
            }
            //Tarefa 6: Obter a entrada do usuário para o nome do item.
            //Obtenha a entrada do usuario para o nome do item e verifique o array para o item. Se o item estiver na array, obtenha o indice do item e armazene o nome do item.
            else if (!itemDesejado.equalsIgnoreCase("sair") && !itemDesejado.equalsIgnoreCase("encerrar")) {
                for (int i = 0; i < itens.length; i++) {
                    if (itens[i].equalsIgnoreCase(itemDesejado)) {
                        indiceItem = i;
                        nomeItemEscolhido = itens[i];
                        break;
                    }
                }
                if (indiceItem != -1) {
                    System.out.println("Item Encontrado!\n" +
                            "Nome do Item: " + nomeItemEscolhido
                            + "\nÍndice no Array: " + indiceItem);
                } else {
                    System.out.println("Nenhum item encontrado!");
                }
            }
            //Tarefa 7: Obter o preço do item com base na posição do índice.
            //Obtenha o preço do item na mesma posição do índice na matriz que o item.
            if (indiceItem == -1) {
                System.out.println("Nenhum item encontrado!");
            } else {
                float precoItem = precos[indiceItem];
                System.out.println("Preço do Item: R$" + precoItem);
            }
            //Tarefa 8: Obetenha a quantidade do item e encontre o preço do item.
            //Calcule o preço de cada item e adicione os preços á conta total.
            if (indiceItem != -1) {
                System.out.println("Digite a quantidade que você deseja comprar do item " + nomeItemEscolhido + ": ");
                int quantidade = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer do scanner
                float precoTotalItem = precos[indiceItem] * quantidade;
                System.out.println("Preço total para " + quantidade + " unidades de " + nomeItemEscolhido + ": R$" + precoTotalItem);
            }
            //Tarefa 9: Imprimir preço total da compra.
            //Quando todos os itens necessários forem escolhidos, imprima o preço total da compra.
            if (itemDesejado.equalsIgnoreCase("encerrar")) {
                float precoTotalCompra = 0;
                for (int i = 0; i < precos.length; i++) {
                    precoTotalCompra += precos[i];
                }
                System.out.println("Preço total da compra: R$" + precoTotalCompra);
                break; // Sair do loop infinito principal
            }
            //Tarefa 13: Totalizar a conta com descontos
            //Modifique seu programa para aplicar descontos na conta total com base em determinadas condições.
            if (itemDesejado.equalsIgnoreCase("encerrar")) {
                float precoTotalCompra = 0;
                for (int i = 0; i < precos.length; i++) {
                    precoTotalCompra += precos[i];
                }
                // Aplicar desconto de 10% se o total for maior que R$100
                if (precoTotalCompra > 100) {
                    precoTotalCompra *= 0.9; // Aplica desconto de 10%
                    System.out.println("Desconto de 10% aplicado!");
                }
                System.out.println("Preço total da compra: R$" + precoTotalCompra);
                break; // Sair do loop infinito principal
            }
        }
    }
    //Tarefa 10: Implementar a funcionalidade de pesquisa de itens
    //Crie um método para pesquisar um item na matriz de itens.
    public static int pesquisarItem(String[][] itens, String itemDesejado) {
        for (int i = 0; i < itens.length; i++) {
            if (itens[i].equalsIgnoreCase(itemDesejado)) {
                return i; // Retorna o índice do item encontrado
            }
        }
        return -1; // Retorna -1 se o item não for encontrado
    }
    //Tarefa 11: Calcular o preço médio
    //Crie um método para calcular o preço médio dos itens.
    public static float calcularPrecoMedio(float[][] precos) {
        float soma = 0;
        for (int i = 0; i < precos.length; i++) {
            soma += precos[i];
        }
        return soma / precos.length; // Retorna o preço médio
    }
    //Tarefa 12: Filtrar itens abaixo de um determinado preço
    //Crie um método para filtrar itens abaixo de um preço especificado.
    public static String[] filtrarItensAbaixoDePreco(String[][] itens, float[][] precos, float precoMaximo) {
        String[] itensFiltrados = new String[itens.length];
        int count = 0;
        for (int i = 0; i < precos.length; i++) {
            if (precos[i] < precoMaximo) {
                itensFiltrados[count] = itens[i];
                count++;
            }
        }
        String[] resultado = new String[count];
        System.arraycopy(itensFiltrados, 0, resultado, 0, count);
        return resultado; // Retorna o array de itens filtrados
    }


}

















