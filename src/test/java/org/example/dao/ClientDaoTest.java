package org.example.dao;

import jakarta.validation.*;
import org.example.configuration.SessionFactoryUtil;
import org.example.entity.Client;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class ClientDaoTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @AfterAll
    static void close() {
        sessionFactory.close();
    }

    @BeforeEach
    void initTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterEach
    void endTests() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    // ---------- DAO TESTS ----------

    @Test
    //Доказва, че валиден Client се записва в базата и после може да бъде извлечен със същите данни.
    public void givenClient_whenSave_thenGetOk() {
        Client client = Client.builder()
                .name("Ivan Ivanov")
                .hasPaid(false)
                .build();

        ClientDao.createClient(client);

        List<Client> clients = ClientDao.getClients();
        assertEquals(1, clients.size());
        assertEquals("Ivan Ivanov", clients.getFirst().getName());
        assertFalse(clients.getFirst().isHasPaid());
    }

    @Test
    //Доказва, че DAO-то НЕ допуска запис на клиент, който нарушава validation правилата.
    public void whenInvalidClientName_thenConstraintViolationEx() {
        Client client = Client.builder()
                .name("") // невалидно
                .hasPaid(false)
                .build();

        assertThrows(ConstraintViolationException.class,
                () -> ClientDao.createClient(client));
    }

    @Test
    //Доказва, че updateClient реално променя данните в базата, а не само в паметта.
    public void givenClient_whenUpdate_thenValuesAreUpdated() {
        Client client = Client.builder()
                .name("Old Name")
                .hasPaid(false)
                .build();

        ClientDao.createClient(client);

        Client updated = Client.builder()
                .name("New Name")
                .hasPaid(true)
                .build();

        ClientDao.updateClient(client.getId(), updated);

        Client dbClient = ClientDao.getClient(client.getId());
        assertEquals("New Name", dbClient.getName());
        assertTrue(dbClient.isHasPaid());
    }

    @Test
    //Доказва, че клиентът реално се изтрива от базата, а не просто се игнорира.
    public void givenClient_whenDelete_thenClientIsRemoved() {
        Client client = Client.builder()
                .name("To Be Deleted")
                .hasPaid(false)
                .build();

        ClientDao.createClient(client);
        ClientDao.deleteClient(client.getId());

        assertNull(ClientDao.getClient(client.getId()));
    }

    @Test
    //Доказва бизнес логиката: клиент може да бъде маркиран като платил.
    public void givenClient_whenMarkAsPaid_thenHasPaidIsTrue() {
        Client client = Client.builder()
                .name("Paying Client")
                .hasPaid(false)
                .build();

        ClientDao.createClient(client);
        ClientDao.markClientAsPaid(client.getId());

        Client dbClient = ClientDao.getClient(client.getId());
        assertTrue(dbClient.isHasPaid());
    }

    // ---------- VALIDATION TESTS ----------

    private List<String> validate(Client client) {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();

            return validator.validate(client)
                    .stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.toList());
        }
    }

    @Test
    //Доказва, че точното validation правило за името на клиента е дефинирано и работи коректно.
    public void whenInvalidClientName_thenAssertConstraintViolations() {
        Client client = Client.builder()
                .name("")
                .hasPaid(false)
                .build();

        List<String> messages = validate(client);

        assertEquals(1, messages.size());
        assertEquals("Client name cannot be blank!", messages.getFirst());
    }
}
