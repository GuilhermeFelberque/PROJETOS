package Sistema_De_Clinica_Medica.entities;

import Sistema_De_Clinica_Medica.Enum.Especialidade;
import jakarta.persistence.*;

@Entity
@Table(name = "medicos")
@PrimaryKeyJoinColumn(name = "id")
public final class Medico extends Pessoa {

    @Column(nullable = false, unique = true, length = 20)
    private String crm;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Especialidade especialidade;

    public Medico() {
    }

    public Medico(String nome, String crm, Especialidade especialidade) {
        super(nome);
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }
}