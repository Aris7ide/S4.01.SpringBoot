package cat.itacademy.s04.t01.userapi.service;

public class EmailAlreadyExists extends RuntimeException {
    public EmailAlreadyExists(String email) {
        super("This email already exists: " + email);
    }
}
