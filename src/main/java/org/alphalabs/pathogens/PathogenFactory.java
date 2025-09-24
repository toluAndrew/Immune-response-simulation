package org.alphalabs.pathogens;

import org.alphalabs.enums.ThreatLevel;

import java.util.HashMap;
import java.util.Map;

/**
 * PathogenFactory Class - Dynamic Threat Generator
 *
 * Implements the Factory pattern to create different pathogen types dynamically at
 * runtime. This allows the simulation to generate diverse threats without knowing
 * the specific pathogen type in advance. Models how the immune system must be
 * prepared for unknown threats and supports extensibility for new pathogen types.
 *
 * Key to: Dynamic threat creation, system extensibility, pathogen type abstraction
 */

public class PathogenFactory {
    private static final Map<String, Class<? extends Pathogen>> PATHOGEN_REGISTRY = new HashMap<>();

    static {
        PATHOGEN_REGISTRY.put("virus", Virus.class);
        PATHOGEN_REGISTRY.put("bacteria", Bacteria.class);
    }

    public static Pathogen createPathogen(String type, String name, ThreatLevel threatLevel) {
        try {
            Class<? extends Pathogen> pathogenClass = PATHOGEN_REGISTRY.get(type.toLowerCase());
            if (pathogenClass == null) {
                throw new IllegalArgumentException("Unknown pathogen type: " + type);
            }

            return pathogenClass.getDeclaredConstructor(String.class, ThreatLevel.class)
                    .newInstance(name, threatLevel);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create pathogen: " + e.getMessage());
        }
    }

    public static Virus createVirus(String name) {
        return new Virus(name, ThreatLevel.MODERATE);
    }

    public static Bacteria createBacteria(String name) {
        return new Bacteria(name, ThreatLevel.MODERATE);
    }
}
