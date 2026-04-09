package br.com.desafio.model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public class Funcionario extends Pessoa {

    private static final Locale LOCALE_BR = new Locale("pt", "BR");
    private static final NumberFormat FORMATTER_MOEDA = NumberFormat.getNumberInstance(LOCALE_BR);

    static {
        FORMATTER_MOEDA.setMinimumFractionDigits(2);
        FORMATTER_MOEDA.setMaximumFractionDigits(2);
    }

    private BigDecimal salario;
    private final String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public String getSalarioFormatado() {
        return FORMATTER_MOEDA.format(salario);
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Salário: R$ " + getSalarioFormatado()
                + " | Função: " + funcao;
    }
}
