package org.alphalabs.components;

import java.util.ArrayList;
import java.util.List;

/**
 * AntibodyFactory Class - Antibody Production System
 *
 * Implements the Factory pattern for creating antibodies with specific targets.
 * Models how B-cells can produce multiple antibodies against different antigens
 * and supports batch production for large-scale immune responses. Provides a
 * clean interface for antibody generation throughout the simulation.
 *
 * Key to: Antibody creation, production scaling, B-cell manufacturing simulation
 */

public class AntibodyFactory {
    public Antibody createAntibody(String type, String targetAntigen) {
        return new Antibody(type, targetAntigen);
    }

    public List<Antibody> createAntibodies(String type, List<String> targetAntigens, int countPerAntigen) {
        List<Antibody> antibodies = new ArrayList<>();
        for (String antigen : targetAntigens) {
            for (int i = 0; i < countPerAntigen; i++) {
                antibodies.add(createAntibody(type, antigen));
            }
        }
        return antibodies;
    }
}
