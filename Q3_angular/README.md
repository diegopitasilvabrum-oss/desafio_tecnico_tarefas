
    # Q3 ANGULAR

    ## Pergunta
    3. Describe your experience with Angular, including its core features and use cases. Provide an example of a practical application where you used Angular and include a code snippet demonstrating a key feature, such as component communication, data binding, or service integration.

    ## Resposta
    O Angular é baseado em **componentes**, com data binding, injeção de dependência e RxJS.

**Exemplo prático**: comunicação entre componentes via `MensagemService` usando `BehaviorSubject`.
- `SenderComponent` envia mensagens.
- `ReceiverComponent` assina e exibe.

Arquivos: `mensagem.service.ts`, `sender.component.ts`, `receiver.component.ts`.
