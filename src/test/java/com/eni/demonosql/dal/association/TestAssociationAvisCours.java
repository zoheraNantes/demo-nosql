package com.eni.demonosql.dal.association;

import com.eni.demonosql.bo.Avis;
import com.eni.demonosql.bo.Stagiaire;
import com.eni.demonosql.bo.clefcomposite.Cours;
import com.eni.demonosql.dal.AvisRepository;
import com.eni.demonosql.dal.CoursRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;



@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestAssociationAvisCours {

    @Autowired
    private AvisRepository  avisRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Test
    void test01_save_avis_formateur() {
        // Récupération des Cours en base
        final List<Cours> listeCoursDB = coursRepository.findAll();
        assertThat(listeCoursDB).isNotNull();
        assertThat(listeCoursDB).isNotEmpty();

        final Cours coursDB = listeCoursDB.get(0);

        final Avis avis = Avis
                .builder()
                .notePedagogique(5)
                .commentairePedagogique("DEMO DBREF commentaire sur la pédagogie")
                .noteCours(4)
                .commentaireCours("DEMO DBREFcommentaire sur le cours")
                .stagiaire(Stagiaire
                        .builder()
                        .immatriculation(" DEMO DBREF ENI_CAMPUS_202311356")
                        .promotion("EDMW0001")
                        .build())
                .build();

        // Association avec Cours
        avis.setCours(coursDB);

        // Sauver
        final Avis avisDB = avisRepository.save(avis);

        // Vérifier que l'identifiant n'est pas nul
        assertThat(avisDB.getId()).isNotNull();
        assertThat(avisDB.getId()).isNotBlank();

        // Vérifier que le Cours est complet
        assertThat(avisDB.getCours().getId()).isNotNull();
        assertThat(avisDB.getCours()).isEqualTo(coursDB);

        log.info(avisDB.toString());
    }


}