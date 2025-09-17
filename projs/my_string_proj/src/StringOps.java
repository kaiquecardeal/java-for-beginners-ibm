public class StringOps {
    public static void main(String[] args) {
        /*(PAG. 1) CRIANDO STRINGS
         1ª forma - Literal
         2ª forma - Usando o operador new

        String s1 = "Hello, World!"; //forma literal
        System.out.println(s1);
        String s2 = new String("Hello, World!"); //forma usando o operador new
        System.out.println(s2);

        (PAG. 1)*/

        //(PAG. 2) COMPARANDO STRINGS

        /*String s1 = "Hello, World!";
        System.out.println(s1);
        String s2 = new String("Hello, World!");
        System.out.println(s2);
        String s3 = "Hello, World!";

        System.out.println("Comparando s1 e s2 " + (s1 == s2)); //compara os endereços de memória

        System.out.println("Comparando s2 e s3 " + (s2 == s3));

        System.out.println("Comparando s1 e s3 " + (s1 == s3));*/
        //(PAG. 2)

        //(PAG. 3) CONVERTENDO STRINGS PARA ARRAYS

        /*String s1 = "A raposa marrom rápida pula sobre o cachorro preguiçoso";

        System.out.println(s1.length());//tamanho da string

        char[] strAsArr = s1.toCharArray();//converte a string em um array de caracteres
        System.out.println(strAsArr.length);//tamanho do array de caracteres

        System.out.println(strAsArr);//imprime o array de caracteres

        System.out.println("Primeiro caractere: " + strAsArr[0]);//primeiro caractere do array de caracteres
        System.out.println("Último caractere: " + strAsArr[strAsArr.length - 1]);//último caractere do array de caracteres

        System.out.println("Índice do primeiro espaço: " + s1.indexOf('A'));//índice do primeiro espaço
        System.out.println("Índice do último espaço: " + s1.lastIndexOf('o'));//índice do último espaço*/

        //(PAG. 3)

        //(PAG. 4) COMPARANDO STRINGS UTILIZANDO EQUALS

        /*String s1 = "Kaique";
        String s2 = new String("Kaique");
        String s3 = "KAIQUE";

        System.out.println("Comparando s1 e s2 " + s1.equals(s2)); //compara o conteúdo das strings
        System.out.println("Comparando s1 e s3 " + s1.equals(s3));
        System.out.println("Comparando igualdade ignorando maiúsculas e minúsculas " + s1.equalsIgnoreCase(s3));//ignora maiúsculas e minúsculas

        System.out.println("s1 em minúsculas: " + s1.toLowerCase());//converte a string para minúsculas
        System.out.println("s3 em minúsculas: " + s3.toLowerCase());//converte a string para maiúsculas

        System.out.println("s1 e s3 comparando igualdade minisculas: " + s1.toLowerCase().equals((s3.toLowerCase())));//converte as duas strings para minúsculas e compara


        System.out.println("s1 em maiúsculas: " + s1.toUpperCase());
        System.out.println("s3 em minúsculas: " + s3.toLowerCase());

        String s4 = "3DU4RD4";
        System.out.println("s4 em minúsculas: " + s4.toLowerCase());//converte a string para minúsculas


        String regexStr = "^K.*";
        System.out.println("s1 matches regex: " + s1.matches(regexStr));//verifica se a string corresponde à expressão regular
        System.out.println("s3 matches regex: " + s3.matches(regexStr));

        String s5 = "       KAIQUE      ";
        System.out.println("Comparando igualdade entre s3 e s5: " + s3.equals(s5));
        s5 = s5.strip();//remove espaços em branco do início e do fim da string
        System.out.println("Comparando igualdade entre s3 e s5 após usar strip: " + s3.equals(s5));*/

        //(PAG. 4)

        //(PAG. 5)CONCATENANDO STRINGS E SUBSTRING

        String s1 = "Kaique";
        String s2 = "ES";

        s1 = s1.concat(s2);//concatena as duas strings
        System.out.println("s1 " + s1);

        System.out.println("s1.substring(0,4): " + s1.substring(0, 4));//extrai uma substring da string
        System.out.println("s1.substring(4): " + s1.substring(4));//extrai uma substring da string a partir do índice 4 até o final

        //(PAG. 5)

        //EXERCÍCIOS

        String ex1 = "Arvore Bordo";
        String ex2 = "Arvore Bordo";

        System.out.println("Exercício 1: " + (ex1 == ex2));//true - compara os endereços de memória

        String ex3 = new String("Arvore Bordo");

        System.out.println("Exercício 2: " + (ex1 == ex3));//false - compara os endereços de memória
        System.out.println("Exercício 3: " + ex1.equals(ex3));//true - compara o conteúdo das strings

        String ex4 = ex1.substring(0, 6);
        String ex5 = ex1.substring(6);

        System.out.println("ex1.substring(0,6): " + ex4);
        System.out.println("ex1.substring(8): " + ex5);

        ex1 = ex4.concat(" ").concat(ex5);

        System.out.println("ex1 após concatenar: " + ex1);
        System.out.println("ex1 após concatenar em minúsculas: " + ex1.toLowerCase());
        System.out.println("ex1 após concatenar em maiúsculas: " + ex1.toUpperCase());

        //EXERCÍCIOS
    }
}