
    # Q1 EQUALS

    ## Pergunta
    1. Provide an example scenario where overriding the equals() method is necessary in Java. Explain the key considerations when implementing this method, such as ensuring it aligns with the hashCode() method. Include code examples if possible.

    ## Resposta
    Um cenário clássico é comparar entidades de negócio por atributos (ex.: CPF em um cliente).

**Considerações chave**:
- Respeitar o contrato de `equals`: reflexivo, simétrico, transitivo, consistente e `x.equals(null) == false`.
- Garantir alinhamento com `hashCode`: objetos iguais **devem** ter o mesmo hash.
- Evitar usar campos mutáveis como identidade.

**Exemplo de código** está em `Cliente.java`.
