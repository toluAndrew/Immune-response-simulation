package org.alphalabs.components;

import org.alphalabs.interfaces.Recognizable;
import org.alphalabs.pathogens.Pathogen;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Antibody Class - Immune System's Guided Missiles
 *
 * Models antibodies (immunoglobulins), Y-shaped proteins that bind specifically to
 * pathogen antigens. Each antibody is designed to recognize and neutralize specific
 * threats through molecular complementarity. They represent the immune system's
 * precision weapons - highly specific and effective against their targets.
 *
 * Key to: Specific pathogen binding, humoral immunity, molecular recognition, neutralization
 */

public class Antibody implements Recognizable {
    private static int nextId = 1;

    private int id;
    private String type; // IgG, IgM, IgA, etc.
    private String targetSignature;
    private double specificity;
    private boolean bound;
    private Pathogen boundPathogen;

    public Antibody(String type, String targetSignature) {
        this.id = nextId++;
        this.type = type;
        this.targetSignature = targetSignature;
        this.specificity = ThreadLocalRandom.current().nextDouble(0.7, 1.0);
        this.bound = false;
    }

    @Override
    public String getSignature() {
        return targetSignature;
    }

    @Override
    public double getBindingAffinity(Recognizable other) {
        if (other instanceof Pathogen) {
            return calculateAffinity((Pathogen) other);
        }
        return 0.0;
    }

    public double calculateAffinity(Pathogen pathogen) {
        // Simplified affinity calculation based on antigen matching
        List<String> pathogenAntigens = pathogen.getAntigens();
        for (String antigen : pathogenAntigens) {
            if (targetSignature.contains(antigen)) {
                return specificity * ThreadLocalRandom.current().nextDouble(0.8, 1.0);
            }
        }
        return ThreadLocalRandom.current().nextDouble(0.0, 0.3); // Low affinity for non-matching
    }

    public boolean attemptBinding(Pathogen pathogen) {
        double affinity = calculateAffinity(pathogen);
        if (affinity > 0.5 && !bound) {
            bound = true;
            boundPathogen = pathogen;
            pathogen.neutralize();
            System.out.println("      🎯 " + type + " antibody bound to " + pathogen.getName() + " (affinity: " + String.format("%.2f", affinity) + ")");
            return true;
        }
        return false;
    }

    // Getters
    public String getType() { return type; }
    public boolean isBound() { return bound; }
    public Pathogen getBoundPathogen() { return boundPathogen; }
}
