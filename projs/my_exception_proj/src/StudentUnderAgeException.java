//Exception Customizada para estudantes menores de idade
public class StudentUnderAgeException extends Exception {
    public StudentUnderAgeException(String message) {
        super(message);
    }
}