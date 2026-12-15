# Força Livre Manager

Sistema para auxiliar o box de treinamento funcional **Força Livre** a controlar alunos, planos, aulas, reservas e presença.

Projeto desenvolvido por Edson Mendes e Igor Santos na disciplina Linguagem de Programação Orientada a Objetos.

## Diagrama de classes

```mermaid
classDiagram
    class Menu {
        +run() void
    }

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

    class Sala {
        -int id
        -String nome
        +Sala(id, nome)
        +getId() int
        +getNome() String
    }

    class CSV {
        <<interface>>
        +toCsv() String
    }

    class Sistema {
        +listarReservas() List
        +buscarPlano() Plano
        +buscarModalidade() Modalidade
        +buscarInstrutor() Instrutor
    }

    class PlanoService {
        +cadastrarPlano(Plano plano) void
        +listarPlanos() List
        +buscarPlano(int id) Plano
        -carregarPlanos() List
    }

    class AlunoService {
        +cadastrarAluno(Aluno aluno) void
        +listarAlunos() List
        +buscarAluno(int id) Aluno
        +listarAlunosVencidos() List
        +listarAlunosAtivos() List
        +atualizarPlano(Aluno aluno, Plano plano) void
        -carregarAlunos() List
    }

    class InstrutorService {
      +cadastrarInstrutor(Instrutor instrutor) void
      +listarInstrutores() List
      +buscarInstrutor(int id) Instrutor
      -carregarInstrutores() List
    }

    class AulaService {
      +cadastrarAula(Aula aula) void
      +buscarAula(int id) Aula
      +listarAulas() List
      +listarAulasDisponiveis() List
      +listarAulasParaConcluir() List
      +listarPorModalidade() List
      +listarAulasConcluidas() List
      +listarProximasAulas() List
      +atualizarAulas() void
      -carregarAulas() List
    }

    class ModalidadeService {
      +cadastrarModalidade(Modalidade modalidade) void
      +listarModalidades() List
      +buscarModalidade(int id) Modalidade
      -carregarModalidades() List
    }

    class ReservaService {
      +cadastrarReserva(Reserva reserva) void
      +listarReservas() List
      +listarPorAluno(Aluno aluno) List
      +contarVagas() long
      +contarReservas() long
      +contarPresentes() long
      +buscarReserva(int id) Reserva
      +atualizarReservas() void
      -carregarReservas() List
    }

    class SalaService {
      +cadastrarSala(Sala sala) void
      +listarSalas() List
      +buscarSala(int id) Sala
      -carregarSalas() List
    }

    Pessoa <|-- Aluno
    Pessoa <|-- Instrutor
    Aluno "*" -- "1" Plano
    Reserva "*" -- "1" Aluno
    Reserva "*" -- "1" Aula
    Aula "*" -- "1" Modalidade
    Aula "*" -- "1" Instrutor
    Aluno --|> CSV
    Instrutor --|> CSV
    Aula --|> CSV
    Modalidade --|> CSV
    Reserva --|> CSV
    Sala --|> CSV
    AlunoService o-- Aluno
    InstrutorService o-- Instrutor
    PlanoService o-- Plano
    AulaService o-- Aula
    ModalidadeService o-- Modalidade
    ReservaService o-- Reserva
    SalaService o-- Sala
    Menu *-- Sistema
    Sistema *-- AlunoService
    Sistema *-- InstrutorService
    Sistema *-- PlanoService
    Sistema *-- AulaService
    Sistema *-- ModalidadeService
    Sistema *-- ReservaService
    Sistema *-- SalaService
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

### Listar Planos
- Lista os planos que a Força Bruta oferece.

### Listar Alunos
- Lista TODOS os alunos da Força Bruta, com plano ATIVO ou VENCIDO

### Listar Alunos com plano ativo
- Lista os alunos com plano ATIVO

### Listar Alunos com plano vencido
- Lista os alunos com plano VENCIDO

### Renovar Plano
- Renova o plano de um aluno, substituindo o anterior.

### Relatório de reservas por aluno
- Informa para cada aluno quantas reservas ele possui, quantas reservas são de aulas já concluídas, quantidade de faltas, e reservas ativas (aulas que ainda vão acontecer).

### Listar Modalidades
- Lista as modalidades disponíveis na Força Bruta.

### Relatório de aulas por modalidade
- Para cada modalidade apresenta as aulas já ocorreram, e informa a quantidade de reservas e a quantidade de alunos presentes.
- Para cada modalidade apresenta as aulas agendadas, e informa o número de reservas feitas até o momento.

### Listar Instrutores
- Lista todos os instrutores que atuam na Força Bruta.

### Lista salas
- Lista todas as salas que o ambiente da Força Bruta possui.

### Listar Aulas
- Lista TODAS as aulas (CONCLUÍDAS ou AGENDADAS).

### Relatório aulas concluídas
- Apresenta informações das aulas concluídas, como capacidade, reservas feitas, e faltas.

### Listar reservas
- Lista todas as reservas.