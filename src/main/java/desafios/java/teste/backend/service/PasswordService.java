package desafios.java.teste.backend.service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    public List<String> validatePass(String pass){
        List<String> failures = new ArrayList<>();

        validadeLength(pass, failures);
        validadeUpercase(pass, failures);
        validadeLowercase(pass, failures);
        validadeNumber(pass, failures);
        validadeSpecialCharacter(pass, failures);
        
        return failures;

    }


    private void validadeLength(String pass, List<String> failures){
        if (pass != null && pass.length() < 8  ){
            failures.add("A senha deve possuir pelo menos 8 caracteres.");
        }
    }
        
    private void validadeUpercase(String pass, List<String> failures) {
        if (!Pattern.matches(".*[A-Z].*", pass)) {
            failures.add("A senha deve possuir pelo menos uma letra maiúscula.");
        }
    }
    private void validadeLowercase(String pass, List<String> failures) {
        if (!Pattern.matches(".*[a-z].*", pass)) {
            failures.add("A senha deve possuir pelo menos uma letra minuscula.");
        }
    }
    
    private void validadeNumber(String pass, List<String> failures) {
        if (!Pattern.matches(".*[0-9].*", pass)) {
            failures.add("A senha deve possuir pelo menos um numerico.");
        }
    }
    private void validadeSpecialCharacter(String pass, List<String> failures) {
        if (!Pattern.matches(".*[\\W].*", pass)) {
            failures.add("A senha deve possuir pelo menos um caractere especial.");
        }
    }
}
