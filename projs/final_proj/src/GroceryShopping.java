importa java.util.Scanner;

//Crie uma classe pública com um método main público.
public class GroceryShopping {
    public static void main(String[] args) {
        //Crie um array de Strings com os itens que você comprará no supermercado. Deve ter no mínimo 10, mas não mais que 25.
        String[] itens = new String[25];
        //Crie um array flutuante de preços unitários para os itens, que corresponda às posições de índice no array de itens. Ele deve ter o mesmo comprimento que o array de itens.
        float[] precos = new float[25];

        //Atribua valores aos arrays.
        itens[0] = "Arroz";
        precos[0] = 20.50f;
        itens[1] = "Feijão";
        precos[1] = 8.30f;
        itens[2] = "Macarrão";
        precos[2] = 5.00f;
        itens[3] = "Leite";
        precos[3] = 4.20f;
        itens[4] = "Pão";
        precos[4] = 3.50f;
        itens[5] = "Ovos";
        precos[5] = 6.00f;
        itens[6] = "Frango";
        precos[6] = 15.00f;
        itens[7] = "Carne";
        precos[7] = 25.00f;
        itens[8] = "Peixe";
        precos[8] = 30.00f;
        itens[9] = "Legumes";
        precos[9] = 12.00f;
        itens[10] = "Frutas";
        precos[10] = 10.00f;
        itens[11] = "Cereal";
        precos[11] = 7.50f;
        itens[12] = "Iogurte";
        precos[12] = 4.00f;
        itens[13] = "Queijo";
        precos[13] = 9.00f;
        itens[14] = "Manteiga";
        precos[14] = 8.00f;
        itens[15] = "Café";
        precos[15] = 15.00f;
        itens[16] = "Chá";
        precos[16] = 6.50f;
        itens[17] = "Açúcar";
        precos[17] = 4.50f;
        itens[18] = "Sal";
        precos[18] = 2.00f;
        itens[19] = "Óleo";
        precos[19] = 7.00f;
        itens[20] = "Vinagre";
        precos[20] = 5.50f;
        itens[21] = "Molho de tomate";
        precos[21] = 6.00f;
        itens[22] = "Biscoitos";
        precos[22] = 4.80f;
        itens[23] = "Sorvete";
        precos[23] = 12.00f;
        itens[24] = "Chocolate";
        precos[24] = 10.00f;

        //Importe e crie um objeto de scanner e crie um objeto do objeto de scanner para ler no console.
        Scanner scanner = new Scanner(System.in);

        //Crie um loop infinito que dure pelo tempo que o usuário desejar. O loop deve sair quando o usuário digitar Exit(ignorando maiúsculas e minúsculas).
        while (true) {
            System.out.println("Digite o nome do item que você deseja comprar (ou 'Exit' para sair):");
            String input = scanner.nextLine();
            //Se o usuário digitar Exit(ignorando maiúsculas e minúsculas), saia do loop.
            if (input.equalsIgnoreCase("Exit")) {
                System.out.println("Saindo do programa. Obrigado por usar o sistema de compras!");
                break;
            }
        }
        //Crie um loop inifinito que seja executado enquanto o usuário desejar adicionar itens. O loop deve sair quando o usuário digitar finish(ignorando maiúsculas e minúsculas), caso contraário, verifique o array em busca do item. Se o item estiver no Array, obtenha o preço e armazene-o. Caso contrário, lance uma exceção.
        while (true) {
            System.out.println("Digite o nome do item que você deseja adicionar ao carrinho (ou 'finish' para finalizar): ");
            String itemDesejado = scanner.nextLine();
            if (itemDesejado.equalsIgnoreCase("finish")) {
                System.out.println("O total da compra é: R$ " + total);
                System.out.println("Obrigado por comprar conosco!");
                break;
            }
            //Procurando o índice do item no array.
            int indice = -1;
            for (int i = 0; i < itens.length; i++) {
                if (itens[i].equals(itemDesejado)) {
                    indice = i;
                    break;
                }
            }
            //Se o índice for -1, o item não foi encontrado.
            if (indice == -1) {
                throw new ItemNotFoundException("Item não encontrado: " + itemDesejado + ". Por favor, tente novamente.");
            }
            //Recupere o preço do item da mesma posição de índice na matriz que o item. Calcule o preço de cada item e some cada preço ao total da conta.
            System.out.println("Insira a quantidade de" + itens[indice] + ":");
            int qntd = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha
            float precoItem = precos[indice] * qntd;
            total += precoItem;

            System.out.println(qntd + " x " + itens[indice] + " adicionado ao carrinho. Preço: R$ " + precoItem);
            System.out.println("Total atual: R$ " + total);

        }catch(ItemNotFoundException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println("Ocorreu um erro: " + e.getMessage());
        }
        //Feche o scanner.
        scanner.close();
    }
}




























