<img width="914" height="514" alt="image" src="https://github.com/user-attachments/assets/a99142c8-4bfa-4ec5-8826-4dd5af5b8d87" /># 1. ManagementServices

Sistema de Gestão de Atividades e Serviços em JAVA. A aplicação deverá permitir o cadastro de clientes, funcionários e serviços, o
gerenciamento de solicitações de atendimento e a consulta ao histórico de operações.

---
## 2. Objetivos 
**Aplicados:**
Desenvolver uma aplicação em Java 21 que contemple os principais conceitos de Orientação a Objetos, são eles:

- **Encapsulamento de atributos e métodos.** 
- **Herança entre classes.**
- **Polimorfismo por meio de sobrescrita de métodos.**
- **Utilização de classes abstratas.**
- **Implementação e utilização de interfaces.**
- **Manipulação de estruturas de dados (filas, listas, pilhas ou arrays).**
- **Relacionamento entre objetos.**
- **Organização do código em classes e pacotes.**

## 3. Requisitos Funcionais

1. **Cadastrar cliente**
2. **Cadastrar funcionário**
3. **Registrar solicitação de atendimento**
4. **Realizar próximo atendimento**
5. **Consultar histórico de atendimentos**
6. Desfazer última operação
7. **Consultar fila de atendimento**
8. **Listar clientes cadastrados**
9. **Listar funcionários cadastrados**

### 3.1. Cadastro de Clientes:
**Aplicado:**
O sistema deve permitir o cadastro e consulta de clientes, com os demais atributos:

- Código de identificação
- Nome
- CPF
- Telefone
- E-mail

### 3.2. Cadastro de Funcionários
**Aplicado:**
- Código de identificação
- Nome
- CPF
- Matrícula
- Cargo

### 3.3. Registro de solicitações de atendimento
**Aplicado:**
Os clientes poderão registrar solicitações de atendimento. Cada solicitação deverá possuir:
- Número de identificação
- Cliente solicitante
- Descrição do problema
- Data e hora da solicitação
- Tipo de atendimento
- Status: Pendente / Em andamento / Concluído.

**OBS:** O sistema deverá organizar as solicitações em uma fila, respeitando a ordem de chegada (FIFO – First In, First Out). 

### 3.4. Realização do atendimento
**Aplicado:**
Quando um funcionário iniciar um atendimento, o sistema deve retirar a primeira solicitação da fila e associa-lá ao funcionário responsável.

Ao finalizar o atendimento, o sistema deve atualizar o status para concluído e armazená-lo no histórico.

### 3.5. Histórico de atendimentos
**Aplicado:**
O sistema deve manter uma lista contendo todos os atendimentos realizados, permitindo consultar as seguintes informações:
- Número da solicitação
- Cliente atendido
- Funcionário responsável
- Descrição da solicitação
- Data de realização
- Status

### 3.6. Desfazer última operação
  O sistema deverá implementar um mecanismo para desfazer a última operação realizada. Para isso, deverá utilizar uma estrutura de dados do tipo pilha (LIFO – Last In, First Out). Exemplo: se um atendimento for iniciado indevidamente, o sistema poderá desfazer essa operação, retornando a solicitação à fila de atendimento, desde que a operação ainda possa ser revertida. O aluno deverá definir quais operações poderão ser desfeitas e implementar as regras necessárias para preservar a consistência dos dados. 

---
# 4. Requisitos de orientação a objetos
## 4.1. Classes abstratas e herança
**Aplicado:**
O sistema deverá possuir uma classe abstrata denominada Pessoa, que representará os atributos e comportamentos comuns a clientes e funcionários, ela deve possuir esses atributos e seus get e setters:  

- código 
- nome
- CPF. 

## 4.2. Poliformismo
**Aplicado:**
O sistema deve utilizar polimorfismo para permitir que objetos de diferentes classes sejam tratados por meio de uma referência do tipo `Pessoa`.

## 4.3. Encapsulamento
**Aplicado:**
Todos os atributos das classes deverão ser declarados como privados (`private`). O acesso e a modificação dos atributos deverão ocorrer por meio de métodos apropriados, como getters e setters, respeitando as regras de negócio.
## 4.4. Interfaces
**Aplicadas:**
O sistema deve possuir, no mínimo, duas interfaces. As interfaces devem ser implementadas nas classes apropriadas.
## 4.5 Estrutura de dados
O sistema possui as seguintes estruturas de dados com as aplicações respectivas:

**4.5.1. Fila - Queue:** Organizar as solicitações de atendimento por ordem de chegada.

**4.5.2. Lista - ArrayList:** Armazenar clientes, funcionários e histórico de atendimentos.

Elas irão ser utilizadas com as operações de:
- Inserção
- Remoção
- Consulta
- Percorrimento

## 5. Regras de negócio

O sistema deve seguir essas regras ao fim do desenvolvimento.
1. **Não será permitido cadastrar duas pessoas com o mesmo CPF.**
2. Toda solicitação deverá estar associada a um cliente previamente cadastrado. 
3. **Uma solicitação não poderá ser atendida mais de uma vez.**
4. **Os atendimentos deverão respeitar a ordem de chegada das solicitações.**
5. **Um atendimento deverá possuir um funcionário responsável.**
6. **Somente atendimentos iniciados poderão ser finalizados.**
7. **O histórico deverá preservar os atendimentos concluídos.**
8. **O sistema deverá informar quando a fila estiver vazia.**
9. **O sistema deverá informar quando não existirem clientes ou funcionários cadastrados.**
10. As operações desfeitas deverão respeitar as regras de consistência do sistema
