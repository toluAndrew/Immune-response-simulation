package org.alphalabs.pathogens;

import org.alphalabs.enums.PathogenType;
import org.alphalabs.enums.ThreatLevel;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Bacteria Class - Extracellular Pathogen Implementation
 *
 * Models bacterial pathogens that live and replicate outside of host cells. Unlike
 * viruses, bacteria can be directly attacked by antibodies and phagocytic cells
 * (macrophages). This class primarily triggers humoral (antibody-based) immune
 * responses, though cellular responses may also be involved.
 *
 * Key to: Extracellular threat modeling, humoral response triggering, bacterial infection
 */

class Bacteria extends Pathogen {
    private boolean hasCellWall;

    public Bacteria(String name, ThreatLevel threatLevel) {
        super(name, PathogenType.BACTERIA, threatLevel);
        this.hasCellWall = ThreadLocalRandom.current().nextBoolean();
    }

    @Override
    public void replicate() {
        if (!neutralized) {
            System.out.println("      🔬 " + name + " dividing by binary fission");
        }
    }

    @Override
    public void causeDamage() {
        if (!neutralized) {
            System.out.println("      🔥 " + name + " releasing toxins");
        }
    }
}

