package Etablissement;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter

public class Valeur {
    private final int id;
    private final int valeur;
    private final String motif;
    private final Instant dateDuNote;
}
