# ManagementServices
Sistema de Gestão de Atividades e Serviços em JAVA. A aplicação deverá permitir o cadastro de clientes, funcionários e serviços, o
gerenciamento de solicitações de atendimento e a consulta ao histórico de operações.
---
# Checklist Geral

## Estrutura e Organização
- [ ] Projeto organizado em pacotes
- [ ] Classes com responsabilidades bem definidas
- [ ] Código comentado e legível

## Conceitos de POO
- [ ] Classe abstrata `Pessoa` implementada
- [ ] Classes `Cliente` e `Funcionario` extends `Pessoa`
- [ ] Método abstrato `apresentarDados()` implementado
- [ ] Polimorfismo aplicado com referência `Pessoa`
- [ ] Encapsulamento com atributos `private`
- [ ] Getters e setters implementados
- [ ] Interface `Atendivel` criada e implementada
- [ ] Interface `Gerenciavel<T>` criada e implementada
- [ ] 
## Estruturas de Dados
- [ ] Fila (Queue) para solicitações FIFO
- [ ] Lista (ArrayList) para clientes, funcionários e histórico
- [ ] Pilha (Stack/Deque) para operações desfazíveis
- [ ] (Opcional) Array para dados fixos

## Funcionalidades
- [ ] Menu principal com 9 opções
- [ ] Cadastro de clientes com validação
- [ ] Cadastro de funcionários com validação
- [ ] Registro de solicitações com validação
- [ ] Realização de atendimento (iniciar/finalizar)
- [ ] Consulta ao histórico de atendimentos
- [ ] Desfazer última operação
- [ ] Consulta à fila de atendimento
- [ ] Listagem de clientes
- [ ] Listagem de funcionários

## Regras de Negócio
- [ ] CPF único (sem duplicatas)
- [ ] Solicitação vinculada a cliente cadastrado
- [ ] Solicitação não atendida mais de uma vez
- [ ] Ordem de chegada respeitada (FIFO)
- [ ] Funcionário responsável obrigatório
- [ ] Apenas atendimentos iniciados podem ser finalizados
- [ ] Histórico preserva atendimentos concluídos
- [ ] Mensagem quando fila vazia
- [ ] Mensagem quando não há clientes/funcionários
- [ ] Consistência nas operações desfeitas

## Tratamento de Erros
- [ ] Tratamento de exceções
- [ ] Validação de entradas
- [ ] Mensagens de erro claras

## Extras (Opcional)
- [ ] Banco de dados (JDBC)
- [ ] Interface gráfica (Java Swing)