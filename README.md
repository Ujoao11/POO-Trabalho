# NEXAR — Armazém de Materiais Elétricos

> *O único lugar que seus cabos não dão nó.*

Projeto em grupo da disciplina de **Programação Orientada a Objetos** (UFG).
O NEXAR simula a gestão de um **armazém que aluga espaço** para clientes guardarem os **seus próprios materiais elétricos**: o armazém cobra pelo espaço, e os itens continuam sendo do cliente.

## Integrantes

- João Gabriel Souza Ribeiro
- João Pedro Oliveira Silva
- Joshua Brandão de Meireles
- Rafael Louro Ortiz

## Como funciona

1. O armazém possui **espaços** com capacidade (m³) e preço mensal.
2. O **cliente** é cadastrado e, se estiver regular e sem pendências financeiras, pode **alugar um espaço** por N meses.
3. Dentro do espaço alugado o cliente **guarda e retira itens** (cabos, equipamentos, iluminação, etc.). Cada item ocupa um volume, e o espaço recusa o que não couber.
4. Ao **encerrar o aluguel**, os itens são devolvidos ao cliente e o espaço fica disponível de novo.

## Funcionalidades (menu no console)

| Opção | Ação |
|------:|------|
| 1 | Cadastrar cliente |
| 2 | Ver situação de um cliente (contato, status, total cobrado, aluguéis e itens) |
| 3 | Listar espaços do armazém |
| 4 | Cadastrar novo espaço |
| 5 | Alugar espaço |
| 6 | Guardar item em espaço alugado |
| 7 | Retirar item de um espaço |
| 8 | Listar itens de um espaço |
| 9 | Encerrar aluguel |
| 0 | Sair |

Os dados ficam apenas em memória durante a execução (sem banco de dados). O sistema já inicia com 3 espaços: `S01` (2,0 m³), `S02` (1,0 m³) e `S03` (0,3 m³).

## Estrutura do projeto

```
nexar-armazem/
├── src/nexar/
│   ├── Main.java                  # ponto de entrada
│   ├── excecoes/                  # exceções próprias do domínio
│   ├── fabrica/ItemFactory.java   # padrão Simple Factory
│   ├── modelo/                    # classes do domínio
│   └── ui/Menu.java               # menu e leitura de dados pelo console
├── docs/diagrama-classes.puml     # diagrama de classes (PlantUML)
└── README.md
```

## Como executar

Requisito: **JDK 11 ou superior**.

Linux / macOS:

```bash
javac -d out $(find src -name "*.java")
java -cp out nexar.Main
```

Windows (Prompt de Comando):

```bat
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out nexar.Main
```

Também dá para abrir a pasta numa IDE (IntelliJ, VS Code, Eclipse) e executar `nexar.Main`.

## Conceitos de POO aplicados

| Conceito | Onde aparece |
|----------|--------------|
| Classe abstrata | `Item` |
| Herança | `Equipamento`, `Iluminacao`, `ProtecaoComando`, `Cabos`, `Passagem` e `Acabamento` herdam de `Item` |
| Polimorfismo | `exibirDetalhes()` é chamado em `Item` e cada subclasse mostra seus próprios atributos |
| Interface | `Alugar`, implementada por `Cliente` (regras para poder alugar) |
| Encapsulamento e construtores | atributos privados/protegidos com getters e construtores que inicializam os objetos |
| Associação | `Item → Cliente` (dono do item) e `Aluguel → Cliente / Espaco` |
| Agregação | `Espaco ◇ Item`: os itens são do cliente e existem independentemente do espaço |
| Composição | `Estoque ◆ Espaco` e `Estoque ◆ Aluguel`: criados pelo armazém e só existem dentro dele |
| Padrão de projeto | **Simple Factory** em `ItemFactory`, que centraliza a criação dos itens |
| Exceções próprias | `ClienteNaoAutorizadoException`, `EspacoInsuficienteException`, `ItemNaoEncontradoException`, `ItemDuplicadoException` |
| Eventos / interações | menu numérico que altera o estado do sistema (alugar, guardar, retirar, encerrar) |
| UML | `docs/diagrama-classes.puml` |

## Diagrama de classes

O diagrama está em [`docs/diagrama-classes.puml`](docs/diagrama-classes.puml). Para visualizar, cole o conteúdo em <https://www.plantuml.com/plantuml> ou use a extensão PlantUML do VS Code/IntelliJ.

## Exemplo rápido para testar as exceções

- Cadastre um cliente com **pendências financeiras = s** e tente alugar um espaço → `ClienteNaoAutorizadoException`.
- Alugue o `S03` (0,3 m³) e tente guardar um item de 0,5 m³ → `EspacoInsuficienteException`.
- Guarde dois itens com o mesmo ID no mesmo espaço → `ItemDuplicadoException`.
- Tente retirar um ID que não existe → `ItemNaoEncontradoException`.
