package org.alphalabs.strategies;

import org.alphalabs.immunecells.BCell;
import org.alphalabs.immunecells.ImmuneCell;
import org.alphalabs.pathogens.Pathogen;

import java.util.List;

/**
 * HumoralResponse Class - Antibody-Mediated Immunity Strategy
 *
 * Implements the humoral (antibody-based) immune response strategy, primarily
 * effective against extracellular pathogens like bacteria. Focuses on B-cell
 * activation and antibody production to neutralize threats before they can
 * infect cells. Named "humoral" for the body fluids where antibodies circulate.
 *
 * Key to: Extracellular pathogen response, B-cell activation, antibody-mediated immunity
 */

public class HumoralResponse implements ResponseStrategy {
    @Override
    public void executeResponse(Pathogen pathogen, List<ImmuneCell> availableCells) {
        System.out.println("   🎪 Executing Humoral Response (Antibody-mediated)");

        // Activate B-cells for antibody production
        for (ImmuneCell cell : availableCells) {
            if (cell instanceof BCell) {
                ((BCell) cell).recognizePathogen(pathogen);
            }
        }
    }
}

