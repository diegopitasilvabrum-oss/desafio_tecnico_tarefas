
    # Q4 SQL INJECTION

    ## Pergunta
    4. Discuss the techniques you use to prevent SQL injection attacks in web applications. Provide examples of code showing secure implementations, such as using parameterized queries or ORMs. Mention any additional measures you take to secure the database layer.

    ## Resposta
    **Técnicas**:
- Uso de `PreparedStatement` (ver `JdbcExample.java`).
- Uso de ORM (Spring Data JPA, `UserRepository.java`).
- Validação/sanitização de entradas.
- Princípio do menor privilégio no banco.

Essas práticas previnem SQL Injection e aumentam a segurança do sistema.
