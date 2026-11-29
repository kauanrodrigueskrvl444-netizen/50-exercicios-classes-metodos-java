# 50 exercícios de Classes e Métodos em Java

Lista de 50 exercícios de orientação a objetos da disciplina Programação em Java, no padrão pedido:
classes principais no pacote `dominio` e classes de teste com `main` no pacote `test`. O `static` fica só no `main`.

**Aluno:** Kauã Rodrigues Zeferino

| Parte | Exercícios | Onde |
|---|---|---|
| 1. Classes, atributos e objetos | 1 a 10 | `dominio` (Estudante, Professor, Carro, Produto, Livro, Celular, ContaBancaria, Animal, Filme, Aluno) e os testes `...Test01` |
| 2. Métodos com `return` | 11 a 20 | métodos em Aluno, Produto, Carro, ContaBancaria, Livro, Filme e Celular; testes `Ex11` a `Ex20` |
| 3. Métodos com parâmetro | 21 a 30 | Produto, Carro (com `velocidadeAtual`), Pessoa, ContaBancaria, Funcionario, Termometro; testes `Ex21` a `Ex30` |
| 4. Métodos `void` | 31 a 40 | ImpressoraEstudante, ImpressoraCarro, ImpressoraProduto e métodos void de Aluno, Carro e ContaBancaria; testes `Ex31` a `Ex40` |
| 5. Tipo de referência como parâmetro | 41 a 50 | CadastroEstudante, CadastroCarro, CadastroProduto, ComparadorAluno, ComparadorProduto, Banco, Oficina, Promocao, Secretaria; testes `Ex41` a `Ex50` |

Os atributos da classe Aluno se chamam `nota01` e `nota02`. Cada método novo tem um comentário com o número do
exercício.

## Como executar

**IntelliJ IDEA:** File > Open e escolha esta pasta. Abra uma classe do pacote `test` e clique no play verde ao lado do
`main`.

**Terminal:**

```
javac -encoding UTF-8 -d out src/dominio/*.java src/test/*.java
java -cp out test.Ex50SistemaCompletoTest
```
