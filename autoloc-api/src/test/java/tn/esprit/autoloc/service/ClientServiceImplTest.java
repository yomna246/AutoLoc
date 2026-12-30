package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
class ClientServiceImplTest extends AbstractGenericServiceTest<Client> {

    @Mock
    private IClientRepository repository;

    private ClientServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ClientServiceImpl(repository);
    }

    @Override
    protected GenericServiceImpl<Client, Long> service() {
        return service;
    }

    @Override
    protected JpaRepository<Client, Long> repository() {
        return repository;
    }

    @Override
    protected Client valid() {
        return Client.builder()
                .nom("Ben Ali")
                .prenom("Sami")
                .email("sami@mail.tn")
                .numPermis("P12345")
                .build();
    }

    @Override
    protected Client invalid() {
        return Client.builder().nom("Ben Ali").build();
    }

    @Override
    protected Client validWithId() {
        Client client = valid();
        client.setIdClient(ID);
        return client;
    }

    @Test
    void checkClientWithoutNom() {
        Client client = valid();
        client.setNom(null);
        assertFalse(service.check(client, true));
    }

    @Test
    void checkClientWithoutEmail() {
        Client client = valid();
        client.setEmail(null);
        assertFalse(service.check(client, true));
    }

    @Test
    void checkClientWithoutPermis() {
        Client client = valid();
        client.setNumPermis(null);
        assertFalse(service.check(client, true));
    }
}