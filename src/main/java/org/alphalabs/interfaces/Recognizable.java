package org.alphalabs.interfaces;

/**
 * Recognizable Interface - Molecular Recognition Contract
 *
 * Defines the contract for biological entities that can be recognized by the immune system
 * through molecular signatures. This is fundamental to immune system pattern recognition -
 * both pathogens (antigens) and antibodies implement this to enable binding affinity
 * calculations. Think of this as the "molecular handshake" that determines friend vs foe.
 *
 * Key to: Antigen-antibody binding, pathogen identification, immune specificity
 */

public interface Recognizable {
    String getSignature();
    double getBindingAffinity(Recognizable other);
}
