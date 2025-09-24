package org.alphalabs.strategies;

import org.alphalabs.immunecells.ImmuneCell;
import org.alphalabs.immunecells.TCell;
import org.alphalabs.pathogens.Pathogen;

import java.util.List;

/**
 * CellularResponse Class - Cell-Mediated Immunity Strategy
 *
 * Implements the cellular immune response strategy, essential for intracellular
 * pathogens like viruses that hide inside cells. Focuses on T-cell activation
 * to find and eliminate infected cells. This response is crucial when antibodies
 * can't reach the pathogen directly.
 *
 * Key to: Intracellular pathogen response, T-cell activation, cellular immunity
 */

public class CellularResponse implements ResponseStrategy {
    @Override
    public void executeResponse(Pathogen pathogen, List<ImmuneCell> availableCells) {
        System.out.println("   🔫 Executing Cellular Response (Cell-mediated)");

        // Activate T-cells for direct cell killing
        for (ImmuneCell cell : availableCells) {
            if (cell instanceof TCell) {
                cell.activate();
            }
        }
    }
}
