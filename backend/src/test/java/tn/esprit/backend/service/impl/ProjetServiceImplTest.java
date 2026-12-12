package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetServiceImplTest {

    private ProjetRepository projetRepository;
    private ProjetServiceImpl projetService;

    @BeforeEach
    void setUp() {
        projetRepository = mock(ProjetRepository.class);
        projetService = new ProjetServiceImpl(projetRepository);
    }

    private Projet creerProjet(Long id, String sujet) {
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet(sujet);
        return projet;
    }

    @Test
    void addProjet_doitEnregistrerEtRetournerLeProjet() {
        Projet projet = creerProjet(1L, "Gestion des projets");
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet resultat = projetService.addProjet(projet);

        assertNotNull(resultat);
        assertEquals("Gestion des projets", resultat.getSujet());
        verify(projetRepository, times(1)).save(projet);
    }

    @Test
    void updateProjet_doitEnregistrerLeProjetModifie() {
        Projet projet = creerProjet(1L, "Nouveau sujet");
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet resultat = projetService.updateProjet(projet);

        assertEquals("Nouveau sujet", resultat.getSujet());
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_doitAppelerDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetById_quandExiste_retourneLeProjet() {
        Projet projet = creerProjet(1L, "Projet A");
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        Projet resultat = projetService.getProjetById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId());
    }

    @Test
    void getProjetById_quandAbsent_retourneNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneLaListeComplete() {
        List<Projet> projets = Arrays.asList(
                creerProjet(1L, "Projet A"),
                creerProjet(2L, "Projet B"));
        when(projetRepository.findAll()).thenReturn(projets);

        List<Projet> resultat = projetService.getAllProjets();

        assertEquals(2, resultat.size());
        verify(projetRepository).findAll();
    }
}
