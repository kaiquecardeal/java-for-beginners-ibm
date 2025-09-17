import java.util.Scanner;

//Classe Estudante implementando Cloneable Interface
class Student implements Cloneable {

    //Campos
    private String nome;
    private int idade;
    private String curso;

    //Construtor
    public Student(String nome, int idade, String curso) throws StudentUnderAgeException {
        //Validação de nome usando matches
        if (nome.matches("^[a-zA-Z' -]+$") == false ){
            thorw new StudentValidNameException("Nome inválido! Apenas letras, espaços, hífens e apóstrofos são permitidos.");
        }
        this.nome = nome;
        //Validação de idade
        if (idade < 18) {
            throw new StudentUnderAgeException("Estudante menor de idade não permitido");
        }
        this.idade = idade;
        this.curso = curso;
    }

    //Metodos Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    //Método Override toString() para representação do objeto
    @Override
    public String toString() {
        return "Estudante [nome =" + nome + "\n idade = " + idade + "\n curso = " + curso + "]";
    }

    //Método Override clone() para suporte de clonagem
    @Override
    public Student clone() throws CloneNotSupportedException {
        //Chama o método clone() da classe Object
        return (Student) super.clone();
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        //Criando Scanner para entrada de dados
        Scanner scanner = new Scanner(System.in);
        /*try {
            //Criando objeto estudante
            Student student1 = new Student("Eduarda", 24, "Biologia");

            //Clonando o objeto estudante
            Student student2 = student1.clone();

            //Imprimindo o objeto original e o clonado
            System.out.println("Original: " + student1);
            System.out.println("Clonado: " + student2);

            //Modificando o objeto clonado
            student2.setNome("Kaique");
            student2.setIdade(28);
            student2.setCurso("Análise e Desenvolvimento de Sistemas");

            //Imprimindo o objeto original e o modificado
            System.out.println("Após modificação:");
            System.out.println("Original: " + student1);
            System.out.println("Modificado: " + student2);
        } catch (CloneNotSupportedException e) {
            System.out.println("Clonagem não suportada!");
        }*/

        try {
            System.out.println("Digite o nome do estudante:");
            String nome = scanner.nextLine();
            System.out.println("Digite o idade do estudante:");
            int idade = Integer.parseInt(scanner.nextLine());
            System.out.println("Digite o curso do estudante:");
            String curso = scanner.nextLine();

            //Criando objeto estudante
            Student student1 = new Student(nome, idade, curso);
            Student student2 = student1.clone();
            System.out.println("Estudante: " + student1 + " criado com sucesso!");
            System.out.println("Estudante: " + student2 + " clonado com sucesso!");
        } catch (CloneNotSupportedException cnse) {
            System.out.println("Clonagem não suportada!");
        } catch (StudentUnderAgeException suae) {
            System.out.println(suae.getMessage());
        } catch (NumberFormatException nfe) {
            System.out.println("Idade inválida! Por favor, insira um número inteiro.");
        }
    }
}