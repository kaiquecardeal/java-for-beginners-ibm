public class DataTypes{
    public static void main(String s[]){
        //1 byte varia entre -128 a 127
        //usado para arquivos em formatos binarios
        byte b = 125;
        System.out.println("Byte value " + b);

        //short varia entre -32.768 a 32.767
        //usado para arquivos em formatos binarios
        //usado pontos em jogos, leitor de sensores, etc...,

        short points = 3000;
        System.out.println("Points scored as 'short' value " + points);

        //int varia entre -2^31 a 2^31-1
        //usado para contadores, loops, etc...
        //usado em operações matematica.


        int population = 4358000;
        System.out.println("Population as 'int' value " + population);

        //long varia entre -2^63 a 2^63-1
        //usado para contadores grandes, operações matematicas grandes, etc...
        long age_in_milliseconds = 788923800000L;
        System.out.println("Age in milliseconds as 'long' value " + age_in_milliseconds);

        //char é usado para representar um unico caractere
        // adequado para armazenar um caracter por vez
        // usado mais para grupos de arrays
        char keyboard_input = 'a';
        System.out.println("Keyboard input is " + keyboard_input);

        //boolean é usado para representar valores verdadeiros ou falsos
        //adequado para qualquer situação que exija uma decisão binária
        boolean isLabCompleted = false;
        System.out.println("The lab is completed " +isLabCompleted);

        //float é usado para numeros com decimais, com precisão de até 7 digitos
        //adequado para representar dinheiro, medidas, volumes, etc...
        float house_value = 40000000.58f;
        System.out.println("The value of the house is $"+house_value);

        //double é usado para numeros com decimais, com precisão de até 15 digitos
        //adequado para representar estatisticas, calculos cientificios, etc
        double pi = 3.141592653589;
        System.out.println("The value of pi is "+pi);

    }
}