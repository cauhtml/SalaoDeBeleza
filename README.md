# Salão de Beleza - Sistema de Gerenciamento

Trabalho final de Programação I (Java, Programação Orientada a Objetos).

## Objetivo
Aplicação desktop com interface gráfica (Java Swing) para gerenciar o dia a dia de um salão de beleza:
cadastro de clientes, profissionais e serviços, e agendamento de atendimentos.

## Principais funcionalidades
- **CRUD completo** (cadastrar, consultar, alterar e excluir) de clientes, profissionais, serviços e agendamentos.
- **Agendamentos** com cálculo do horário de término (pela duração do serviço), valor e comissão do profissional.
- **Regras de negócio:**
  - o profissional só pode realizar serviços da sua categoria (cabelo, unhas ou estética);
  - não é permitido agendar dois atendimentos sobrepostos para o mesmo profissional;
  - não é possível excluir cliente, profissional ou serviço que já tenha agendamentos.
- **Validações:** campos obrigatórios, CPF válido (com dígitos verificadores) e sem repetição, telefone com DDD, preço e duração numéricos, data/hora no formato `dd/MM/aaaa HH:mm`.
- Confirmação antes de excluir e mensagens de erro claras ao usuário.
- Os dados ficam **em memória** (listas) e são carregados com alguns exemplos ao iniciar.

## Conceitos de POO aplicados
| Conceito | Onde |
|---|---|
| Classes e objetos | `Cliente`, `Profissional`, `Servico`, `Agendamento` |
| Encapsulamento | atributos privados com getters/setters em todas as classes do pacote `model` |
| Herança | `Cliente` e `Profissional` herdam de `Pessoa`; `Cabeleireiro`, `Manicure` e `Esteticista` herdam de `Profissional` |
| Polimorfismo | `calcularComissao()` tem uma regra diferente em cada especialidade; `PainelCrud` é usado por quatro telas diferentes |
| Classe abstrata / interface | `Pessoa` e `Profissional` (abstratas); interface `Repositorio<T>` |
| Coleções | `ArrayList` dentro de `RepositorioMemoria<T>` |
| Exceções | `ValidacaoException` e `ConflitoAgendamentoException` (próprias), além do tratamento de `NumberFormatException` e `DateTimeParseException` |

## Estrutura do projeto
```
src/salao
├── Main.java
├── model        (entidades)
├── repository   (interface Repositorio e implementação em memória)
├── service      (regras de negócio)
├── exception    (exceções próprias)
├── util         (validações e formatações)
└── view         (telas Swing)
```

## Como executar

**Pelo NetBeans**
1. `File > New Project > Java with Ant > Java Application`, nome `SalaoDeBeleza`, desmarcando *Create Main Class*.
2. Copie a pasta `salao` (de dentro de `src`) para a pasta `src` do projeto criado.
3. Clique com o botão direito no projeto, *Properties > Run*, e defina a Main Class como `salao.Main`.
4. Execute com `F6`.

**Pelo terminal** (JDK 17 ou superior)
```
javac -encoding UTF-8 -d out src/salao/*.java src/salao/*/*.java
java -cp out salao.Main
```

## Autor
Cauã Silveira Martins
