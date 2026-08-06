package Sistema_De_Clinica_Medica.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "prontuarios")
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "consulta_id", nullable = false, unique = true)
    private Consulta consulta;

    @Column(columnDefinition = "TEXT")
    private String anotacoes;

    @Column(columnDefinition = "TEXT")
    private String diagnostico;

    @Column(nullable = false)
    private LocalDateTime dataRegistro;

    public Prontuario() {
    }

    public Prontuario(Consulta consulta, String anotacoes, String diagnostico) {
        this.consulta = consulta;
        this.anotacoes = anotacoes;
        this.diagnostico = diagnostico;
        this.dataRegistro = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public String getAnotacoes() {
        return anotacoes;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }
}