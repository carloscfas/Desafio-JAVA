package br.com.desafio.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pessoa {

    private static final DateTimeFormatter FORMATTER_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final String nome;
    private final LocalDate dataNascimento;

    public Pessoa(String nome, LocalDate dataNascimento) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getDataNascimentoFormatada() {
        return dataNascimento.format(FORMATTER_DATA);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Nascimento: " + getDataNascimentoFormatada();
    }
}
