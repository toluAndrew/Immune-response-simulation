package org.alphalabs.immunecells;

import org.alphalabs.components.Antibody;
import org.alphalabs.components.AntibodyFactory;
import org.alphalabs.pathogens.Pathogen;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * BCell Class - Antibody Production Factory
 *
 * Models B-cells, the immune system's antibody factories. These cells recognize
 * pathogens, undergo clonal expansion (rapid multiplication), and produce specific
 * antibodies. Some become long-lived memory cells that enable faster responses to
 * future encounters with the same pathogen - the basis of vaccination and immunity.
 *
 * Key to: Antibody production, immunological memory, clonal expansion, humoral immunity
 */

public class BCell extends ImmuneCell {
    private List<String> recognizedAntigens;
    private AntibodyFactory antibodyFactory;
    private boolean isMemoryCell;
    private int antibodyProductionRate;

    public BCell() {
        super("B-Cell");
        this.recognizedAntigens = new ArrayList<>();
        this.antibodyFactory = new AntibodyFactory();
        this.isMemoryCell = false;
        this.antibodyProductionRate = 10;
    }

    @Override
    public int getLifespan() {
        return isMemoryCell ? 1000 : 50; // Memory cells live much longer
    }

    @Override
    public void performFunction() {
        if (isActive()) {
            // Produce antibodies
            for (String antigen : recognizedAntigens) {
                Antibody antibody = antibodyFactory.createAntibody("IgG", antigen);
                System.out.println("      🏭 B-Cell " + id + " produced " + antibody.getType() + " antibody");
            }
        }
    }

    @Override
    public void update(Object data) {
        if (data instanceof Pathogen) {
            Pathogen pathogen = (Pathogen) data;
            recognizePathogen(pathogen);
        }
    }

    public void recognizePathogen(Pathogen pathogen) {
        recognizedAntigens.addAll(pathogen.getAntigens());
        activate();

        // Clonal expansion
        if (ThreadLocalRandom.current().nextDouble() < 0.3) {
            convertToMemoryCell();
        }
    }

    private void convertToMemoryCell() {
        isMemoryCell = true;
        antibodyProductionRate *= 2;
        System.out.println("      💾 B-Cell " + id + " converted to memory cell");
    }

    public List<Antibody> produceAntibodies(int count) {
        List<Antibody> antibodies = new ArrayList<>();
        for (int i = 0; i < count && isActive(); i++) {
            for (String antigen : recognizedAntigens) {
                antibodies.add(antibodyFactory.createAntibody("IgG", antigen));
            }
        }
        return antibodies;
    }

    public boolean isMemoryCell() { return isMemoryCell; }
}

