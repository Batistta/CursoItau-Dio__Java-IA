# Exercícios de Programação em Java

## 1. Fundamentos

### 1.1. Apresentação
Crie um programa que solicite ao usuário seu nome e ano de nascimento. Em seguida, exiba uma mensagem de saudação contendo seu nome e sua idade.

### 1.2. Área do quadrado
Crie um programa que solicite o tamanho do lado de um quadrado e calcule sua área.

**Fórmula:** lado × lado.

### 1.3. Área do retângulo
Crie um programa que solicite a base e a altura de um retângulo e calcule sua área.

**Fórmula:** base × altura.

### 1.4. Diferença de idade
Crie um programa que solicite o nome e a idade de duas pessoas. Em seguida, exiba o nome de cada pessoa e a diferença entre suas idades.

---

## 2. Estruturas de Controle

### 2.1. Tabuada
Crie um programa que solicite um número ao usuário e exiba sua tabuada de 1 a 10.

### 2.2. Calculadora de IMC
Crie um programa que solicite o peso e a altura de uma pessoa. Calcule seu IMC e informe sua classificação.

**Fórmula:** IMC = peso / (altura × altura).

**Classificações:**

| IMC | Classificação |
|---|---|
| Até 18,5 | Abaixo do peso |
| 18,6 até 24,9 | Peso ideal |
| 25 até 29,9 | Levemente acima do peso |
| 30 até 34,9 | Obesidade grau I |
| 35 até 39,9 | Obesidade grau II |
| 40 ou mais | Obesidade grau III |

### 2.3. Números pares e ímpares
Crie um programa que solicite dois números, representando o início e o fim de um intervalo.

O programa deverá percorrer todos os números desse intervalo, identificar quais são pares e quais são ímpares e exibi-los em ordem decrescente.

### 2.4. Divisibilidade
Crie um programa que solicite ao usuário um número inicial e, em seguida, permita que ele informe outros números.

O programa deverá verificar se cada número informado é divisível pelo número inicial.

**Regras:**
- O programa deve continuar solicitando números enquanto o resto da divisão for igual a zero.
- Quando um número não for divisível pelo número inicial, o programa deverá encerrar.
- Números menores que o número inicial devem ser ignorados.

---

## 3. Abstração e Encapsulamento

**Orientação:** todos os exercícios desta seção devem possuir um menu interativo para que o usuário possa escolher as operações disponíveis. O menu também deverá apresentar uma opção para encerrar o programa.

### 3.1. Conta bancária
Crie uma classe que represente uma conta bancária.

**Atributos:**
- Saldo.
- Limite do cheque especial.
- Valor utilizado do cheque especial.

**Funcionalidades:**
- Consultar saldo.
- Realizar depósito.
- Realizar saque.
- Pagar boleto.
- Consultar utilização do cheque especial.

**Regras:**
- O limite do cheque especial será definido no início, de acordo com o primeiro depósito realizado.
- Se o primeiro depósito for de até R$ 500,00, o limite será de R$ 50,00.
- Se o primeiro depósito for superior a R$ 500,00, o limite será equivalente a 50% do valor depositado.
- Caso o usuário utilize o cheque especial, deverá pagar uma taxa de 20% sobre o valor utilizado.
- A taxa deverá ser cobrada assim que houver saldo disponível para isso.

### 3.2. Carro
Crie uma classe que represente um carro, controlando seu funcionamento e suas condições de direção.

**Atributos:**
- Estado do carro (ligado ou desligado).
- Velocidade.
- Marcha.

**Estado inicial:**
- Carro desligado.
- Ponto morto.
- Velocidade de 0 km/h.

**Funcionalidades:**
- Ligar o carro.
- Desligar o carro.
- Acelerar.
- Frear.
- Trocar de marcha.
- Virar para a esquerda ou direita.
- Consultar estado atual do carro.

**Regras:**
- Um carro desligado não pode executar nenhuma operação de direção.
- A aceleração e a frenagem devem alterar a velocidade em 1 km/h por acionamento.
- A velocidade mínima é 0 km/h e a máxima é 120 km/h.
- O carro possui seis marchas, além do ponto morto.
- Não é permitido pular marchas.
- O carro só pode ser desligado quando estiver em ponto morto e com velocidade igual a 0 km/h.
- O carro só pode virar quando estiver entre 1 km/h e 40 km/h.

**Limites de velocidade por marcha:**

| Marcha | Velocidade |
|---|---|
| Ponto morto | 0 km/h |
| 1ª marcha | 0 a 20 km/h |
| 2ª marcha | 21 a 40 km/h |
| 3ª marcha | 41 a 60 km/h |
| 4ª marcha | 61 a 80 km/h |
| 5ª marcha | 81 a 100 km/h |
| 6ª marcha | 101 a 120 km/h |

### 3.3. Máquina de banho de petshop
Crie uma classe que represente uma máquina automática de banho para animais de estimação.

**Atributos:**
- Quantidade de água.
- Quantidade de shampoo.
- Estado da máquina.
- Presença de um animal.
- Estado de limpeza do animal.

**Capacidades máximas:**
- Água: 30 litros.
- Shampoo: 10 litros.

**Estado inicial:**
- Máquina vazia.
- Nenhum animal dentro.
- Máquina limpa.

**Funcionalidades:**
- Dar banho no animal.
- Abastecer água.
- Abastecer shampoo.
- Consultar níveis de água e shampoo.
- Verificar se existe um animal na máquina.
- Colocar um animal na máquina.
- Retirar um animal da máquina.
- Limpar a máquina.

**Regras:**
- A máquina comporta apenas um animal por vez.
- Um banho consome 10 litros de água e 2 litros de shampoo.
- Não é possível realizar um banho sem os recursos necessários.
- Após o banho, o animal deverá ser considerado limpo.
- Um animal que ainda não recebeu banho deverá ser considerado sujo.
- Não é possível retirar um animal sujo da máquina.
- Para retirar um animal sujo, será necessário realizar a limpeza da máquina.
- A limpeza consome 3 litros de água e 1 litro de shampoo.
- Não é possível colocar outro animal enquanto houver um animal na máquina.
- Cada acionamento de abastecimento acrescenta 2 litros do recurso correspondente.
- O abastecimento não pode ultrapassar a capacidade máxima.

---

## 4. Herança e Polimorfismo

### 4.1. Ingressos de cinema
Crie uma hierarquia de classes para representar diferentes tipos de ingressos de cinema.

**Classe base: Ingresso**

Atributos:
- Valor.
- Nome do filme.
- Tipo de áudio (dublado ou legendado).

**Classes derivadas:**

**Meia-entrada**
- Deve representar um ingresso com 50% de desconto sobre o valor original.

**Ingresso família**
- Deve possuir um atributo que represente a quantidade de pessoas.
- O valor deverá ser multiplicado pela quantidade de pessoas.
- Caso o ingresso seja comprado para mais de três pessoas, deverá ser aplicado um desconto de 5% sobre o valor total.

Utilize herança e sobrescrita de métodos para calcular o valor final de cada tipo de ingresso.

### 4.2. Hierarquia de usuários
Crie um sistema de usuários utilizando herança e polimorfismo.

**Classe base: Usuário**

Atributos:
- Nome.
- E-mail.
- Senha.

Comportamentos comuns:
- Realizar login.
- Realizar logoff.
- Alterar dados.
- Alterar senha.

**Gerente**

Atributo adicional:
- Administrador (sempre verdadeiro).

Funcionalidades:
- Gerar relatório financeiro.
- Consultar vendas.
- Realizar login.
- Realizar logoff.
- Alterar dados.
- Alterar senha.

**Vendedor**

Atributos adicionais:
- Quantidade de vendas.
- Administrador (sempre falso).

Funcionalidades:
- Realizar venda, incrementando a quantidade de vendas.
- Consultar vendas.
- Realizar login.
- Realizar logoff.
- Alterar dados.
- Alterar senha.

**Atendente**

Atributos adicionais:
- Valor em caixa.
- Administrador (sempre falso).

Funcionalidades:
- Receber pagamentos, incrementando o valor em caixa.
- Fechar caixa.
- Realizar login.
- Realizar logoff.
- Alterar dados.
- Alterar senha.

**Regras:**
- Utilize uma classe base para centralizar os atributos e comportamentos compartilhados.
- Cada tipo de usuário deverá possuir suas próprias funcionalidades.
- Utilize encapsulamento, getters e setters quando aplicável.
- O atributo administrador deverá respeitar o tipo de usuário e não poderá ser alterado livremente.

### 4.3. Relógios internacionais
Crie uma hierarquia de classes para representar relógios que utilizam diferentes formatos de horário.

**Classe base: Relógio**

Atributos:
- Hora.
- Minuto.
- Segundo.

Funcionalidades:
- Consultar hora.
- Consultar minuto.
- Consultar segundo.
- Alterar hora.
- Alterar minuto.
- Alterar segundo.
- Exibir horário no formato HH:MM:SS.

**Regras da classe base:**
- Utilize encapsulamento.
- Os valores de hora, minuto e segundo devem ser validados.
- Minutos e segundos devem permanecer entre 0 e 59.

**Relógio Americano**
- Deve utilizar o formato de 12 horas.
- Não deve aceitar valores de hora entre 13 e 24.
- Deve respeitar o intervalo de 1 a 12 horas.

**Relógio Brasileiro**
- Deve utilizar o formato de 24 horas.
- Deve respeitar o intervalo de 0 a 23 horas.

**Sincronização:**

Crie um método que permita sincronizar um relógio com outro relógio, independentemente de sua implementação.

O método deverá:
- Receber um objeto do tipo Relógio.
- Extrair a hora, o minuto e o segundo do relógio recebido.
- Atualizar o horário do relógio que está recebendo a sincronização.
- Respeitar as regras de formato do relógio que está sendo atualizado.

---

## 5. Interfaces e Lambdas

### 5.1. Envio de mensagens de marketing
Uma empresa deseja enviar mensagens de marketing para seus clientes por diferentes canais de comunicação.

Crie uma estrutura utilizando interfaces para representar os serviços de envio de mensagens.

**Canais de envio:**
- SMS.
- E-mail.
- Redes sociais.
- WhatsApp.

**Requisitos:**
- Todos os serviços devem possuir um método que receba uma mensagem como parâmetro.
- Cada serviço deverá implementar sua própria forma de envio.
- Crie uma estrutura que permita utilizar diferentes serviços de envio por meio de uma interface comum.
- Utilize expressões lambda quando forem aplicáveis.

### 5.2. Cálculo de tributos
Crie um sistema para calcular impostos sobre produtos de diferentes categorias utilizando interfaces e expressões lambda.

**Categorias e alíquotas:**

| Categoria | Imposto |
|---|---|
| Alimentação | 1% |
| Saúde e bem-estar | 1,5% |
| Vestuário | 2,5% |
| Cultura | 4% |

**Requisitos:**
- Crie uma interface funcional para representar o cálculo de tributos.
- O cálculo deverá receber o valor do produto.
- Cada categoria deverá possuir sua respectiva alíquota.
- O programa deverá retornar o valor do imposto calculado.
- Utilize expressões lambda para implementar as regras de cálculo.

### 5.3. Cálculo de áreas geométricas
Crie um sistema para calcular a área de diferentes figuras geométricas utilizando interfaces e expressões lambda.

**Formas geométricas:**

**Quadrado**
- Atributo: lado.
- Fórmula: lado × lado.

**Retângulo**
- Atributos: base e altura.
- Fórmula: base × altura.

**Círculo**
- Atributo: raio.
- Fórmula: π × raio².

**Requisitos:**
- Crie uma interface comum para representar o cálculo de área.
- Cada forma deverá implementar sua própria fórmula.
- O programa deverá permitir calcular a área de diferentes figuras utilizando uma estrutura comum.
- Utilize expressões lambda quando forem aplicáveis.

---

## 6. Collections

### 6.1. Cadastro de alunos
Crie um sistema de cadastro de alunos utilizando Collections.

**Atributos do aluno:**
- Nome.
- Idade.
- Matrícula.
- Nota.

**Funcionalidades:**
- Cadastrar aluno.
- Remover aluno.
- Consultar aluno pela matrícula.
- Listar todos os alunos.
- Atualizar dados de um aluno.
- Calcular a média das notas.

**Regras:**
- Não permitir matrículas duplicadas.
- Utilizar uma Collection adequada para armazenar os alunos.

### 6.2. Lista de produtos
Crie um sistema para gerenciar produtos de um estoque utilizando Collections.

**Atributos do produto:**
- Código.
- Nome.
- Preço.
- Quantidade em estoque.

**Funcionalidades:**
- Cadastrar produto.
- Remover produto.
- Consultar produto pelo código.
- Listar todos os produtos.
- Atualizar preço.
- Atualizar quantidade.
- Calcular o valor total do estoque.

**Regras:**
- Não permitir códigos duplicados.
- A quantidade em estoque não pode ser negativa.
- O valor total do estoque deverá considerar o preço e a quantidade de cada produto.

### 6.3. Lista de tarefas
Crie um gerenciador de tarefas utilizando Collections.

**Atributos da tarefa:**
- Identificador.
- Descrição.
- Prioridade.
- Status (pendente ou concluída).

**Funcionalidades:**
- Adicionar tarefa.
- Remover tarefa.
- Listar todas as tarefas.
- Consultar tarefa pelo identificador.
- Marcar tarefa como concluída.
- Filtrar tarefas pendentes.
- Filtrar tarefas concluídas.
- Ordenar tarefas por prioridade.

**Regras:**
- Cada tarefa deverá possuir um identificador único.
- O status deverá ser atualizado conforme a execução da tarefa.
- A ordenação deverá considerar o nível de prioridade.

### 6.4. Participantes de evento
Crie um sistema de gerenciamento de participantes de um evento utilizando Collections.

**Atributos do participante:**
- Nome.
- E-mail.
- Idade.

**Funcionalidades:**
- Adicionar participante.
- Remover participante.
- Verificar se uma pessoa está inscrita.
- Listar participantes.
- Buscar participante pelo nome.
- Contar o número de participantes inscritos.

**Regras:**
- Não permitir e-mails duplicados.
- O sistema deverá permitir consultar se determinado participante já está inscrito.

### 6.5. Sistema de votação
Crie um sistema de votação utilizando Collections.

**Atributos do candidato:**
- Nome.
- Identificador.
- Quantidade de votos.

**Funcionalidades:**
- Cadastrar candidatos.
- Realizar votação.
- Consultar quantidade de votos de um candidato.
- Exibir resultado parcial.
- Identificar o vencedor.
- Consultar quantidade total de votos.

**Regras:**
- Não permitir votos para candidatos inexistentes.
- O resultado deverá ser organizado em ordem decrescente de votos.
- O sistema deverá identificar situações de empate.
- Cada voto deverá incrementar a quantidade de votos do candidato escolhido.

### 6.6. Catálogo de livros
Crie um sistema de gerenciamento de livros utilizando Collections.

**Atributos do livro:**
- ISBN.
- Título.
- Autor.
- Ano de publicação.
- Disponibilidade.

**Funcionalidades:**
- Cadastrar livro.
- Remover livro.
- Buscar livro pelo ISBN.
- Buscar livro pelo título.
- Buscar livro pelo autor.
- Listar livros disponíveis.
- Listar livros indisponíveis.

**Regras:**
- Não permitir ISBN duplicado.
- A disponibilidade deverá indicar se o livro está disponível para empréstimo.
- As buscas por título e autor deverão permitir encontrar mais de um resultado.

### 6.7. Prática complementar de Collections

Durante a resolução dos exercícios desta seção, procure utilizar e comparar as seguintes estruturas e recursos:

- `List`: listas que permitem armazenar elementos em sequência.
- `Set`: conjuntos que não permitem elementos duplicados.
- `Map`: estruturas que associam chaves a valores.
- `Queue`: estruturas que seguem uma lógica de fila.
- `Collections`: métodos auxiliares para ordenação e manipulação de coleções.
- `Stream API`: recursos para filtragem, transformação, ordenação e processamento de dados.

Procure escolher a Collection mais adequada para cada problema, justificando sua escolha e evitando utilizar sempre a mesma estrutura.