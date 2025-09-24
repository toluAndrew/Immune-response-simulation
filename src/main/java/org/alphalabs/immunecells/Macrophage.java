package org.alphalabs.immunecells;

import org.alphalabs.pathogens.Pathogen;

import java.util.ArrayList;
import java.util.List;

/**
 * Macrophage Class - Immune System Cleanup Crew
 *
 * Models macrophages, large phagocytic cells that engulf and digest pathogens,
 * dead cells, and debris. They also present antigens to T-cells, linking innate
 * and adaptive immunity. Think of them as both garbage collectors and intelligence
 * officers that process and present threat information to other immune cells.
 *
 * Key to: Phagocytosis, antigen presentation, innate immunity, tissue cleanup
 */

public class Macrophage extends ImmuneCell {
    private List<Pathogen> engulfedPathogens;
    private boolean isPresentingAntigen;

    public Macrophage() {
        super("Macrophage");
        this.engulfedPathogens = new ArrayList<>();
        this.isPresentingAntigen = false;
    }

    @Override
    public int getLifespan() {
        return 200;
    }

    @Override
    public void performFunction() {
        if (isActive()) {
            // Phagocytosis and antigen presentation
            System.out.println("      🍽️ Macrophage " + id + " performing phagocytosis");
            isPresentingAntigen = true;
        }
    }

    @Override
    public void update(Object data) {
        if (data instanceof Pathogen) {
            engulfPathogen((Pathogen) data);
        }
    }

    public void engulfPathogen(Pathogen pathogen) {
        if (!pathogen.isNeutralized()) {
            engulfedPathogens.add(pathogen);
            pathogen.neutralize();
            activate();
            System.out.println("      🍴 Macrophage " + id + " engulfed " + pathogen.getName());
        }
    }

    public boolean isPresentingAntigen() { return isPresentingAntigen; }
    public List<Pathogen> getEngulfedPathogens() { return new ArrayList<>(engulfedPathogens); }
}
