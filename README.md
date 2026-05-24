# Desafio de Conversão e Média Salarial

## Descrição do Projeto

Este projeto em Java implementa uma solução para o desafio de calcular a média dos últimos três salários de um funcionário. O diferencial desta implementação é a flexibilidade oferecida ao usuário, permitindo que os valores monetários sejam inseridos utilizando tanto o ponto (`.`) quanto a vírgula (`,`) como separadores decimais.

O objetivo principal é demonstrar a captura de dados via console, a manipulação de strings para padronização de formatos e a conversão de tipos de dados para a realização de cálculos aritméticos.

## Funcionalidades

O sistema oferece as seguintes funcionalidades:

*   **Entrada Flexível**: Captura três salários via teclado, aceitando diferentes formatos de separadores decimais.
*   **Tratamento de Dados**: Substitui automaticamente vírgulas por pontos para garantir a compatibilidade com o tipo `double`.
*   **Cálculo de Média**: Realiza a soma dos valores convertidos e calcula a média aritmética simples.
*   **Saída Formatada**: Exibe o resultado da média no console.

## Tecnologias Utilizadas

*   **Java**: Linguagem de programação principal.
*   **Scanner**: Utilizado para a leitura da entrada de dados.

## Estrutura do Código

O código está contido na classe `DesafioConversao`, dentro do pacote `desafios`. A lógica segue o fluxo abaixo:

1.  **Captura e Conversão**: Utiliza `entrada.nextLine()` para ler a linha inteira como texto. Imediatamente após a leitura, o método `.replace(",", ".")` é aplicado para padronizar o valor.
2.  **Parsing**: O texto tratado é convertido para o tipo primitivo `double` através de `Double.parseDouble()`.
3.  **Processamento**: Os três valores (`valor1`, `valor2`, `valor3`) são somados e divididos por 3.
4.  **Encerramento**: O recurso `Scanner` é fechado corretamente com `entrada.close()`.
5.  **Exibição**: A média é impressa utilizando `System.out.printf`.

## Como Executar

Para rodar o desafio, você só precisa do **Java (JDK)** instalado:

1. Clone o repositório para a sua máquina local:
    ```bash
    git clone https://github.com/vinioliveira-a/DesafioConversao.git
    ```
2. Abra o terminal na pasta onde está o arquivo `DesafioConversao.java`.
3. Execute o programa:
4.  Digite os três salários quando solicitado (você pode usar `1250,50` ou `1250.50`).
5.  O programa exibirá a média final no console.