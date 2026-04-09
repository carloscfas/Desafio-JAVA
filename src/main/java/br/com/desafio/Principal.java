package br.com.desafio;

import br.com.desafio.model.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final BigDecimal PERCENTUAL_AUMENTO = new BigDecimal("0.10");
    private static final Locale LOCALE_BR = new Locale("pt", "BR");

    public static void main(String[] args) {

        List<Funcionario> funcionarios = inicializarFuncionarios();

        removerFuncionario(funcionarios, "João");

        imprimirSecao("3.3 - Todos os Funcionários");
        funcionarios.forEach(System.out::println);

        aplicarAumento(funcionarios, PERCENTUAL_AUMENTO);
        imprimirSecao("3.4 - Funcionários Após Aumento de 10%");
        funcionarios.forEach(System.out::println);

        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparPorFuncao(funcionarios);
        imprimirSecao("3.6 - Funcionários Agrupados por Função");
        imprimirFuncionariosPorFuncao(funcionariosPorFuncao);

        imprimirSecao("3.8 - Aniversariantes de Outubro e Dezembro");
        imprimirAniversariantes(funcionarios, 10, 12);

        imprimirSecao("3.9 - Funcionário com Maior Idade");
        imprimirFuncionarioMaisVelho(funcionarios);

        imprimirSecao("3.10 - Funcionários em Ordem Alfabética");
        imprimirOrdemAlfabetica(funcionarios);

        imprimirSecao("3.11 - Total dos Salários");
        imprimirTotalSalarios(funcionarios);

        imprimirSecao("3.12 - Quantidade de Salários Mínimos por Funcionário");
        imprimirSalariosMinimos(funcionarios);
    }

    private static List<Funcionario> inicializarFuncionarios() {
        return new ArrayList<>(List.of(
                new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
                new Funcionario("João",    LocalDate.of(1990, 5,  12), new BigDecimal("2284.38"), "Operador"),
                new Funcionario("Caio",    LocalDate.of(1961, 5,  2),  new BigDecimal("9836.14"), "Coordenador"),
                new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
                new Funcionario("Alice",   LocalDate.of(1995, 1,  5),  new BigDecimal("2234.68"), "Recepcionista"),
                new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
                new Funcionario("Arthur",  LocalDate.of(1993, 3,  31), new BigDecimal("4071.84"), "Contador"),
                new Funcionario("Laura",   LocalDate.of(1994, 7,  8),  new BigDecimal("3017.45"), "Gerente"),
                new Funcionario("Heloísa", LocalDate.of(2003, 5,  24), new BigDecimal("1606.85"), "Eletricista"),
                new Funcionario("Helena",  LocalDate.of(1996, 9,  2),  new BigDecimal("2799.93"), "Gerente")
        ));
    }

    private static void removerFuncionario(List<Funcionario> funcionarios, String nome) {
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
        System.out.println(">> Funcionário \"" + nome + "\" removido com sucesso.\n");
    }

    private static void aplicarAumento(List<Funcionario> funcionarios, BigDecimal percentual) {
        funcionarios.forEach(f -> {
            BigDecimal novoSalario = f.getSalario().multiply(BigDecimal.ONE.add(percentual));
            f.setSalario(novoSalario.setScale(2, RoundingMode.HALF_UP));
        });
    }

    private static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    private static void imprimirFuncionariosPorFuncao(Map<String, List<Funcionario>> grupos) {
        grupos.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    System.out.println("  [" + entry.getKey() + "]");
                    entry.getValue().forEach(f -> System.out.println("    - " + f));
                    System.out.println();
                });
    }

    private static void imprimirAniversariantes(List<Funcionario> funcionarios, int... meses) {
        Set<Integer> mesesFiltro = new HashSet<>();
        for (int mes : meses) mesesFiltro.add(mes);

        funcionarios.stream()
                .filter(f -> mesesFiltro.contains(f.getDataNascimento().getMonthValue()))
                .forEach(System.out::println);
    }

    private static void imprimirFuncionarioMaisVelho(List<Funcionario> funcionarios) {
        funcionarios.stream()
                .min(Comparator.comparing(f -> f.getDataNascimento()))
                .ifPresent(f -> {
                    int idade = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
                    System.out.println("Nome: " + f.getNome() + " | Idade: " + idade + " anos");
                });
    }

    private static void imprimirOrdemAlfabetica(List<Funcionario> funcionarios) {
        funcionarios.stream()
                .sorted(Comparator.comparing(f -> f.getNome()))
                .forEach(System.out::println);
    }

    private static void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        NumberFormat formatter = NumberFormat.getNumberInstance(LOCALE_BR);
        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);

        System.out.println("Total: R$ " + formatter.format(total));
    }

    private static void imprimirSalariosMinimos(List<Funcionario> funcionarios) {
        funcionarios.forEach(f -> {
            BigDecimal quantidadeSalariosMinimos = f.getSalario()
                    .divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.printf("%-10s -> %.2f salário(s) mínimo(s)%n",
                    f.getNome(), quantidadeSalariosMinimos);
        });
    }

    private static void imprimirSecao(String titulo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(60));
    }
}
