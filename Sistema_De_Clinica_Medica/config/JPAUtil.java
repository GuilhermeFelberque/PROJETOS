package Sistema_De_Clinica_Medica.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.swing.text.html.parser.Entity;

public class JPAUtil {
    /* JPAUtil o seu objetivo principal é centralizar e facilitar a criação do EntityManagerFactory
    e do EntityManager, evitando repetir código de conexão com o banco de dados em várias partes do sistema.*/

    // Cria a "fábrica de conexões" com o banco uma única vez.
    // static = pertence à classe, não a um objeto -> existe uma só, compartilhada.
    // final = depois de criada, não pode ser trocada por outra.
    // Ela é criada assim que a classe JPAUtil é carregada pela JVM -> Java Virtual Machine (Máquina Virtual Java).
    private static final EntityManagerFactory factory =
            Persistence.createEntityManagerFactory("clinacaPU");
    /*"clinicaPU" precisa ser IDÊNTICO ao name="clinicaPU"
     que está lá no persistence.xml. É assim que o Hibernate
     sabe qual configuração de banco usar (URL, usuário, senha etc).*/

    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
        /*O EntityManager é o objeto que realmente executa as operações:
        persist() (salvar), find() (buscar por id), merge() (atualizar),
        remove() (deletar), createQuery() (rodar).*/
    }
}