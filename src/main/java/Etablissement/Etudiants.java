package Etablissement;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@AllArgsConstructor
@Getter

public class Etudiants {
    private final int id;
    private final String nom;
    private final String prenom;
    private final Date dateDeNaissance;
    private final String email;
    private final int numeroDeTelephone;
    private final String groupe;
    private final Tuteurs tuteur;
}
