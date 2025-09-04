package Etablissement;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@AllArgsConstructor
@Getter

public class Examens {
    private final int id;
    private final String titre;
    private final Cours cours;
    private final Date dateEtHeureDeLExamen;
    private final int coefficient;


}
