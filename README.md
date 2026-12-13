# Força Livre Manager

Sistema para auxiliar o box de treinamento funcional **Força Livre** a controlar alunos, planos, aulas, reservas e presença.

Projeto desenvolvido por Edson Mendes e Igor Santos na disciplina Linguagem de Programação Orientada a Objetos.

## Diagrama de classes

```mermaid
classDiagram
    class Pessoa {
        -String nome
        -int id
        
        +Pessoa(nome, id)
        +getID() int
        +getNome() String
    }   
    
    class Aluno {
        +Aluno(id, nome, plano)
        +getPlano() Plano
        +setPlano(Plano plano) void
    }

    class Instrutor {
        +Instrutor(nome, id)
    }

    class Plano {
        -int id
        -String nome
        -int duracao
        
        +Plano(id, nome, duracao)
        +getId() int
        +getNome() String
        +getDuracao() int
    }

    class Aula {
        -int id
        -int capacidade
        -LocalDateTime horario
        -int duracaoHoras

        +Aula(id, modalidade, instrutor, horario, capacidade)
        +getId() int
        +getCapacidade() int
        +getHorario() LocalDateTime
        +getModalidade() Modalidade
        +getInstrutor() Instrutor
        +getDuracaoHoras() int
        +getHorarioFim() LocalDateTime
        +toCsv() String
    }

    class Reserva {
        -int id
        -boolean presente
        
        +Reserva(id, aluno, aula)
        +getId() int
        +getPresente() int
        +getAluno() Aluno
        +getAula() Aula
        +registrarPresenca() void
    }

    class Modalidade {
        -int id
        -String nome
        -String descricao
        
        +Modalidade(id, nome, descricao)
        +getId() int
        +getNome() String
        +getDescricao() String
    }
    
    class Gerenciavel {
        <<interface>>
        
        +cadAluno(Aluno aluno) void
        +cadPlano(Plano plano) void
        +cadModalidade(Modalidade modalidade) void
        +cadInstrutor(Instrutor instrutor) void
        +cadAula(Aula aula) void
        +listarAlunos() List<Aluno> 
        +listarPlanos() List<Plano> 
        +listarModalidades() List<Modalidade> 
        +listarInstrutores() List<Instrutor> 
        +listarAulas()  List<Aula>
    }
    
    class Sistema {
        +listarReservas() List
        +buscarPlano() Plano
        +buscarModalidade() Modalidade
        +buscarInstrutor() Instrutor
    }
    
    Pessoa <|-- Aluno
    Pessoa <|-- Instrutor
    Aluno "*" -- "1" Plano
    Reserva "*" -- "1" Aluno
    Reserva "*" -- "1" Aula
    Aula "*" -- "1" Modalidade
    Aula "*" -- "1" Instrutor
    Sistema --|> Gerenciavel
    Sistema "1..1" -- "*" Aluno 
    Sistema "1..1" -- "*" Instrutor
    Sistema "1..1" -- "*" Plano
    Sistema "1..1" -- "*" Aula
    Sistema "1..1" -- "*" Modalidade
    Sistema "1..1" -- "*" Reserva
```

## Entidades

### Plano
Representa um plano oferecido pela Força Bruta.

### Pessoa
Representa um pessoa com relação com a Força Livre, podendo ser Aluno ou Instrutor.

### Aluno
Representa um cliente que frequenta o Box Força Livre.  

Aluno herda de Pessoa, todo aluno possui um Plano (associação), todo aluno possui um Contrato (composição).

### Contrato
Representa uma contratação de plano pelo aluno, contém plano e data início.

### Modalidade
Representa uma atividade que é oferecida na Força Livre (Ex: Spinning, GAP, HIIT).

### Instrutor
Representa um professor(a) do Box Força Livre, ele(a) quem lidera e apresenta uma Aula.

### Sala
Representa um espaço no local da Força Livre onde ocorrem as aulas

### Aula
Atividade marcada em horário específico de uma modalidade e é lecionada por um instrutor.

Aula possui associação com Modalidade, Instrutor e Sala

### Reserva
Modo de um aluno guardar uma vaga em uma aula.

Reserva possui associação com Aluno e Aula.

## Funcionalidades

### Cadastro de plano
- Cadastro de plano informando:
  - Nome do plano
  - Duração em dias do plano
- Validações
  - Nome do plano NÃO deve ser null
  - Nome do plano NÃO deve estar em branco
  - Duração em dias deve ser maior que zero

### Cadastro de aluno
- Cadastro de aluno informando:
  - ID do plano
  - Nome do aluno
- Validações
  - Plano NÃO deve ser null
  - Nome do aluno NÃO deve ser null
  - Nome do aluno NÃO deve estar em branco
  - Data de início é a data de cadastro

### Cadastro de modalidade
- Cadastro de modalidade informando:
  - Nome da modalidade
  - Descrição da modalidade
- Validações
  - Nome da modalidade NÃO deve ser null
  - Nome da modalidade NÃO deve estar em branco
  - Descrição da modalidade NÃO deve ser null
  - Descrição da modalidade NÃO deve estar em branco

### Cadastro de Instrutor
- Cadastro de instrutor informando:
  - Nome do instrutor
- Validações
  - Nome do instrutor NÃO deve ser null
  - Nome do instrutor NÃO deve estar em branco

### Cadastro de sala
- Cadastro de sala informando
  - Nome da sala
- Validações
  - Nome da sala NÃO deve ser null
  - Nome da sala NÃO deve estar em branco

### Cadastro de aula
- Cadastra uma aula informando: 
  - ID da modalidade 
  - ID do instrutor
  - ID da sala
  - horário 
  - duração em horas
  - capacidade
- Validações
  - Modalidade NÃO deve ser null
  - Instrutor NÃO deve ser null
  - Sala NÃO deve ser null
  - Horário NÃO deve ser anterior ao horário atual
  - Duração em horas deve ser positiva
  - Capacidade deve ser positiva
  - A sala NÃO deve estar com aula marcada no mesmo horário
  - O instrutor NÃO deve ter outra aula no mesmo horário
  - O horário de início PODE ser igual ao horário de fim de outra aula.
  - O horário de fim PODE ser igual ao horário de início de outra aula.

### Cadastro de reserva
- Cadastra uma reserva em uma aula informando: 
  - ID da aula
  - ID do aluno
- Validações
  - Aula NÃO deve ser null
  - Aluno NÃO deve ser null
  - O plano do aluno deve estar ativo
  - Aluno NÃO deve possuir reserva no mesmo horário
  - A aula NÃO deve estar concluída
  - Aula deve possuir vaga

### Concluir aula
- Concluir uma aula informando:
  - ID da aula
  - Aluno por aluno se estão/estavam presentes na aula
- Validações
  - Aula deve estar disponível para conclusão
    - Aula com horário de início INFERIOR ao horário atual estará disponível para conclusão
