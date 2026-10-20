# Algoritmos de ordenação em Java

Exercícios de fundamentos de programação e ordenação de vetores. Cada classe possui um `main` que gera números, mostra a entrada e imprime o resultado após a ordenação.

## Implementações

| Classe | Conteúdo |
|---|---|
| `BubbleSort` | Ordenação por comparações e trocas; a implementação compara cada posição às seguintes |
| `InsertionSort` | Inserção de cada elemento na região já ordenada |
| `SelectionSort` | Seleção do menor elemento restante |
| `ShellSort` | Ordenação com intervalos decrescentes |

Os arquivos estão em `src/EstruturaDeDados`. O objetivo é estudar implementação e comportamento, sem alegar benchmark ou complexidade medida.

## Executar

Com um JDK e `javac` no PATH, a partir da raiz:

```sh
javac -d out src/EstruturaDeDados/*.java
java -cp out EstruturaDeDados.InsertionSort
```

Troque `InsertionSort` pelo nome de outra classe para executar seu exemplo. Não há dependências externas, Maven ou Gradle.

## Limites e evolução

Os exemplos usam entradas aleatórias e não contêm suíte automatizada. Uma evolução útil é adicionar testes determinísticos para vetores vazios, repetidos, já ordenados e em ordem inversa, além de comparar cada resultado com `Arrays.sort`. Nenhum benchmark ou teste foi executado nesta revisão documental.
