package org.alphalabs.interfaces;

/**
 * Observable Interface - Immune System Communication Hub
 *
 * Enables the Observer pattern for immune system-wide communication. When pathogens are
 * detected, the immune system broadcasts this information to all relevant cells and
 * components. This models how the immune system coordinates distributed responses across
 * millions of cells simultaneously through chemical and cellular signaling.
 *
 * Key to: System-wide pathogen alerts, coordinated immune responses, cell communication
 */

public interface Observable {
    void addObserver(Observer observer);
    void notifyObservers(Object data);
}
