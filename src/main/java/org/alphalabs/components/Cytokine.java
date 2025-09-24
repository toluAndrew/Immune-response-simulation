package org.alphalabs.components;

/**
 * Cytokine Class - Immune System Chemical Messengers
 *
 * Models cytokines, small signaling proteins that enable communication between
 * immune cells. Like hormones of the immune system, they coordinate responses,
 * activate cells, and regulate immune reactions. They're essential for organizing
 * the complex, distributed immune response across the entire body.
 *
 * Key to: Cell communication, immune signaling, response coordination, inflammation
 */

public class Cytokine {
    private String name;
    private String function;
    private double concentration;

    public Cytokine(String name, String function) {
        this.name = name;
        this.function = function;
        this.concentration = 0.0;
    }

    public void release(double amount) {
        concentration += amount;
    }

    public void degrade() {
        concentration *= 0.9; // Natural degradation
    }

    // Getters
    public String getName() { return name; }
    public String getFunction() { return function; }
    public double getConcentration() { return concentration; }
}
