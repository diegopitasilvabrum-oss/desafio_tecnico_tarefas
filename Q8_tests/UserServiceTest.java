
package Q8_tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    private final UserService service = new InMemoryUserService();

    @Test
    void naoPermitirEmailDuplicado() {
        service.salvar(new Usuario("Diego", "diego@xxxxx.com"));
        assertThrows(EmailDuplicadoException.class,
                () -> service.salvar(new Usuario("Outro", "diego@xxxx.com")));
    }

    // --- mocks simples para exemplo proposta na atividade---
    static class InMemoryUserService implements UserService {
        private final java.util.Set<String> emails = new java.util.HashSet<>();

        public void salvar(Usuario u) {
            if (u.nome() == null || u.nome().isBlank())
                throw new IllegalArgumentException("nome obrigatorio");
            if (u.email() == null || u.email().isBlank())
                throw new IllegalArgumentException("email obrigatorio");
            if (!emails.add(u.email()))
                throw new EmailDuplicadoException();
        }
    }

    interface UserService {
        void salvar(Usuario u);
    }

    record Usuario(String nome, String email) {
    }

    static class EmailDuplicadoException extends RuntimeException {
    }
}
