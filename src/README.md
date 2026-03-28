# Validador de Senhas em Java

Este projeto implementa uma camada de validação de dados para garantir que as senhas dos usuários cumpram requisitos mínimos de complexidade, prevenindo vulnerabilidades de segurança e garantindo a integridade das credenciais de acesso.

## 🚀 Tecnologias Utilizadas
* **Java 17** (ou superior)
* **Regex** (Expressões Regulares)
* **Scanner API** para interação via console

## 🛠️ Critérios de Validação
O sistema analisa a string fornecida e valida se ela atende aos seguintes requisitos:
- [x] Mínimo de 8 caracteres;
- [x] Pelo menos uma letra maiúscula;
- [x] Pelo menos uma letra minúscula;
- [x] Pelo menos um dígito numérico;
- [x] Pelo menos um caractere especial (@#$%^&+=!);
- [x] Ausência de espaços em branco.

## 💻 Como Executar
1. Clone o repositório:
   ```bash
   git clone [https://github.com/AmonCarlos001/validador-senha-java.git](https://github.com/AmonCarlos001/validador-senha-java.git)