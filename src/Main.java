import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Projeto: Validador de Senhas
 * Objetivo: Implementar uma camada de validação de dados para garantir que as senhas dos usuários cumpram requisitos mínimos de complexidade, prevenindo vulnerabilidades de segurança.
 * * Critérios validados:
 * - Mínimo de 8 caracteres
 * - Pelo menos uma letra maiúscula
 * - Pelo menos uma letra minúscula
 * - Pelo menos um dígito numérico
 * - Pelo menos um caractere especial (@#$%^&+=!)
 * - Sem espaços em branco
 */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Inicializa o leitor de entrada do console

        System.out.println("=== Sistema de Validação de Senha ===");
        System.out.print("Digite a senha:  ");
        String senha = scanner.nextLine(); // Captura a senha digitada pelo usuário

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$"; // Expressão regular que valida: Min. 8 caracteres, Maiúscula, Minúscula, Número e Especial

        Pattern pattern = Pattern.compile(regex); // Compila o padrão para otimizar a verificação
        Matcher matcher = pattern.matcher(senha); // Cria o comparador entre a senha e a regra

        if(matcher.matches()) { // Verifica se a senha atende a todos os requisitos do padrão
            System.out.println("SUCESSO!\nA senha é válida.\n");
        }else{ // Exibe os critérios caso a senha não atenda aos requisitos de segurança
            System.out.println("ERRO!\nA senha não é válida.\nCritérios: 8 caracteres, 1 letra maiúscula, 1 letra minúscula, 1 número e 1 caractere especial.\nTente novamente!");
        }
        scanner.close(); // Fecha o scanner para liberar os recursos do sistema
    }
}