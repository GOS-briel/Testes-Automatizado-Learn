# Testes Automatizados com JUnit

Exercícios de testes unitários em Java: escrevo as regras de negócio e os testes que garantem que elas funcionam.

> Projeto de estudo do curso **Back End Java da Ada Tech em parceria com o Mercado Livre**.

## O que é testado

| Classe | Regra | Testes |
|---|---|---|
| `Bonus` | Calcula o bônus de um vendedor pela quantidade de vitaminas e xaropes vendidos (0%, 5% ou 10%) | `BonusTest`: um teste para cada faixa |
| `Carro` | Liga, desliga, acelera e freia, controlando a velocidade atual | `CarroTest` |
| `Pessoa` | Valida um CPF | `TestCPF`: caso válido e caso de falha |

## Conceitos praticados

- Estrutura de testes com JUnit (`@Test`, asserções)
- Um teste por cenário, incluindo o caminho de erro, não só o de sucesso
- Nomes de teste que descrevem o comportamento (`deveReceber10PorcentoDeBonus`)
- Projeto Maven com separação `src/main` × `src/test`

## Como executar

```bash
mvn test
```
