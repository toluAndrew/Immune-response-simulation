package org.alphalabs.immunecells;

import org.alphalabs.components.Cytokine;
import org.alphalabs.pathogens.Pathogen;

import java.util.ArrayList;
import java.util.List;

/**
 * HelperTCell Class - Immune Response Coordinator
 *
 * Models Helper T-cells (CD4+), the "generals" of the immune system that coordinate
 * responses by activating other immune cells through cytokine signals. They don't
 * directly kill pathogens but orchestrate the entire immune response, making them
 * critical for effective immunity (and why HIV targets them).
 *
 * Key to: Immune coordination, cytokine signaling, response orchestration
 */

public class HelperTCell extends TCell {
    private List<ImmuneCell> coordinatedCells;

    public HelperTCell() {
        super("Helper");
        this.coordinatedCells = new ArrayList<>();
    }

    @Override
    public void performFunction() {
        if (isActive()) {
            // Release coordination cytokines
            releaseCytokine(new Cytokine("IL-2", "T-cell activation"));
            releaseCytokine(new Cytokine("IL-4", "B-cell activation"));

            // Coordinate other immune cells
            for (ImmuneCell cell : coordinatedCells) {
                if (!cell.isActive()) {
                    cell.activate();
                }
            }
        }
    }

    @Override
    public void update(Object data) {
        if (data instanceof Pathogen) {
            activate();
            System.out.println("      🎖️ Helper T-Cell coordinating immune response");
        }
    }

    public void coordinateCell(ImmuneCell cell) {
        coordinatedCells.add(cell);
    }
}
