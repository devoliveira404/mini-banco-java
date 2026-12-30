package cliente;

import java.time.LocalDate;

public class Cliente {
    private final int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private static int contador;


    public Cliente(String nome, String cpf, LocalDate dataNascimento) {
        this.id = gerarId();
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    private static int gerarId () {
        contador += 1;
        return contador;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}