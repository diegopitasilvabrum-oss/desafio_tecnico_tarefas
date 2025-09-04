
    # Q2 DESIGN PATTERN

    ## Pergunta
    2. Explain how you would use a design pattern to decouple your code from a third-party library that might be replaced in the future. Describe the advantages and limitations of your chosen approach, and provide a small code snippet illustrating its application.

    ## Resposta
    O padrão **Adapter** (ou Facade) é ideal para encapsular bibliotecas externas.

**Vantagens**:
- Isola dependências externas, facilitando testes e manutenção.
- Permite trocar a biblioteca sem impactar o domínio.

**Limitações**:
- Código adicional para manter.

**Exemplo**: `ServicoPagamento`, `PayPalAdapter` e `StripeAdapter` demonstram a troca de fornecedores e pensando altamente na reiliência da aplicação em caso dos fornecedores.
