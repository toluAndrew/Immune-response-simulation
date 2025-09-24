package org.alphalabs.strategies;

import org.alphalabs.immunecells.ImmuneCell;
import org.alphalabs.pathogens.Pathogen;

import java.util.List;

/**
 * ResponseStrategy Interface - Immune Response Type Definition
 *
 * Defines the contract for different immune response strategies. The immune system
 * uses different approaches for different threats - antibodies for extracellular
 * pathogens, cellular responses for intracellular threats. This interface enables
 * the Strategy pattern to dynamically select appropriate response types.
 *
 * Key to: Strategy pattern implementation, response type abstraction, tactical selection
 */

public interface ResponseStrategy {
    void executeResponse(Pathogen pathogen, List<ImmuneCell> availableCells);
}
