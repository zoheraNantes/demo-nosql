package com.eni.demonosql.dal.association;

import com.eni.demonosql.bo.Avis;
import com.eni.demonosql.bo.Formateur;
import com.eni.demonosql.bo.Stagiaire;
import com.eni.demonosql.dal.AvisRepository;
import com.eni.demonosql.dal.FormateurRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestAssociationAvisFormateur {

    @Autowired
    private AvisRepository  avisRepository;

    @Autowired
    private FormateurRepository formateurRepository;

    final String emailFormateur = "abaille@campus-eni.fr";

    @Test
    void test01_save_avis_formateur() {
        final Formateur formateur = Formateur
                .builder()
                .email(emailFormateur)
                .build();



        final Avis avis = Avis
                .builder()
                .notePedagogique(4)
                .commentairePedagogique("commentaire sur la pédagogie")
                .noteCours(3)
                .commentaireCours("commentaire sur le cours")
                .stagiaire(Stagiaire
                        .builder()
                        .immatriculation("ENI_CAMPUS_202312456")
                        .promotion("EDMW0002")
                        .build())
                .build();

        //Association avec Formateur
        avis.setFormateur(formateur);

        //Sauver
        final Avis avisDB = avisRepository.save(avis);

        // Vérifier que l'identifiant n'est pas nul
        assertThat(avisDB.getId()).isNotNull();
        assertThat(avisDB.getId()).isNotBlank();

        // Vérifier que l'identifiant du Formateur n'est pas nul
        assertThat(avisDB.getFormateur().getEmail()).isNotNull();
        final String emailDB = avisDB.getFormateur().getEmail();
        assertThat(emailDB).isEqualTo(formateur.getEmail());
        log.info(avisDB.toString());
        //Remarquer que seul l'identifiant du Formateur est présent. Les autres attributs sont nuls
        // Pour récupérer les données du Formateur -> il faudrait une seconde requête
    }

}