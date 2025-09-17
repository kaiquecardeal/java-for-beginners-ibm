//Criando Exception personalizada para nome inválido
public class StudentValidNameException extends Exception {
    public StudentValidNameException(String message) {
        super(message);
    }
}