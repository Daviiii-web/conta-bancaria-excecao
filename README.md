:

🏦 Sistema de Conta Bancária: POO e Tratamento de Exceções
📝 Visão Geral
Projeto implementado em Java com foco em Programação Orientada a Objetos (POO) e Tratamento de Exceções.

O objetivo principal foi criar a classe Account e garantir que as regras de negócio fossem validadas através de Exceções Personalizadas, aumentando a robustez do sistema.

🔑 Destaques Técnicos
POO e Encapsulamento: Implementação da classe Account (number, holder, balance, withdrawLimit, deposit, withdraw).

Exceções Personalizadas: Criação de uma exceção específica (ex: BusinessException) para gerenciar falhas de negócio.

Regras de Saque (Método withdraw):

Lança exceção se o saldo for insuficiente.

Lança exceção se o valor exceder o limite de saque (withdrawLimit).

Tratamento de Erros: Utilização de blocos try-catch para capturar as exceções e fornecer feedback claro ao usuário.

📁 Estrutura do Projeto
Account.java: Implementação da classe principal da conta.

BusinessException.java: Classe da exceção personalizada.

Main.java: Ponto de entrada e teste do fluxo de saque com tratamento de erro.
