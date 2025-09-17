import java.util.Scanner;

/*
public class ExceptionTrial {
    public static void main(String[] args) {

        //Criando o scanner
        Scanner scanner = new Scanner(System.in);

        //Inicializando array
        String strArr[] = new String[5];

        //variável para rastrear o indice atual para adicionar strings
        int strIdx = 0;

        //Loop infinito para manter o programa rodando até o usuário decidir sair
        while (true) {
            //Mostrando o menu
            System.out.println(
                    "Pressine 1 para adicionar uma String, "
                            + "\n2 pega obter String de indice específico, "
                            + "\n3 para obter o tamanho da string em qualquer indice, "
                            + "\n4 para obter todas as strings da array, "
                            + "\nQualquer outro número para sair");

            //Lendo a escolha do usuário
            String userAction = scanner.nextLine();

            //Opção 1: Adicionar String à array
            if (userAction.equals("1")) {
                //Verificando se há espaço na array
                if (strIdx == 5) {
                    System.out.println("Já existe 5 strings na array.");
                } else {
                    //Pedindo ao usuário para inserir uma string
                    System.out.println("Insira a String ");
                    String inputStr = scanner.nextLine();

                    // Add a string na array e incrementa o índice
                    strArr[strIdx++] = inputStr;
                }
            }

            // Opção 2: Obter String de um índice específico
            else if (userAction.equals("2")) {

                //Pedindo ao usuário para inserir o índice
                System.out.println("Insira o indice que deseja recuperar ");
                int redIdx = Integer.parseInt(scanner.nextLine());

                // Recuperando e imprimindo a string do índice especificado
                System.out.println(strArr[redIdx]);
            }

            //Opção 3: Obter o tamanho da string em um índice específico
            else if (userAction.equals("3")) {
                //Pedindo ao usuário para inserir o índice
                System.out.println("Insira o indice que deseja recuperar o tamanho da string ");
                int retIdx = Integer.parseInt(scanner.nextLine());

                //Recuperando a string do índice especificado e imprimindo seu tamanho
                System.out.println(strArr[retIdx].length());
            }

            // Opção 4: Obter todas as strings na array
            else if (userAction.equals("4")) {
                //Criando Loop
                for(int i = 0; i<5; i++){
                    System.out.println(strArr[i]);
                }
            }
            // Qualquer outro número: Sair do programa.
            else {
                break;
            }
        }

    }
}*/
//Tratamento de exceções mas o programa não para quando ocorre uma exceção
public class ExceptionTrial {
    public static void main(String[] args) {
        // Criando scanner
        Scanner scanner = new Scanner(System.in);

        // Inicializando array
        String strArr[] = new String[5];

        // Variável para rastrear o índice atual para adicionar strings
        int strIdx = 0;

        // Loop infinito para manter o programa rodando até o usuário decidir sair
        while (true) {
            // Mostrando o menu
            System.out.println(
                    "Pressione 1 para adiciona uma String, "
                            + "\n2 para obter String de índice específico, "
                            + "\n3 para obter o tamanho da string em qualquer índice, "
                            + "\n4 para obter todas as strings da array, "
                            + "\nQualquer outro número para sair");

            // Lendo a escolha do usuário
            String userAction = scanner.nextLine();

            // Opção 1: Adicionar String à array
            if (userAction.equals("1")) {
                // Verificando se há espaço na array
                if (strIdx == 5) {
                    System.out.println("Já existe 5 strings na array.");
                } else {
                    // Pedindo ao usuário para inserir uma string
                    System.out.println("Insira a String ");
                    String inputStr = scanner.nextLine();

                    // Adiciona a string na array e incrementa o índice
                    strArr[strIdx++] = inputStr;
                }
            }

            // Opção 2: Obter String de um índice específico
            else if (userAction.equals("2")) {
                try {
                    // Pedindo ao usuário para inserir o índice
                    System.out.println("Insira o índice que deseja recuperar ");
                    int retIdx = Integer.parseInt(scanner.nextLine());
                    System.out.println("String no índice " + retIdx + " é: " + strArr[retIdx]);
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, insira um número válido.");
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Índice inválido. Por favor, insira um índice entre 0 e" + (strArr.length - 1));
                }
            }

            // Opção 3 : Obter o tamanho da String em um índice específico
            else if (userAction.equals("3")) {
                try {
                    // Pedindo ao usuário para inserir o índice
                    System.out.println("Insira o índice que deseja recuperar o tamanho da string ");
                    int retIdx = Integer.parseInt(scanner.nextLine());
                    System.out.println("O tamanho da string no índice " + retIdx + " é: " + strArr[retIdx].length());
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, insira um número válido.");
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Índice inválido. Por favor, insira um índice entre 0 e" + (strArr.length - 1));
                } catch (NullPointerException e) {
                    System.out.println("Não há string no índice especificado.");
                }
            }

            // Opção 4: Obter todas as strings na array
            else if (userAction.equals("4")) {
                System.out.println("Strings na array são: ");
                for (int i = 0; i < 5; i++) {
                    if (strArr[i] == null) {
                        System.out.println("Índice " + i + ": " + strArr[i]);
                    } else {
                        System.out.println("Indice " + i + ": (null)");
                    }
                }

            }

            // Qualquer outro número: Sair do programa.
            else {
                break;
            }
        }

        // Fechando o scanner
        scanner.close();
    }
}













































