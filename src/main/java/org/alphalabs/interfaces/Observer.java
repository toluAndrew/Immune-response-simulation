package org.alphalabs.interfaces;

/**
 * Observer Interface - Immune Cell Response Listener
 *
 * Defines how immune cells receive and respond to system-wide alerts about threats.
 * Each immune cell type responds differently to the same pathogen signal - B-cells start
 * producing antibodies, T-cells begin cellular responses, macrophages prepare for
 * phagocytosis. This enables specialized but coordinated immune responses.
 *
 * Key to: Specialized cell responses, immune coordination, threat notification handling
 */

public interface Observer {
    void update(Object data);
}
