package Sistema_De_Clinica_Medica;

import Sistema_De_Clinica_Medica.Enum.Especialidade;
import Sistema_De_Clinica_Medica.config.JPAUtil;
import Sistema_De_Clinica_Medica.entities.Consulta;
import Sistema_De_Clinica_Medica.entities.Medico;
import Sistema_De_Clinica_Medica.entities.Paciente;
import Sistema_De_Clinica_Medica.entities.Prontuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Sistema de Agendamento Médico");
        System.out.println("1 - Cadastrar novo paciente");
        System.out.println("2 - Cadastrar novo médico");
        System.out.println("3 - Agendar consulta");
        System.out.println("4 - Registrar prontuário");
        System.out.println("5 - Relatório por período");
        System.out.println("6 - Relatório por médico");
        System.out.print("Escolha: ");
        int opcao = sc.nextInt();
        sc.nextLine();

        if (opcao == 1) {
            System.out.print("Digite o CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Digite o nome: ");
            String nome = sc.nextLine();

            Paciente paciente = new Paciente(nome, cpf);

            EntityManager em = JPAUtil.getEntityManager();

            try {
                em.getTransaction().begin();
                em.persist(paciente);
                em.getTransaction().commit();
                System.out.println("Paciente cadastrado com sucesso!");
            } catch (Exception e) {
                em.getTransaction().rollback();
                System.out.println("Erro ao cadastrar paciente: " + e.getMessage());
            } finally {
                em.close();
            }

        } else if (opcao == 2) {
            System.out.print("Digite o nome do médico: ");
            String nome = sc.nextLine();

            System.out.print("Digite o CRM: ");
            String crm = sc.nextLine();

            System.out.println("Especialidades disponíveis: CARDIOLOGIA, PEDIATRIA, DERMATOLOGIA, ORTOPEDIA, CLINICO_GERAL");
            System.out.print("Digite a especialidade: ");
            String especialidadeTexto = sc.nextLine().toUpperCase();

            EntityManager em = JPAUtil.getEntityManager();

            try {
                Especialidade especialidade = Especialidade.valueOf(especialidadeTexto);
                Medico medico = new Medico(nome, crm, especialidade);

                em.getTransaction().begin();
                em.persist(medico);
                em.getTransaction().commit();
                System.out.println("Médico cadastrado com sucesso!");
            } catch (IllegalArgumentException e) {
                System.out.println("Especialidade inválida! Digite uma das opções listadas.");
            } catch (Exception e) {
                em.getTransaction().rollback();
                System.out.println("Erro ao cadastrar médico: " + e.getMessage());
            } finally {
                em.close();
            }

        } else if (opcao == 3) {
            System.out.print("Digite o CPF do paciente: ");
            String cpf = sc.nextLine();

            System.out.print("Digite o CRM do médico: ");
            String crm = sc.nextLine();

            System.out.print("Digite a data (formato AAAA-MM-DD): ");
            String dataTexto = sc.nextLine();

            System.out.print("Digite o horário (formato HH:MM): ");
            String horarioTexto = sc.nextLine();

            EntityManager em = JPAUtil.getEntityManager();

            try {
                TypedQuery<Paciente> queryPaciente = em.createQuery(
                        "SELECT p FROM Paciente p WHERE p.cpf = :cpf", Paciente.class);
                queryPaciente.setParameter("cpf", cpf);
                Paciente paciente = queryPaciente.getResultStream().findFirst().orElse(null);

                TypedQuery<Medico> queryMedico = em.createQuery(
                        "SELECT m FROM Medico m WHERE m.crm = :crm", Medico.class);
                queryMedico.setParameter("crm", crm);
                Medico medico = queryMedico.getResultStream().findFirst().orElse(null);

                if (paciente == null) {
                    System.out.println("Paciente não encontrado.");
                } else if (medico == null) {
                    System.out.println("Médico não encontrado.");
                } else {
                    LocalDate data = LocalDate.parse(dataTexto);
                    LocalTime horario = LocalTime.parse(horarioTexto);

                    Consulta consulta = new Consulta(paciente, medico, data, horario);

                    em.getTransaction().begin();
                    em.persist(consulta);
                    em.getTransaction().commit();
                    System.out.println("Consulta agendada com sucesso!");
                }
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                System.out.println("Erro ao agendar consulta: " + e.getMessage());
            } finally {
                em.close();
            }

        } else if (opcao == 4) {
            System.out.print("Digite o ID da consulta: ");
            Long consultaId = sc.nextLong();
            sc.nextLine();

            System.out.print("Digite as anotações: ");
            String anotacoes = sc.nextLine();

            System.out.print("Digite o diagnóstico: ");
            String diagnostico = sc.nextLine();

            EntityManager em = JPAUtil.getEntityManager();

            try {
                Consulta consulta = em.find(Consulta.class, consultaId);

                if (consulta == null) {
                    System.out.println("Consulta não encontrada.");
                } else {
                    Prontuario prontuario = new Prontuario(consulta, anotacoes, diagnostico);

                    em.getTransaction().begin();
                    em.persist(prontuario);
                    em.getTransaction().commit();
                    System.out.println("Prontuário registrado com sucesso!");
                }
            } catch (Exception e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                System.out.println("Erro ao registrar prontuário: " + e.getMessage());
            } finally {
                em.close();
            }

        } else if (opcao == 5) {
            System.out.print("Digite a data inicial (AAAA-MM-DD): ");
            LocalDate inicio = LocalDate.parse(sc.nextLine());

            System.out.print("Digite a data final (AAAA-MM-DD): ");
            LocalDate fim = LocalDate.parse(sc.nextLine());

            EntityManager em = JPAUtil.getEntityManager();

            try {
                TypedQuery<Consulta> query = em.createQuery(
                        "SELECT c FROM Consulta c WHERE c.data BETWEEN :inicio AND :fim ORDER BY c.data",
                        Consulta.class);
                query.setParameter("inicio", inicio);
                query.setParameter("fim", fim);

                List<Consulta> consultas = query.getResultList();

                if (consultas.isEmpty()) {
                    System.out.println("Nenhuma consulta encontrada nesse período.");
                } else {
                    for (Consulta c : consultas) {
                        System.out.println("ID: " + c.getId()
                                + " | Data: " + c.getData()
                                + " | Horário: " + c.getHorario()
                                + " | Paciente: " + c.getPaciente().getNome()
                                + " | Médico: " + c.getMedico().getNome()
                                + " | Status: " + c.getStatus());
                    }
                }
            } catch (Exception e) {
                System.out.println("Erro ao gerar relatório: " + e.getMessage());
            } finally {
                em.close();
            }

        } else if (opcao == 6) {
            System.out.print("Digite o CRM do médico: ");
            String crm = sc.nextLine();

            EntityManager em = JPAUtil.getEntityManager();

            try {
                TypedQuery<Consulta> query = em.createQuery(
                        "SELECT c FROM Consulta c WHERE c.medico.crm = :crm ORDER BY c.data",
                        Consulta.class);
                query.setParameter("crm", crm);

                List<Consulta> consultas = query.getResultList();

                if (consultas.isEmpty()) {
                    System.out.println("Nenhuma consulta encontrada para esse médico.");
                } else {
                    for (Consulta c : consultas) {
                        System.out.println("ID: " + c.getId()
                                + " | Data: " + c.getData()
                                + " | Horário: " + c.getHorario()
                                + " | Paciente: " + c.getPaciente().getNome()
                                + " | Status: " + c.getStatus());
                    }
                }
            } catch (Exception e) {
                System.out.println("Erro ao gerar relatório: " + e.getMessage());
            } finally {
                em.close();
            }
        }

        sc.close();
    }
}