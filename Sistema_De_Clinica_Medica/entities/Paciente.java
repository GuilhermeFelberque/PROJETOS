package Sistema_De_Clinica_Medica.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "pacientes")
@PrimaryKeyJoinColumn(name = "id")
public final class Paciente extends Pessoa {

    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    public Paciente() {
    }

    public Paciente(String nome, String cpf) {
        super(nome);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}