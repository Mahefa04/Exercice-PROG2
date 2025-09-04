package Etablissement;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.time.Instant;
import java.util.stream.Collectors;

@AllArgsConstructor
@Getter

public class Notes {
    private Etudiants etudiant;
    private List<Valeur> valeur;
    private Examens examen;
    private Cours cours;

    

    public double getExamGrade(Examens examen, Etudiants etudiant, Instant t) {
        return valeur.stream()
                .filter(valeur -> valeur.getDateDuNote().equals(t))
                .mapToInt(Valeur::getValeur)
                .sum();
    }

    public double getCourseGrade(Cours cours, Etudiants etudiant, Instant t) {
        return valeur.stream()
                .filter(valeur -> valeur.getDateDuNote().equals(t) && (cours.getLabel()).equals(cours.getLabel()))
                .mapToInt(Valeur::getValeur)
                .sum();
    }
}
