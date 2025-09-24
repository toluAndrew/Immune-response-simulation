package org.alphalabs.immunecells;

import org.alphalabs.enums.PathogenType;
import org.alphalabs.pathogens.Pathogen;

/**
 * CytotoxicTCell Class - Cellular Assassin
 *
 * Models Cytotoxic T-cells (CD8+), the "soldiers" that directly kill infected cells.
 * Essential for eliminating cells infected with intracellular pathogens like viruses
 * that antibodies can't reach. They recognize infected cells by abnormal protein
 * presentations and eliminate them to prevent pathogen spread.
 *
 * Key to: Infected cell elimination, intracellular pathogen response, direct cytotoxicity
 */

public class CytotoxicTCell extends TCell {
    private int killCount;

    public CytotoxicTCell() {
        super("Cytotoxic");
        this.killCount = 0;
    }

    @Override
    public void performFunction() {
        if (isActive()) {
            // Seek and destroy infected cells
            killCount++;
            System.out.println("      🔫 Cytotoxic T-Cell " + id + " eliminated infected cell (kills: " + killCount + ")");
        }
    }

    @Override
    public void update(Object data) {
        if (data instanceof Pathogen) {
            Pathogen pathogen = (Pathogen) data;
            if (pathogen.getType() == PathogenType.VIRUS) {
                activate(); // Viruses require cellular response
            }
        }
    }

    public int getKillCount() { return killCount; }
}
