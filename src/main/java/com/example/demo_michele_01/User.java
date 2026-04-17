package com.example.demo_michele_01;

public class User {
    String nome;
    String cognome;
    String saluto;

    public User(String nome, String cognome, String saluto) {
        this.nome = nome;
        this.cognome = cognome;
        this.saluto = saluto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getSaluto() {
        return saluto;
    }

    public void setSaluto(String saluto) {
        this.saluto = saluto;
    }

    @Override
    public String toString() {
        return "User{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", saluto='" + saluto + '\'' +
                '}';
    }
}
