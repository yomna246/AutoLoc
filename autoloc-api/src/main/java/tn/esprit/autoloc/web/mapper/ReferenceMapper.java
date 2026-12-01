package tn.esprit.autoloc.web.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Vehicule;

@Component
public class ReferenceMapper {

    public Agence toAgence(Long id) {
        if (id == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(id);
        return agence;
    }

    public Vehicule toVehicule(Long id) {
        if (id == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(id);
        return vehicule;
    }

    public Client toClient(Long id) {
        if (id == null) {
            return null;
        }
        Client client = new Client();
        client.setIdClient(id);
        return client;
    }

    public Contrat toContrat(Long id) {
        if (id == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        contrat.setIdContrat(id);
        return contrat;
    }
}