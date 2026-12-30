package tn.esprit.autoloc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.Utils;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.io.ReportType;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;

@Service
@Primary
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceCompleteService {

    private final IVehiculeService vehiculeService;
    private final IEmployeService employeService;

    public AgenceServiceImpl(IAgenceRepository repository,
                             IVehiculeService vehiculeService,
                             IEmployeService employeService) {
        super(repository);
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
    }

    @Override
    protected String getEntityName() {
        return "Agence";
    }

    @Override
    protected Long getId(Agence entity) {
        return entity.getIdAgence();
    }

    @Override
    protected void setFields(Agence source, Agence existing) {
        existing.setNom(source.getNom());
        existing.setVille(source.getVille());
        existing.setAdresse(source.getAdresse());
        existing.setTelephone(source.getTelephone());
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getTelephone());
    }

    @Override
    public boolean hasVehicules(Long id) {
        return !findById(id).getVehicules().isEmpty();
    }

    @Override
    @ReportBehavior(type = ReportType.STRING)
    public String simuler(Agence agence, int nbJours,
                          VehiculeOffre offre) {

        IAgenceReporter rapport =
                AgenceReporterFactory.createReport(this);

        rapport.putHeader("Id : " + agence.getIdAgence()
                + "; Nom : " + agence.getNom()
                + "; Tel : " + agence.getTelephone() + "\n");

        double total = 0;

        for (Vehicule vehicule : agence.getVehicules()) {
            total += vehiculeService.calculTarif(
                    vehicule, nbJours, offre);
        }

        rapport.putTarif("Total : " + total + "\n");

        return rapport.getString();
    }

    @Override
    @Transactional
    public Agence ajouterEmployes(Long idAgence, Agence agence) {

        Agence existing = update(idAgence, agence);

        List<Employe> employes = agence.getEmployes();

        for (Employe employe : employes) {
            existing.addEmploye(employe);
            employeService.create(employe);
        }

        existing.setEffectif(employes.size());

        return repository.save(existing);
    }
}