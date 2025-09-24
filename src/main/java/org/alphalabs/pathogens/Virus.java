package org.alphalabs.pathogens;

import org.alphalabs.enums.PathogenType;
import org.alphalabs.enums.ThreatLevel;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Virus Class - Intracellular Pathogen Implementation
 *
 * Models viral pathogens that replicate inside host cells using the cell's machinery.
 * Viruses are unique because they can't be reached by antibodies once inside cells,
 * requiring cellular immune responses (T-cells) to eliminate infected cells. This
 * class drives the immune system toward cellular response strategies.
 *
 * Key to: Intracellular threat modeling, cellular response triggering, viral replication
 */

public class Virus extends Pathogen {
    private String geneticMaterial;

    public Virus(String name, ThreatLevel threatLevel) {
        super(name, PathogenType.VIRUS, threatLevel);
        this.geneticMaterial = ThreadLocalRandom.current().nextBoolean() ? "RNA" : "DNA";
    }

    @Override
    public void replicate() {
        if (!neutralized) {
            System.out.println("      🦠 " + name + " replicating using host cell machinery");
        }
    }

    @Override
    public void causeDamage() {
        if (!neutralized) {
            System.out.println("      💥 " + name + " destroying host cells");
        }
    }

    public String getGeneticMaterial() { return geneticMaterial; }
}
