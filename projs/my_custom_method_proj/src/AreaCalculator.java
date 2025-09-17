import java.util.Scanner;//Importe o Scanner para ler a entrada do usuário

public class AreaCalculator {
    //Adicione o metódo para calcular a àrea aqui
    //adicione o menu para o usuario e chame o metódo de calcular a área aqui
    private static float pi = 3.142f;//Valor de pi

    //metódo para calcular a área do círculo
    private static float AreaDoCirculo(float raio) {
        return (pi * raio * raio);
    }

    private static float quadrado(float lado) {
        return (lado * lado);
    }

    private static float retangulo(float comprimento, float largura) {
        return (comprimento * largura);
    }

    //adicionando métodos para calcular o volme de esfera, cubo e paralelepípedo
    private static float volumeEsfera(float raio) {
        return (4 / 3 * pi * raio * raio * raio);
    }

    private static float volumeCubo(float lado) {
        return (lado * lado * lado);
    }

    private static float volumeParalelepipedo(float comprimento, float largura, float altura) {
        return (comprimento * largura * altura);
    }


    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Calculador de Área!");
        while (true) {
            System.out.println("\nEscolha 1 para calcular a área do círculo\n"
                    + "Escolha 2 para calcular a área do quadrado\n"
                    + "Escolha 3 para calcular a área do retângulo");
            Scanner scanner = new Scanner(System.in);//Crie um objeto Scanner para ler a entrada do usuário
            int escl = Integer.parseInt(scanner.nextLine());//escl = escolha
            if (escl == 1) {
                System.out.println("Digite o raio do círculo: ");
                float raio = Float.parseFloat(scanner.nextLine());
                System.out.println("A área do círculo" + raio + " é " + AreaDoCirculo(raio));
            } else if (escl == 2) {
                System.out.println("Digite o lado do quadrado: ");
                float lado = Float.parseFloat(scanner.nextLine());
                System.out.println("A área do quadrado com lado " + lado + " é " + quadrado(lado));
            } else if (escl == 3) {
                System.out.println("Digite o comprimento do retângulo: ");
                float comprimento = Float.parseFloat(scanner.nextLine());
                System.out.println("Digite a largura do retângulo: ");
                float largura = Float.parseFloat(scanner.nextLine());
                System.out.println("A área do retângulo com comprimento " + comprimento + " e largura " + largura + " é " + retangulo(comprimento, largura));
            } else if (escl == 4) {
                System.out.println("Digite o raio da esfera: ");
                float raio = Float.parseFloat(scanner.nextLine());
                System.out.println("O volume da esfera com raio " + raio + " é " + volumeEsfera(raio));
            } else if (escl == 5) {
                System.out.println("Digite o lado do cubo: ");
                float lado = Float.parseFloat(scanner.nextLine());
                System.out.println("O volume do cubo com lado " + lado + " é " + volumeCubo(lado));
            } else if (escl == 6) {
                System.out.println("Digite o comprimento do paralelepípedo: ");
                float comprimento = Float.parseFloat(scanner.nextLine());
                System.out.println("Digite a largura do paralelepípedo: ");
                float largura = Float.parseFloat(scanner.nextLine());
                System.out.println("Digite a altura do paralelepípedo: ");
                float altura = Float.parseFloat(scanner.nextLine());
                System.out.println("O volume do paralelepípedo com comprimento " + comprimento + ", largura " + largura + " e altura " + altura + " é " + volumeParalelepipedo(comprimento, largura, altura));
            } else {
                System.out.println("Opção inválida. Por favor, escolha 1, 2, 3, 4, 5 ou 6.");
                break;
            }
        }
    }

}
