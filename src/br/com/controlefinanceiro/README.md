💰 Personal Finance Control - Console App
Um sistema de gerenciamento de finanças pessoais desenvolvido em Java 21. A aplicação permite que o usuário controle seu saldo, registre despesas por categorias e visualize o total de gastos de forma organizada.

🚀 Funcionalidades
Gestão de Saldo: Adição de saldo e atualização automática após cada despesa.

Registro de Despesas: Cadastro de despesas com descrição, valor, data automática e categoria.

Categorização: Organização de gastos em categorias pré-definidas (ALIMENTACAO, TRANSPORTE, CONTAS, LAZER).

Resumo de Gastos: Exibição do total gasto em cada categoria para melhor controle financeiro.

Validação de Saldo: O sistema impede o registro de despesas que excedam o saldo disponível.

🛠️ Tecnologias
Linguagem: Java 21 (LTS)

JDK: OpenJDK 21

Paradigma: Orientação a Objetos (POO)

📁 Estrutura do Projeto
O código está organizado no pacote br.com.controlefinanceiro:

Main.java: Gerencia o fluxo da aplicação e a interação com o usuário.

Saldo.java: Contém a lógica de negócio para manipulação do saldo e cálculos de gastos.

Despesa.java: Modelo que representa uma despesa individual.

Categoria.java: Enumeração que define os tipos de gastos permitidos.