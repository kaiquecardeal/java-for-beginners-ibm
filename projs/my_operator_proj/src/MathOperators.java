public class MathOperators {
    public static void main(String[] args) {
        int n1 = 20;
        int n2 = 10;

        System.out.println("Operadores matemáticos com os números " + n1 + " e " + n2);

        //Adição
        System.out.println("Adição: Operador + " + (n1 + n2));

        //Subtração
        System.out.println("Subtração: Operador - " + (n1 - n2));

        //Multiplicação
        System.out.println("Multiplicação: Operador * " + (n1 * n2));

        //Divisão
        System.out.println("Divisão: Operador / " + (n1 / n2));

        //Modulo (Resto da divisão)
        System.out.println("Modulo: Operador % " + (n1 % n2));

        // Use double para mais precisão na divisão
        double n3 = 20.0;
        double n4 = 7.0;
        System.out.println("Divisão precisa: " + (n3 / n4));
    }
}