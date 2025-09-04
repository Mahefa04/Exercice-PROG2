package Etablissement;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter

public class Cours {
    private final int id;
    private final Label label;
    private final int credit;
    private final Enseingnants enseingnant;
}
